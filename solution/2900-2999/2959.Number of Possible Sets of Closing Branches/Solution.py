# ============================================================================
# 2959. 关闭分部的可行集合数目 - 方法一：二进制枚举 + Floyd 算法
#
# 【算法思路】
# 由于分部数量 n <= 10，可用长度为 n 的二进制掩码 mask 枚举所有「保留的分部集合」（共 2^n 种）。
# 对每个 mask，仅保留两端都在集合内的道路（重边取最小权值）建邻接矩阵 g，并对集合内节点运行 Floyd 算法求全源最短路。
# 最后检查集合中任意两点 (i, j) 的最短距离是否均 <= maxDistance，全部满足则可行方案数加 1。
#
# 【图示推演】
# 以 n = 3, maxDistance = 5, roads = [[0,1,2],[1,2,10],[0,2,10]] 为例：
#   mask=000(空), 001({0}), 010({1}), 100({2}): 节点数 <= 1，距离均为 0 <= 5 -> 4 种可行
#   mask=011({0,1}): dist(0,1)=2 <= 5 -> 可行 (+1)
#   mask=101({0,2}), 110({1,2}), 111({0,1,2}): 含距离 10 > 5 -> 不可行
#   总计返回 5
#
# 【复杂度分析】
# 时间复杂度：O(2^n * (n^3 + m))，枚举 2^n 个子集，每个子集建图 O(m) 并跑 Floyd O(n^3)。
# 空间复杂度：O(n^2)，存储邻接矩阵 g。
# ============================================================================

class Solution:
    def numberOfSets(self, n: int, maxDistance: int, roads: list[list[int]]) -> int:
        ans = 0
        # 二进制枚举保留的分部集合 mask
        for mask in range(1 << n):
            g = [[inf] * n for _ in range(n)]
            for u, v, w in roads:
                # 仅加入两端均在保留集合中的道路，重边取最小值
                if mask >> u & 1 and mask >> v & 1:
                    g[u][v] = min(g[u][v], w)
                    g[v][u] = min(g[v][u], w)
            for k in range(n):
                # 以保留节点 k 为中转点执行 Floyd 松弛
                if mask >> k & 1:
                    g[k][k] = 0
                    for i in range(n):
                        for j in range(n):
                            # g[i][j] = min(g[i][j], g[i][k] + g[k][j])
                            if g[i][k] + g[k][j] < g[i][j]:
                                g[i][j] = g[i][k] + g[k][j]
            # 检查保留集合内所有点对的最短距离是否均 <= maxDistance
            if all(
                g[i][j] <= maxDistance
                for i in range(n)
                for j in range(n)
                if mask >> i & 1 and mask >> j & 1
            ):
                ans += 1
        return ans
