# ============================================================================
# 743. 网络延迟时间 - 方法二：堆优化 Dijkstra 算法
#
# 【算法思路】
# 使用邻接表 g 存储有向带权边，并用小根堆（优先队列）维护候选二元组 (距离 d, 节点 u)。
# 每次从堆顶弹出当前距离最小的节点 (d, u)：若 d > dist[u] 说明该记录已被更短路径覆盖过，直接跳过；否则遍历 u 的邻接边 (v, w) 尝试松弛 dist[v] 并将新状态入堆。
# 所有可达节点松弛完毕后，返回 dist 中的最大值；若仍包含无穷大 inf 则返回 -1。
#
# 【图示推演】
# times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2 (0-based 起点为 1)
# pq = [(0, 1)], dist = [inf, 0, inf, inf]
# 弹出 (0, 1) -> 松弛节点 0(d=1)、节点 2(d=1) 入堆: pq = [(1, 0), (1, 2)]
# 弹出 (1, 0) -> 无出边; 弹出 (1, 2) -> 松弛节点 3(d=2) 入堆: pq = [(2, 3)]
# 弹出 (2, 3) -> 结束 -> max(dist) = 2
#
# 【复杂度分析】
# 时间复杂度 O(m log m + n)，空间复杂度 O(n + m)，其中 n 为节点数，m 为边数。
# ============================================================================

class Solution:
    def networkDelayTime(self, times: list[list[int]], n: int, k: int) -> int:
        g = [[] for _ in range(n)]
        for u, v, w in times:
            g[u - 1].append((v - 1, w))
        dist = [inf] * n
        dist[k - 1] = 0
        pq = [(0, k - 1)]
        while pq:
            d, u = heappop(pq)
            # 若弹出距离大于 dist[u]，说明已有更优路径处理过 u，跳过
            if d > dist[u]:
                continue
            for v, w in g[u]:
                # 松弛邻居节点 v 并入堆
                if (nd := d + w) < dist[v]:
                    dist[v] = nd
                    heappush(pq, (nd, v))
        # 求全部节点最短路的最大值，若包含 inf 说明有节点不可达
        ans = max(dist)
        return -1 if ans == inf else ans
