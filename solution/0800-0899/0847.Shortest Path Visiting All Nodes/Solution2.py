# ============================================================================
# 847. 访问所有节点的最短路径 - 方法二：状态压缩 + A* 算法
# 【算法思路】
# 在状态压缩最短路模型基础上，使用小根堆代替普通队列，按 f_total = dist[u][state] + f(state) 启发式出队。
# 估价函数 f(state) 统计 state 中尚未访问的节点个数；每访问一个新节点至少需 1 步，满足 f(state) <= 真实剩余步数，具有可采纳性。
# 当首次弹出 state == (1 << n) - 1 的状态时，dist[u][state] 即为全局最短路径长度。
#
# 【图示推演】
# graph = [[1,2,3],[0],[0],[0]], n = 4
# 估价 f(state) = 4 - popcount(state)
# 初始: (0,0001) 代价 0+3=3, (1,0010) 代价 0+3=3, ...
# 扩展 (1,0010) ─> (0,0011): dist=1, f=2, 优先级 1+2=3
# 扩展 (0,0011) ─> (2,0111): dist=2, f=1, 优先级 3 ─> ... ─> (3,1111) dist=4 出队返回
#
# 【复杂度分析】
# 时间复杂度：最坏情况 O(n^2 * 2^n * log(n * 2^n))，启发式剪枝下实际探索状态数显著减少。
# 空间复杂度：O(n * 2^n)，用于存储 dist 数组和优先队列。
# ============================================================================

class Solution:
    def shortestPathLength(self, graph: list[list[int]]) -> int:
        n = len(graph)

        # 估价函数 f(state)：统计掩码中仍为 0 的未访问节点数量
        def f(state):
            return sum(((state >> i) & 1) == 0 for i in range(n))

        q = []
        dist = [[inf] * (1 << n) for _ in range(n)]
        for i in range(n):
            # 将所有起点按 (f(1 << i), i, 1 << i) 推入小根堆
            heappush(q, (f(1 << i), i, 1 << i))
            dist[i][1 << i] = 0
        while q:
            _, u, state = heappop(q)
            # 终点状态首次出堆，直接返回对应最短距离
            if state == (1 << n) - 1:
                return dist[u][state]
            for v in graph[u]:
                nxt = state | (1 << v)
                # 执行最短路松弛并将新估值推入优先队列
                if dist[v][nxt] > dist[u][state] + 1:
                    dist[v][nxt] = dist[u][state] + 1
                    heappush(q, (dist[v][nxt] + f(nxt), v, nxt))
        return 0
