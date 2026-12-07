# ============================================================================
# 3977. 有限电量到达目标节点的最少时间 - 方法一：堆优化 Dijkstra
# 【算法思路】
# 本题是带电量约束的最短路问题，将状态扩展为 (节点 u, 剩余电量 p)，定义 dist[u][p] 为到达节点 u 且剩余电量为 p 的最少时间。
# 使用最小堆维护三元组 (d, -p, u)：优先按时间 d 从小到大出队；当时间 d 相同时，按 -p 从小到大（即剩余电量 p 从大到小）出队。因此首次弹出 u == target 时，[d, p] 即为最短时间及对应的最大剩余电量。
# 【图示推演】
# 示例：n=5, power=4, cost=[2,3,1,1,1], source=0, target=4
# 初始入队：(d=0, -p=-4, u=0)
#   弹出 (0, -4, 0)：p=4 >= cost[0]=2，转发后剩电 p=2
#     -> 推入 (1, -2, 1) 与 (1, -2, 2)
#   弹出 (1, -2, 1)：p=2 < cost[1]=3，电量不足跳过
#   弹出 (1, -2, 2)：p=2 >= cost[2]=1，转发后剩电 p=1 -> 推入 (2, -1, 3)
#   弹出 (2, -1, 3)：p=1 >= cost[3]=1，转发后剩电 p=0 -> 推入 (3, 0, 4)
#   弹出 (3, 0, 4)：到达 target=4，返回 [3, 0]。
# 【复杂度分析】
# 时间复杂度 O((n + m) * power * log(n * power))，空间复杂度 O(n * power)，其中 n、m 分别为节点数与边数。
# ============================================================================

class Solution:
    def minTimeMaxPower(
        self,
        n: int,
        edges: list[list[int]],
        power: int,
        cost: list[int],
        source: int,
        target: int,
    ) -> list[int]:
        # 构建有向图邻接表
        g = [[] for _ in range(n)]
        for u, v, t in edges:
            g[u].append((v, t))
        # dist[u][p] 表示到达 u 且剩余电量为 p 的最少时间
        dist = [[inf] * (power + 1) for _ in range(n)]
        dist[source][power] = 0
        # 小根堆存 (d, -p, u)，时间相同时优先出队剩余电量更大者
        pq = [(0, -power, source)]
        while pq:
            d, p, u = heappop(pq)
            p = -p
            # 首次弹出 target 即为最短时间与最大剩余电量
            if u == target:
                return [d, p]
            # 剪枝过期状态以及电量不足以转发的状态
            if d > dist[u][p] or p < cost[u]:
                continue
            p -= cost[u]
            for v, t in g[u]:
                nd = d + t
                # 尝试松弛邻居状态并压入优先队列
                if nd < dist[v][p]:
                    dist[v][p] = nd
                    heappush(pq, (nd, -p, v))
        return [-1, -1]
