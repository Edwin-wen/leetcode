# ============================================================================
# 3970. 最多 K 个连续相同字符的最短路径 - 方法一：Dijkstra 算法
#
# 【算法思路】
# 由于节点和边可重复访问且需限制连续相同标签不超过 k 个，将最短路状态扩展为 (u, cur)，表示到达节点 u 且末尾连续相同字符长度为 cur 时的最小边权和 dist[u][cur]。
# 从起点 (0, 1) 出发运行小根堆 Dijkstra：沿边 (u -> v, w) 转移时，若 labels[v] == labels[u] 则 nxt = cur + 1，否则重置为 1；仅当 nxt <= k 且更优时松弛入堆。
# 边权非负，终点 n - 1 首次出堆时的距离即为全局最短合法路径长度。
#
# 【图示推演】
# 示例：n = 3, edges = [[0,1,1],[1,2,1],[0,2,3]], labels = 「aab」, k = 1
# 初始入堆：(d=0, u=0, cur=1)  [标签 'a' 连续 1 次]
# 弹出 (0, 0, 1)：
#   边 0->1 (w=1)：labels[1]==labels[0]=='a', nxt=2 > k=1 -> 剪枝丢弃
#   边 0->2 (w=3)：labels[2]=='b'!='a', nxt=1 <= 1 -> 入堆 (3, 2, 1)
# 弹出 (3, 2, 1)：到达终点 2，返回最短距离 3
#
# 【复杂度分析】
# - 时间复杂度：O(k(n + m) log(nk))，状态数最多为 nk，每条边最多触发 k 次松弛。
# - 空间复杂度：O(nk + m)，邻接表占 O(m)，距离数组与优先队列占 O(nk)。
# ============================================================================

class Solution:
    def shortestPath(self, n: int, edges: list[list[int]], labels: str, k: int) -> int:
        g = [[] for _ in range(n)]
        for u, v, w in edges:
            g[u].append((v, w))

        # 二维距离表 dist[u][cur]，起点 0 初始连续长度为 1
        dist = [[inf] * (k + 1) for _ in range(n)]
        dist[0][1] = 0
        pq = [(0, 0, 1)]
        while pq:
            d, u, cur = heappop(pq)
            # 终点首次出堆即为最优解
            if u == n - 1:
                return d
            if d > dist[u][cur]:
                continue
            for v, w in g[u]:
                # 按标签是否相同转移连续长度 nxt，合法且更短时松弛入堆
                nxt = 1 if labels[v] != labels[u] else cur + 1
                nd = d + w
                if nxt <= k and nd < dist[v][nxt]:
                    dist[v][nxt] = nd
                    heappush(pq, (nd, v, nxt))
        return -1
