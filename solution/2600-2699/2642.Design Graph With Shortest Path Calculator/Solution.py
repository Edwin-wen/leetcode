# ============================================================================
# 2642. 设计可以求最短路径的图类 - 方法一：邻接矩阵 + 朴素 Dijkstra 算法
# 【算法思路】
# 由于节点数 n <= 100，使用 n × n 的邻接矩阵 g 存储有向边权（无边记为无穷大 inf），addEdge 只需 O(1) 更新 g[f][t] = c。
# 每次调用 shortestPath(node1, node2) 时运行朴素 Dijkstra：初始化 dist[node1] = 0，循环 n 轮，每轮选取未访问节点中 dist 最小的节点 t 标记已访问，并用 t 的出边松弛所有节点的 dist；若最终 dist[node2] >= inf 则不可达返回 -1。
# 【图示推演】
# 以 n=4, 边 (0→2:5),(0→1:2),(1→2:1),(3→0:3)，查询 shortestPath(3, 2) 为例：
#   初始: dist = [∞, ∞, ∞, 0]
#   选 t=3 (dist=0) → 松弛 3→0: dist = [3, ∞, ∞, 0]
#   选 t=0 (dist=3) → 松弛 0→1,0→2: dist = [3, 5, 8, 0]
#   选 t=1 (dist=5) → 松弛 1→2: dist[2] = min(8, 5+1) = 6 → 返回 6
# 【复杂度分析】
# 时间复杂度：初始化 O(n^2)，addEdge O(1)，单次 shortestPath O(n^2)；总计 O(n^2 * q)，q 为查询次数。
# 空间复杂度：O(n^2)，用于存储邻接矩阵 g。
# ============================================================================

class Graph:
    def __init__(self, n: int, edges: list[list[int]]):
        self.n = n
        # 使用邻接矩阵存图，默认边权为无穷大
        self.g = [[inf] * n for _ in range(n)]
        for f, t, c in edges:
            self.g[f][t] = c

    def addEdge(self, edge: list[int]) -> None:
        f, t, c = edge
        self.g[f][t] = c

    def shortestPath(self, node1: int, node2: int) -> int:
        dist = [inf] * self.n
        dist[node1] = 0
        vis = [False] * self.n
        for _ in range(self.n):
            t = -1
            for j in range(self.n):
                # 从未访问节点中选取当前 dist 最小的节点 t
                if not vis[j] and (t == -1 or dist[t] > dist[j]):
                    t = j
            vis[t] = True
            for j in range(self.n):
                # 通过节点 t 松弛到所有节点的最短距离
                dist[j] = min(dist[j], dist[t] + self.g[t][j])
        return -1 if dist[node2] == inf else dist[node2]


# Your Graph object will be instantiated and called as such:
# obj = Graph(n, edges)
# obj.addEdge(edge)
# param_2 = obj.shortestPath(node1,node2)
