# ============================================================================
# 2608. 图中的最短环 - 方法二：枚举点 + BFS
# 【算法思路】
# 构建无向图邻接表 g 后，枚举每个顶点作为源点执行 BFS，队列中同时记录当前节点 u 及其父节点 fa。
# BFS 扩展邻居 v 时，若 v 未访问过则更新 dist[v] = dist[u] + 1 并入队；
# 若 v 已访问过且 v != fa，说明从源点出发存在两条不同路径到达 (u, v)，闭合出一个环，长度为 dist[u] + dist[v] + 1，更新全局最小值。
# 【图示推演】
# 从源点 0 出发 BFS (环 0-1-2-0)：
#   出队 (0, fa=-1): 扩展 1(dist=1, fa=0), 2(dist=1, fa=0)
#   出队 (1, fa=0): 邻居 2 已访问且 2 != 0 -> 环长 = dist[1] + dist[2] + 1 = 3
#   枚举所有源点取最小环长，若仍为无穷大则返回 -1
# 【复杂度分析】
# 时间复杂度：O(n * (n + m))，其中 n 为顶点数，m 为边数。
# 空间复杂度：O(n + m)。
# ============================================================================

class Solution:
    def findShortestCycle(self, n: int, edges: list[list[int]]) -> int:
        def bfs(u: int) -> int:
            dist = [-1] * n
            dist[u] = 0
            # 队列记录 (当前节点, 父节点)
            q = deque([(u, -1)])
            ans = inf
            while q:
                u, fa = q.popleft()
                for v in g[u]:
                    if dist[v] < 0:
                        dist[v] = dist[u] + 1
                        q.append((v, u))
                    # 遇到非父节点的已访问邻居即找到环，更新最短长度
                    elif v != fa:
                        ans = min(ans, dist[u] + dist[v] + 1)
            return ans

        g = defaultdict(list)
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)
        # 枚举全部起点求全局最短环
        ans = min(bfs(i) for i in range(n))
        return ans if ans < inf else -1
