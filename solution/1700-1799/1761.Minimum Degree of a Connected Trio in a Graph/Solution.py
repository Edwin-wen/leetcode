# ============================================================================
# 1761. 一个图中连通三元组的最小度数 - 方法一：暴力枚举
#
# 【算法思路】
# 连通三元组由三个两两相连的节点 (i, j, k) 构成，其内部恰好包含 3 条边，这 3 条边对三元组内节点度数总和贡献了 6。
# 因此该连通三元组的外部度数等于 deg[i] + deg[j] + deg[k] - 6。
# 使用邻接矩阵 g 存储边关系并统计各点度数 deg，枚举所有满足 i < j < k 的三元组，先判 g[i][j] 剪枝，再判 g[i][k] && g[j][k] 更新最小值。
#
# 【图示推演】
# 以 n = 6, edges = [[1,2],[1,3],[3,2],[4,1],[5,2],[3,6]] 为例：
#   各点度数（0-based）：deg[0]=3, deg[1]=3, deg[2]=3, deg[3]=1, deg[4]=1, deg[5]=1
#   枚举三元组 (0, 1, 2)：g[0][1]=g[0][2]=g[1][2]=true -> 构成连通三元组
#   三元组度数 = deg[0] + deg[1] + deg[2] - 6 = 3 + 3 + 3 - 6 = 3
#   无其他连通三元组 -> 返回 3
#
# 【复杂度分析】
# 时间复杂度：O(n^3)，三重循环枚举所有节点三元组。
# 空间复杂度：O(n^2)，用于存储邻接矩阵 g。
# ============================================================================

def min(a: int, b: int) -> int:
    return a if a < b else b


class Solution:
    def minTrioDegree(self, n: int, edges: list[list[int]]) -> int:
        g = [[False] * n for _ in range(n)]
        deg = [0] * n
        for u, v in edges:
            u, v = u - 1, v - 1
            # 在邻接矩阵中标记无向边并统计各节点度数
            g[u][v] = g[v][u] = True
            deg[u] += 1
            deg[v] += 1
        ans = inf
        for i in range(n):
            for j in range(i + 1, n):
                # 仅当 i 与 j 之间有边时才枚举第三个节点 k
                if g[i][j]:
                    for k in range(j + 1, n):
                        if g[i][k] and g[j][k]:
                            # 更新连通三元组的最小外部度数（三点度数之和减 6）
                            ans = min(ans, deg[i] + deg[j] + deg[k] - 6)
        return -1 if ans == inf else ans
