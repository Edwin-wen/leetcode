# ============================================================================
# 1334. 阈值距离内邻居最少的城市 - 方法一：Dijkstra 算法
# 【算法思路】
# 构建无向带权图的邻接矩阵 g，对每个城市作为源点运行朴素 O(n^2) Dijkstra 算法，求出其到所有其他城市的最短距离并统计不超过 distanceThreshold 的城市数。
# 从编号 n-1 倒序枚举到 0，仅在可达城市数严格更小时更新答案，从而在数量并列时自然保留编号最大的城市。
# 【图示推演】
# 示例: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4
# 从 i=3 倒序跑 Dijkstra:
# i=3: dist=[5,2,1,0] -> 阈值内有 {1,2,3} 共 3 个(含自身) -> cnt=3, ans=3
# i=2: dist=[4,1,0,1] -> 阈值内共 4 个 -> 不更新
# i=1: dist=[3,0,1,2] -> 阈值内共 4 个 -> 不更新
# i=0: dist=[0,3,4,5] -> 阈值内共 3 个 (不严格小于 3) -> 保持 ans = 3
# 【复杂度分析】
# 时间复杂度：O(n^3)，对 n 个起点分别执行 O(n^2) 朴素 Dijkstra。
# 空间复杂度：O(n^2)，存储邻接矩阵 g。
# ============================================================================

class Solution:
    def findTheCity(
        self, n: int, edges: list[list[int]], distanceThreshold: int
    ) -> int:
        def dijkstra(u: int) -> int:
            dist = [inf] * n
            dist[u] = 0
            vis = [False] * n
            for _ in range(n):
                k = -1
                for j in range(n):
                    # 选取未访问节点中 dist 最小的节点 k
                    if not vis[j] and (k == -1 or dist[k] > dist[j]):
                        k = j
                vis[k] = True
                for j in range(n):
                    # dist[j] = min(dist[j], dist[k] + g[k][j])
                    # 通过节点 k 松弛更新其余节点最短路
                    if dist[k] + g[k][j] < dist[j]:
                        dist[j] = dist[k] + g[k][j]
            return sum(d <= distanceThreshold for d in dist)

        g = [[inf] * n for _ in range(n)]
        for f, t, w in edges:
            g[f][t] = g[t][f] = w
        ans, cnt = n, inf
        # 倒序遍历城市编号，严格更小时更新答案
        for i in range(n - 1, -1, -1):
            if (t := dijkstra(i)) < cnt:
                cnt, ans = t, i
        return ans
