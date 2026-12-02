# ============================================================================
# 764. 最大加号标志 - 方法一：动态规划
# 【算法思路】
# 以网格 (i, j) 为中心的最大加号阶数，等于该点向上、下、左、右四个方向连续 1 的长度（含自身）的最小值。定义 dp[i][j] 初始为 n，先将所有地雷位置 mines 标记为 0。
# 对每一行/列 i，使用双指针 j（从 0 到 n-1）和 k（从 n-1 到 0）在一趟循环内同步维护四个方向的连续 1 计数 left、right、up、down，并将对应位置的 dp 值与四向计数逐一取最小值。最终全表 dp 的最大值即为答案。
# 【图示推演】
# 以 n = 3, mines = [[0, 0]] 为例：
#   网格：0 1 1 / 1 1 1 / 1 1 1
#   中心 (1, 1) 四方向连续 1 长度：left=2, right=2, up=2, down=2 -> dp[1][1] = 2
#   其余边缘点至少有一个方向长度为 1（或自身为 0），故最大加号阶数为 2。
# 【复杂度分析】
# 时间复杂度：O(n^2)，每个格子在四个方向各被线性扫描一次。
# 空间复杂度：O(n^2)，用于存储 n x n 的状态数组 dp。
# ============================================================================

class Solution:
    def orderOfLargestPlusSign(self, n: int, mines: list[list[int]]) -> int:
        dp = [[n] * n for _ in range(n)]
        for x, y in mines:
            # 将地雷坐标对应的格子初始化为 0
            dp[x][y] = 0
        for i in range(n):
            left = right = up = down = 0
            # 正向 j 与逆向 k 同步扫描，计算四个方向的连续 1 长度
            for j, k in zip(range(n), reversed(range(n))):
                left = left + 1 if dp[i][j] else 0
                right = right + 1 if dp[i][k] else 0
                up = up + 1 if dp[j][i] else 0
                down = down + 1 if dp[k][i] else 0
                # 用四方向连续 1 长度的最小值更新 dp
                dp[i][j] = min(dp[i][j], left)
                dp[i][k] = min(dp[i][k], right)
                dp[j][i] = min(dp[j][i], up)
                dp[k][i] = min(dp[k][i], down)
        return max(max(v) for v in dp)
