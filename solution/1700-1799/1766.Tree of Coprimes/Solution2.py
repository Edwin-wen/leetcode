# ============================================================================
# 1766. 互质树 - 方法二：预处理 + 枚举 + 显式栈
#
# 【算法思路】
# 当树退化为长度为 10^5 的链时，递归 DFS 可能导致栈溢出，因此使用显式栈模拟先序遍历与回溯。
# 预处理 1..50 的互质表 f，显式栈帧保存 (当前节点 i, 父节点 fa, 深度 depth, 下一个邻接点下标 k)。
# 首次访问 (k == 0) 时查询各互质值栈顶的最大深度祖先记录 ans[i]；每次向孩子推进前将 (i, depth) 压入 stks[nums[i]]，返回时弹出。
#
# 【图示推演】
# 以链 0(val=2) - 1(val=3) - 2(val=3) 为例：
#   帧 (0,-1,0,0): k=0 算 ans[0]=-1 -> 压 stks[2]=(0,0)，推帧 (1,0,1,0)
#   帧 (1,0,1,0):  k=0 查 stks[2] 得 ans[1]=0 -> 压 stks[3]=(1,1)，推帧 (2,1,2,0)
#   帧 (2,1,2,0):  k=0 查 stks[2] 得 ans[2]=0 -> 无未访孩子，弹帧
#   回到帧 1: k>0 弹出 stks[3] 中 (1,1)，完成回溯
#
# 【复杂度分析】
# 时间复杂度：O(n * M + M^2)，其中 n 为节点数，M = 50 为值域上限。
# 空间复杂度：O(n + M^2)，显式栈深度最坏为 O(n)。
# ============================================================================

class Solution:
    def getCoprimes(self, nums: list[int], edges: list[list[int]]) -> list[int]:
        n = len(nums)
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        f = [[] for _ in range(51)]
        for i in range(1, 51):
            for j in range(1, 51):
                # 预处理 1 到 50 的互质表 f
                if gcd(i, j) == 1:
                    f[i].append(j)
        stks = [[] for _ in range(51)]
        ans = [-1] * n
        stk = [(0, -1, 0, 0)]
        while stk:
            i, fa, depth, k = stk[-1]
            # 首次到达节点 i，遍历互质值栈顶找到深度最大的祖先
            if k == 0:
                t = mx = -1
                for v in f[nums[i]]:
                    cur = stks[v]
                    if cur and cur[-1][1] > mx:
                        t, mx = cur[-1]
                ans[i] = t
            else:
                jprev = g[i][k - 1]
                if jprev != fa:
                    # 上一孩子处理完成，弹出当前节点以维护路径栈
                    stks[nums[i]].pop()
            while k < len(g[i]) and g[i][k] == fa:
                k += 1
            if k == len(g[i]):
                stk.pop()
                continue
            j = g[i][k]
            stk[-1] = (i, fa, depth, k + 1)
            # 向孩子 j 推进前压入当前节点并入显式栈
            stks[nums[i]].append((i, depth))
            stk.append((j, i, depth + 1, 0))
        return ans
