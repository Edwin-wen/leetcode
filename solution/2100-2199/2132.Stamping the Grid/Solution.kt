// ============================================================================
// 2132. 用邮票贴满网格图 - 方法一：二维前缀和 + 二维差分
// 【算法思路】
// 先构造二维前缀和数组 s，以便 O(1) 查询任意大小为 stampHeight x stampWidth 的子矩阵内是否存在被占据的格子（1）。
// 枚举所有不越界的邮票左上角 (i, j)，若该区域内 1 的数量为 0，则贪心贴上一张邮票，并用二维差分数组 d 在 O(1) 内将该区域覆盖次数 +1；最后对 d 求二维前缀和还原每个格子的覆盖次数，若存在空格子覆盖次数为 0 则返回 false。
// 【图示推演】
// 以 5x4 网格 (首列全 1，其余全 0) 和 4x3 邮票为例：
//   前缀和判定: (1,2)..(4,4) 和为 0 -> 差分标记覆盖区域 1
//               (2,2)..(5,4) 和为 0 -> 差分标记覆盖区域 2
//   还原差分矩阵: 所有 0 格子覆盖次数均 >= 1 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(m * n)，空间复杂度：O(m * n)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================

class Solution {
    fun possibleToStamp(grid: Array<IntArray>, stampHeight: Int, stampWidth: Int): Boolean {
        val m = grid.size
        val n = grid[0].size

        var prefix_sums_matrix = Array(m + 1) { IntArray(n + 1) }
        var diff_matrix = Array(m + 1) { IntArray(n + 1) }
        var sum_matrix = Array(m + 1) { IntArray(n + 1) }

        for (i in 0..<m) {
            for (j in 0..<n) {
                // 构建二维前缀和矩阵，用于 O(1) 查询区域内占据格子数
                prefix_sums_matrix[i + 1][j + 1] =
                    prefix_sums_matrix[i + 1][j] +
                    prefix_sums_matrix[i][j + 1] -
                    prefix_sums_matrix[i][j] +
                    grid[i][j]
            }
        }

        for (i in 0..<m) {
            for (j in 0..<n) {
                if (grid[i][j] != 0) {
                    continue
                }

                val bottom = i + stampHeight
                val right = j + stampWidth

                if (bottom > m || right > n) {
                    continue
                }

                val sum = prefix_sums_matrix[bottom][right] -
                    prefix_sums_matrix[bottom][j] -
                    prefix_sums_matrix[i][right] +
                    prefix_sums_matrix[i][j]

                if (sum == 0) {
                    diff_matrix[i][j] += 1
                    diff_matrix[bottom][right] += 1

                    diff_matrix[i][right] -= 1
                    diff_matrix[bottom][j] -= 1
                }
            }
        }

        for (i in 0..<m) {
            // 若区域内全为空格子，则在二维差分矩阵中标记该邮票覆盖 +1
            for (j in 0..<n) {
                if (grid[i][j] != 0) {
                    continue
                }

                val sum = sum_matrix[i][j + 1] +
                    sum_matrix[i + 1][j] -
                    sum_matrix[i][j] +
                    diff_matrix[i][j]

                if (sum == 0) {
                    // 若某空格子还原后的覆盖次数为 0，则无法贴满返回 false
                    return false
                }

                sum_matrix[i + 1][j + 1] = sum
            }
        }

        return true
    }
}
