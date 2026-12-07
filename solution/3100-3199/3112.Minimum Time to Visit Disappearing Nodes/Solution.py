# ============================================================================
# 3112. 访问消失节点的最少时间 - 方法一：堆优化的 Dijkstra
# 【算法思路】
# 无向图边权非负，求从起点 0 到其余各点的最短时间，适合使用堆优化的 Dijkstra 算法。
# 由于节点 v 会在 disappear[v] 时刻消失，松弛边 (u, v, w) 时不仅要求 dist[u] + w < dist[v]，还必须满足 dist[u] + w < disappear[v]，否则该路径无法在消失前到达 v。
# 算法结束后，若 dist[i] < disappear[i] 则记录 dist[i]，否则说明无法在消失前到达，记录为 -1。
# 【图示推演】
# 示例：n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,1,5]
# 初始：dist = [0, INF, INF]，小根堆 pq = [(0, 0)]
# 弹出 (0, 0)：松弛 (0,1,2) -> 0+2 >= disappear[1]=1 不可达；松弛 (0,2,4) -> 0+4 < 5，dist[2]=4，入堆 (4,2)
# 弹出 (4, 2)：松弛 (2,1,1) -> 4+1 >= 1 不可达；堆空结束
# 结果：dist = [0, INF, 4] -> answer = [0, -1, 4]
# 【复杂度分析】
# 时间复杂度：O(m log m)，其中 m 为边数，每条边至多触发一次入堆操作。
# 空间复杂度：O(n + m)，用于存储邻接表、距离数组与优先队列。
# ============================================================================

class Solution:
    def minimumTime(
        self, n: int, edges: list[list[int]], disappear: list[int]
    ) -> list[int]:
        g = defaultdict(list)
        for u, v, w in edges:
            # 构建无向图邻接表
            g[u].append((v, w))
            g[v].append((u, w))
        dist = [inf] * n
        dist[0] = 0
        pq = [(0, 0)]
        while pq:
            du, u = heappop(pq)
            # 跳过优先队列中已过时的较长距离记录
            if du > dist[u]:
                continue
            for v, w in g[u]:
                # 仅当新路径更短且严格早于节点 v 消失时刻时才松弛
                if dist[v] > dist[u] + w and dist[u] + w < disappear[v]:
                    dist[v] = dist[u] + w
                    heappush(pq, (dist[v], v))
        # 过滤未能在消失前到达的节点，记为 -1
        return [a if a < b else -1 for a, b in zip(dist, disappear)]
