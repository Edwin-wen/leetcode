# ============================================================================
# 3910. 统计节点和为偶数的连通子图 - 方法一：二进制枚举 + DFS
# 【算法思路】
# 节点数 n <= 13，可用长度为 n 的二进制掩码 sub 枚举所有 2^n - 1 个非空节点子集。
# 先计算子集节点权值和并过滤掉奇数和子集；对偶数和子集，将掩码 vis 初始化为 m ^ sub（把不在子集中的节点提前标为已访问），再从子集内任一点出发 DFS，若结束后 vis == m 则诱导子图连通。
# 【图示推演】
# 以 nums = [1, 0, 1], edges = [[0,1],[1,2]] 为例 (m = 111b = 7)：
# sub=010b({1}):   和=0(偶), vis=101b -> DFS(1)后 vis=111b == m -> 合法 (+1)
# sub=101b({0,2}): 和=2(偶), vis=010b -> DFS(2)后 vis=110b != m -> 不连通
# sub=111b({0,1,2}): 和=2(偶), vis=000b -> DFS(2)后 vis=111b == m -> 合法 (+1)
# 其余子集和均为奇数，最终答案 = 2
# 【复杂度分析】
# 时间复杂度：O(2^n * (n + m))，其中 n 为节点数，m 为边数。
# 空间复杂度：O(n + m)，用于存储邻接表与 DFS 递归栈。
# ============================================================================

class Solution:
    def evenSumSubgraphs(self, nums: list[int], edges: list[list[int]]) -> int:
        n = len(nums)
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        m = (1 << n) - 1
        ans = 0
        for sub in range(1, m + 1):
            s = sum(x for i, x in enumerate(nums) if sub >> i & 1)
            # 跳过节点权值和为奇数的子集
            if s % 2:
                continue
            # 将不在子集中的节点预置为已访问，限制 DFS 仅在子集内游走
            vis = m ^ sub

            def dfs(u: int) -> None:
                nonlocal vis
                vis |= 1 << u
                for v in g[u]:
                    if (vis >> v & 1) == 0:
                        dfs(v)

            dfs(sub.bit_length() - 1)
            # 若所有位均被置 1，说明子集内所有点相互连通
            if vis == m:
                ans += 1
        return ans
