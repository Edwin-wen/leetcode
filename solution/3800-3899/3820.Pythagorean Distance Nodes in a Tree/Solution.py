# ============================================================================
# 3820. 树上的勾股距离节点 - 方法一：BFS + 枚举
# 【算法思路】
# 树中任意两点间的距离等于以其中一个点为源点做广度优先搜索（BFS）得到的最短路径边数。
# 分别以 x、y、z 为起点执行三次 BFS，得到所有节点到这三个目标节点的距离数组 d1、d2、d3；随后枚举每个节点 u，将其三个距离升序排列为 a <= b <= c，判断是否满足 a^2 + b^2 == c^2（注意使用 64 位整数防止平方溢出）。
# 【图示推演】
# 以 n = 4, edges = [[0,1],[0,2],[0,3]], x = 1, y = 2, z = 3 为例：
#   BFS(1) -> d1 = [1, 0, 2, 2]
#   BFS(2) -> d2 = [1, 2, 0, 2]
#   BFS(3) -> d3 = [1, 2, 2, 0]
#   节点 0: (1,1,1) -> 1+1 != 1 (否); 节点 1,2,3: (0,2,2) -> 0+4 == 4 (是) => 共 3 个。
# 【复杂度分析】
# 时间复杂度：O(n)，建图、三次 BFS 与枚举校验均为线性时间。
# 空间复杂度：O(n)，用于存储邻接表、BFS 队列与三个距离数组。
# ============================================================================

class Solution:
    def specialNodes(
        self, n: int, edges: list[list[int]], x: int, y: int, z: int
    ) -> int:
        g = [[] for _ in range(n)]
        for u, v in edges:
            g[u].append(v)
            g[v].append(u)

        def bfs(i: int) -> list[int]:
            q = deque([i])
            dist = [inf] * n
            dist[i] = 0
            while q:
                for _ in range(len(q)):
                    u = q.popleft()
                    for v in g[u]:
                        # 首次到达节点 v 时更新最短距离并入队
                        if dist[v] > dist[u] + 1:
                            dist[v] = dist[u] + 1
                            q.append(v)
            return dist

        # 分别从 x、y、z 出发执行 BFS 求单源最短路
        d1 = bfs(x)
        d2 = bfs(y)
        d3 = bfs(z)
        ans = 0
        for a, b, c in zip(d1, d2, d3):
            s = a + b + c
            a, c = min(a, b, c), max(a, b, c)
            b = s - a - c
            # 取最小、最大与中间值后校验是否满足勾股定理
            if a * a + b * b == c * c:
                ans += 1
        return ans
