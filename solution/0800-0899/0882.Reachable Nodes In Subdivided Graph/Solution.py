# ============================================================================
# 882. 细分图中的可到达节点 - 方法一：Dijkstra 最短路
#
# 【算法思路】
# 边 [u, v, cnt] 细分出 cnt 个新节点后，u 到 v 的边权等价于 cnt + 1。无需显式建出细分点，直接在原图上以 cnt + 1 为边权跑堆优化 Dijkstra，求出节点 0 到所有原节点的最短距离 dist[u]。
# 首先统计所有 dist[u] <= maxMoves 的原节点数量。再枚举每条原边 (u, v, cnt)：从 u 端出发最多能覆盖边上 a = min(cnt, max(0, maxMoves - dist[u])) 个细分点，从 v 端出发最多能覆盖 b = min(cnt, max(0, maxMoves - dist[v])) 个细分点。
# 两端覆盖可能重叠，但总数不超过该边上的细分点数 cnt，因此该边贡献的可达细分点数为 min(cnt, a + b)，全部累加即得答案。
#
# 【图示推演】
# 示例：edges = [[0,1,10],[0,2,1],[1,2,2]], maxMoves = 6, n = 3
# 原图边权：(0,1)=11, (0,2)=2, (1,2)=3
# Dijkstra 最短路：dist[0]=0, dist[2]=2, dist[1]=5（均 <= 6，原节点可达 3 个）
# 各边细分点贡献：
#   边(0,1,cnt=10): a=6, b=1 -> min(10, 6+1) = 7
#   边(0,2,cnt=1):  a=1, b=1 -> min(1, 1+1)  = 1
#   边(1,2,cnt=2):  a=1, b=2 -> min(2, 1+2)  = 2
# 总计：3 + 7 + 1 + 2 = 13
#
# 【复杂度分析】
# - 时间复杂度：O(n + m log m)，其中 n 为原节点数，m 为边数，Dijkstra 堆操作耗时 O(m log m)。
# - 空间复杂度：O(n + m)，用于存储邻接表、距离数组与优先队列。
# ============================================================================

class Solution:
    def reachableNodes(self, edges: list[list[int]], maxMoves: int, n: int) -> int:
        g = defaultdict(list)
        # 构建带权无向图，每条边权为细分点数 cnt + 1
        for u, v, cnt in edges:
            g[u].append((v, cnt + 1))
            g[v].append((u, cnt + 1))
        q = [(0, 0)]
        dist = [0] + [inf] * n
        while q:
            d, u = heappop(q)
            for v, cnt in g[u]:
                # Dijkstra 松弛：发现更短路径时更新 dist 并入堆
                if (t := d + cnt) < dist[v]:
                    dist[v] = t
                    heappush(q, (t, v))
        # 统计所有最短路不超过 maxMoves 的原节点数
        ans = sum(d <= maxMoves for d in dist)
        for u, v, cnt in edges:
            a = min(cnt, max(0, maxMoves - dist[u]))
            b = min(cnt, max(0, maxMoves - dist[v]))
            # 计算每条边上从两端出发可达的细分节点总数
            ans += min(cnt, a + b)
        return ans
