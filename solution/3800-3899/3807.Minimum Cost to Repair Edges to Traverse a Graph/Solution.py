# ============================================================================
# 3807. 修复边以遍历图的最小成本 - 方法一：二分查找 + BFS
# 【算法思路】
# 预算 money 越大，可修复的边越多，从 0 到 n - 1 的最短边数越容易不超过 k，可行性具备单调性。
# 最小可行成本必然等于某条边的修复权值，因此先将 edges 按边权升序排序，再对边下标进行二分查找。
# 对每个二分中点 mid，用前 mid + 1 条边建图并执行按层 BFS，判断 0 到 n - 1 的最少边数是否不超过 k。
# 【图示推演】
# 示例：n = 3, edges = [[0,1,10],[1,2,10],[0,2,100]], k = 1
# 按权值排序：edges[0]=(0,1,10), edges[1]=(1,2,10), edges[2]=(0,2,100)
# 二分过程 [l=0, r=2]：
#   mid=1 (cost=10): 仅含边 0-1-2，0->2 最短路 2 > k=1 -> 不可行，l = 2
#   结束 l=r=2，验证 check(2) (cost=100): 含边 0-2，0->2 最短路 1 <= 1 -> 可行
# 返回 edges[2][2] = 100
# 【复杂度分析】
# 时间复杂度：O((m + n) log m)，空间复杂度：O(m + n)，其中 n 为节点数，m 为边数。
# ============================================================================

class Solution:
    def minCost(self, n: int, edges: list[list[int]], k: int) -> int:
        def check(idx: int) -> bool:
            g = [[] for _ in range(n)]
            # 取排序后的前 idx + 1 条边建立无向图邻接表
            for u, v, _ in edges[: idx + 1]:
                g[u].append(v)
                g[v].append(u)
            q = [0]
            dist = 0
            vis = [False] * n
            vis[0] = True
            while q:
                nq = []
                for u in q:
                    if u == n - 1:
                        # 按层 BFS 首次访问到 n - 1 时判断边数是否不超过 k
                        return dist <= k
                    for v in g[u]:
                        if not vis[v]:
                            vis[v] = True
                            nq.append(v)
                q = nq
                dist += 1
            return False

        m = len(edges)
        # 按边权升序排序以利用单调性
        edges.sort(key=lambda x: x[2])
        l, r = 0, m - 1
        while l < r:
            # 二分查找满足条件的最小边下标
            mid = (l + r) >> 1
            if check(mid):
                r = mid
            else:
                l = mid + 1
        return edges[l][2] if check(l) else -1
