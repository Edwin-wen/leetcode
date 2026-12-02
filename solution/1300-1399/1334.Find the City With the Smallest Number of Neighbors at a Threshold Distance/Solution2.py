# ============================================================================
# 1334. 阈值距离内邻居最少的城市 - 方法二：Floyd 算法
# 【算法思路】
# 使用 Floyd-Warshall 全源最短路算法，初始化邻接矩阵 g 并令 g[k][k] = 0，依次枚举中转点 k、起点 i、终点 j 进行松弛：g[i][j] = min(g[i][j], g[i][k] + g[k][j])。
# 求出任意两点间最短距离后，从编号 n-1 倒序向 0 统计每行不超过 distanceThreshold 的城市数，严格更小时更新答案。
# 【图示推演】
# 示例: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4
# Floyd 松弛后最短路矩阵:
# row 0: [0, 3, 4, 5] -> <=4 的个数为 3
# row 1: [3, 0, 1, 2] -> <=4 的个数为 4
# row 2: [4, 1, 0, 1] -> <=4 的个数为 4
# row 3: [5, 2, 1, 0] -> <=4 的个数为 3 -> 倒序遍历保留编号更大的 ans = 3
# 【复杂度分析】
# 时间复杂度：O(n^3)，三重循环完成全源最短路松弛。
# 空间复杂度：O(n^2)，存储全源最短距离矩阵 g。
# ============================================================================

class Solution:
    def findTheCity(
        self, n: int, edges: list[list[int]], distanceThreshold: int
    ) -> int:
        g = [[inf] * n for _ in range(n)]
        for f, t, w in edges:
            g[f][t] = g[t][f] = w

        # Floyd 算法枚举中转点 k 求全源最短路
        for k in range(n):
            g[k][k] = 0
            for i in range(n):
                for j in range(n):
                    # g[i][j] = min(g[i][j], g[i][k] + g[k][j])
                    # 经由 k 中转更短时更新 g[i][j]
                    if g[i][k] + g[k][j] < g[i][j]:
                        g[i][j] = g[i][k] + g[k][j]

        ans, cnt = n, inf
        # 倒序枚举城市编号，严格更小时更新答案
        for i in range(n - 1, -1, -1):
            t = sum(d <= distanceThreshold for d in g[i])
            if t < cnt:
                cnt, ans = t, i
        return ans
