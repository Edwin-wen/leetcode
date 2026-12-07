# ============================================================================
# 2699. 修改图中的边权 - 方法一：贪心 + 多次 Dijkstra 最短路
#
# 【算法思路】
# 先忽略所有边权为 -1 的边跑一次 Dijkstra 求最短路 d：若 d < target，说明仅靠不可修改的正权边就已经比 target 更短，无解；若 d == target，只需将所有 -1 边设为极大值 inf = 2e9 即可。
# 若 d > target，则逐条激活 -1 边（先暂设为最小正权 1）并重新跑 Dijkstra：一旦出现 d <= target，说明当前边必在新的最短路上，将其边权补足 target - d 使最短路恰好等于 target，并将剩余未处理的 -1 边全部封顶为 inf。
#
# 【图示推演】
# 示例：n = 5, edges = [[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]], source = 0, dest = 1, target = 5
# 1. 初始忽略全部 -1 边：d = inf > 5
# 2. 依次将 [4,1], [2,0], [0,3] 设为 1：图仍不连通，d = inf > 5
# 3. 将 [4,3] 设为 1：路径 0-3-4-1 连通，d = 3 <= 5 -> 令 [4,3] 边权 += 5 - 3 = 3，ok = true
# 4. 最终最短路 0->3(1)->4(3)->1(1) = 5，返回修改后的边集
#
# 【复杂度分析】
# - 时间复杂度：O(m * n^2)，m 为边数，最多对每条 -1 边跑一次朴素 O(n^2) Dijkstra。
# - 空间复杂度：O(n^2)，用于存储邻接矩阵 g 及距离数组 dist。
# ============================================================================

class Solution:
    def modifiedGraphEdges(
        self, n: int, edges: list[list[int]], source: int, destination: int, target: int
    ) -> list[list[int]]:
        def dijkstra(edges: list[list[int]]) -> int:
            g = [[inf] * n for _ in range(n)]
            for a, b, w in edges:
                if w == -1:
                    continue
                g[a][b] = g[b][a] = w
            dist = [inf] * n
            dist[source] = 0
            vis = [False] * n
            for _ in range(n):
                k = -1
                for j in range(n):
                    if not vis[j] and (k == -1 or dist[k] > dist[j]):
                        k = j
                vis[k] = True
                for j in range(n):
                    dist[j] = min(dist[j], dist[k] + g[k][j])
            return dist[destination]

        inf = 2 * 10**9
        d = dijkstra(edges)
        # 原正权边构成的最短路已小于 target，无解
        if d < target:
            return []
        ok = d == target
        for e in edges:
            if e[2] > 0:
                continue
            if ok:
                # 已满足最短路等于 target，其余 -1 边全部设为 inf
                e[2] = inf
                continue
            e[2] = 1
            d = dijkstra(edges)
            if d <= target:
                ok = True
                # 将差值 target - d 补到当前边权，使最短路恰好等于 target
                e[2] += target - d
        return edges if ok else []
