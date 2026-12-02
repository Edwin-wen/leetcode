# ============================================================================
# 2322. 从树中删除边的最小分数 - 方法二：显式栈 + 子树异或和
# 【算法思路】
# 整体枚举策略与方法一相同：先求整树异或和 s，再枚举第一条被删边 (i, j)，先算含 i 连通块异或和 s1，再枚举块内第二条被删边更新三块极差。
# 为避免链状树上递归 DFS 栈溢出，使用显式栈模拟后序遍历，栈中存放三元组 (节点, 父节点, 状态)。
# 状态 0 时压入自身退出标记 (状态 1) 及所有子节点；状态 1 时子节点子树异或均已就绪，汇总当前子树异或并更新答案。
# 【图示推演】
# 显式栈后序模拟: 弹出 (i, fa, 0) -> 压入 (i, fa, 1) 与子 (j, i, 0)
# 当 (i, fa, 1) 弹出时，所有子节点 sub[j] 已计算完毕
# 汇总 sub[i] = nums[i] ^ XOR(sub[j])，在第二遍遍历中以 s2 = sub[j] 更新极差
# 【复杂度分析】
# 时间复杂度：O(n^2)，枚举 2(n-1) 条有向边，每次显式栈遍历 O(n)。
# 空间复杂度：O(n)，邻接表、sub 数组与显式栈均占 O(n) 空间。
# ============================================================================

class Solution:
    def minimumScore(self, nums: list[int], edges: list[list[int]]) -> int:
        n = len(nums)
        g = [[] for _ in range(n)]
        for a, b in edges:
            g[a].append(b)
            g[b].append(a)
        s = 0
        for x in nums:
            s ^= x

        def component_xor(root: int, ban: int) -> int:
            sub = [0] * n
            stk = [(root, ban, 0)]
            while stk:
                i, fa, state = stk.pop()
                if state == 0:
                    # 显式栈模拟后序遍历，避免链状树触发 Python 递归深度上限
                    stk.append((i, fa, 1))
                    for j in g[i]:
                        if j != fa:
                            stk.append((j, i, 0))
                else:
                    res = nums[i]
                    for j in g[i]:
                        if j != fa:
                            res ^= sub[j]
                    sub[i] = res
            return sub[root]

        def collect(root: int, ban: int, s1: int) -> None:
            nonlocal ans
            sub = [0] * n
            stk = [(root, ban, 0)]
            while stk:
                i, fa, state = stk.pop()
                if state == 0:
                    stk.append((i, fa, 1))
                    for j in g[i]:
                        if j != fa:
                            stk.append((j, i, 0))
                else:
                    res = nums[i]
                    for j in g[i]:
                        if j != fa:
                            s2 = sub[j]
                            res ^= s2
                            # 子树异或 s2 就绪后计算三块极差并更新全局最小值
                            mx = max(s ^ s1, s2, s1 ^ s2)
                            mn = min(s ^ s1, s2, s1 ^ s2)
                            ans = min(ans, mx - mn)
                    sub[i] = res

        ans = inf
        for i in range(n):
            for j in g[i]:
                # 枚举第一条被删边 (i, j)，先后计算 s1 与第二条边最优解
                s1 = component_xor(i, j)
                collect(i, j, s1)
        return ans
