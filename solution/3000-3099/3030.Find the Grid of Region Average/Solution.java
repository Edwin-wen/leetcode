// clang-format off
// ============================================================================
// 3030. 找出网格的区域平均强度 - 方法一：枚举模拟
//
// 【算法思路】
// 枚举每个 3x3 子网格的左上角 (i, j)，检查其内部所有横向（3x2 条）与纵向（2x3 条）
// 相邻像素的绝对差是否均不超过 threshold。
// 若该 3x3 子网格是合法区域，则计算其 9 个像素的向下取整平均值 tot / 9，
// 并累加到这 9 个位置对应的总和矩阵 ans 中，同时将覆盖次数矩阵 ct 加一。
// 最后遍历整个网格：若 ct[i][j] == 0 则保留原像素值，否则取 ans[i][j] / ct[i][j]。
//
// 【图示推演】
// 对 3x3 子网格 (i..i+2, j..j+2)：
//   横向检查：3 行 x 2 对相邻元素 -> |a - b| <= threshold
//   纵向检查：2 列对 x 3 列       -> |a - b| <= threshold
//   合法时：avg = sum(3x3) // 9，对 9 格执行 ct += 1, ans += avg
//   汇总时：ct == 0 ? image[i][j] : ans[i][j] // ct[i][j]
//
// 【复杂度分析】
// 时间复杂度：O(mn)，其中 m、n 为网格的行列数，每个 3x3 区域检查与更新均为常数次操作。
// 空间复杂度：O(mn)，需要辅助数组 ct（及结果数组 ans）记录每个格子的覆盖次数与均值和。
// ============================================================================
// clang-format on

class Solution {
    public int[][] resultGrid(int[][] image, int threshold) {
        int n = image.length;
        int m = image[0].length;
        int[][] ans = new int[n][m];
        int[][] ct = new int[n][m];
        for (int i = 0; i + 2 < n; ++i) {
            for (int j = 0; j + 2 < m; ++j) {
                boolean region = true;
                for (int k = 0; k < 3; ++k) {
                    for (int l = 0; l < 2; ++l) {
                        // 检查 3x3 区域内所有横向相邻像素差是否 <= threshold
                        region
                            &= Math.abs(image[i + k][j + l] - image[i + k][j + l + 1]) <= threshold;
                    }
                }
                for (int k = 0; k < 2; ++k) {
                    for (int l = 0; l < 3; ++l) {
                        // 检查 3x3 区域内所有纵向相邻像素差是否 <= threshold
                        region
                            &= Math.abs(image[i + k][j + l] - image[i + k + 1][j + l]) <= threshold;
                    }
                }
                if (region) {
                    int tot = 0;
                    for (int k = 0; k < 3; ++k) {
                        for (int l = 0; l < 3; ++l) {
                            tot += image[i + k][j + l];
                        }
                    }
                    for (int k = 0; k < 3; ++k) {
                        for (int l = 0; l < 3; ++l) {
                            // 将合法区域的向下取整均值累加到覆盖的 9 个格子
                            ct[i + k][j + l]++;
                            ans[i + k][j + l] += tot / 9;
                        }
                    }
                }
            }
        }
        for (int i = 0; i < n; ++i) {
            for (int j = 0; j < m; ++j) {
                // 未被任何合法区域覆盖保留原值，否则取所属区域的平均值
                if (ct[i][j] == 0) {
                    ans[i][j] = image[i][j];
                } else {
                    ans[i][j] /= ct[i][j];
                }
            }
        }
        return ans;
    }
}
