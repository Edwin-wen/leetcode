# ============================================================================
# 1334. 阈值距离内邻居最少的城市 - 方法二：Floyd 算法
# 【题目描述】
# 有 n 个城市，按从 0 到 n-1 编号。给你一个边数组 edges，其中 edges[i] = [from_i, to_i, weight_i] 代表 from_i 和 to_i_ 两个城市之间的双向加权边，距离阈值是一个整数 distanceThreshold。
#
# 返回在路径距离限制为 distanceThreshold 以内可到达城市最少的城市。如果有多个这样的城市，则返回编号最大的城市。
#
# 注意，连接城市 i 和 j 的路径的距离等于沿该路径的所有边的权重之和。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], distanceThreshold = 4
# 输出：3
# 解释：城市分布图如上。
# 每个城市阈值距离 distanceThreshold = 4 内的邻居城市分别是：
# 城市 0 -> [城市 1, 城市 2]
# 城市 1 -> [城市 0, 城市 2, 城市 3]
# 城市 2 -> [城市 0, 城市 1, 城市 3]
# 城市 3 -> [城市 1, 城市 2]
# 城市 0 和 3 在阈值距离 4 以内都有 2 个邻居城市，但是我们必须返回城市 3，因为它的编号最大。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：n = 5, edges = [[0,1,2],[0,4,8],[1,2,3],[1,4,2],[2,3,1],[3,4,1]], distanceThreshold = 2
# 输出：0
# 解释：城市分布图如上。
# 每个城市阈值距离 distanceThreshold = 2 内的邻居城市分别是：
# 城市 0 -> [城市 1]
# 城市 1 -> [城市 0, 城市 4]
# 城市 2 -> [城市 3, 城市 4]
# 城市 3 -> [城市 2, 城市 4]
# 城市 4 -> [城市 1, 城市 2, 城市 3]
# 城市 0 在阈值距离 2 以内只有 1 个邻居城市。
#
# 提示：
#
# - 2 <= n <= 100
#
# - 1 <= edges.length <= n * (n - 1) / 2
#
# - edges[i].length == 3
#
# - 0 <= from_i < to_i < n
#
# - 1 <= weight_i, distanceThreshold <= 10^4
#
# - 所有 (from_i, to_i) 都是不同的。
#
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
