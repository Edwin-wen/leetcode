// clang-format off
// ============================================================================
// 3836. 恰好 K 个下标对的最大得分 - 方法一：动态规划
//
// 【算法思路】
// 由于所选的 k 对下标在两个数组中均需严格递增，可用三维动态规划刻画前缀决策：令 f[i][j][k] 表示从 nums1 前 i 个元素和 nums2 前 j 个元素中恰好选出 k 对的最大得分。
// 初始化所有状态为负无穷（防溢出取极小安全值），仅 f[0][0][0] = 0。转移有三种选择：跳过 nums1[i-1]（来自 f[i-1][j][k]）、跳过 nums2[j-1]（来自 f[i][j-1][k]）、或将二者配对（来自 f[i-1][j-1][k-1] + nums1[i-1] * nums2[j-1]），最终返回 f[n][m][K]。
//
// 【图示推演】
// 以 nums1 = [1, 3, 2], nums2 = [4, 5, 1], K = 2 为例：
//   配对 (i=2, j=1): nums1[1]*nums2[0] = 3*4 = 12 -> f[2][1][1] = 12
//   配对 (i=3, j=2): f[2][1][1] + nums1[2]*nums2[1] = 12 + 2*5 = 22 -> f[3][2][2] = 22
//   跳过 nums2[2]: f[3][3][2] = f[3][2][2] = 22。
//
// 【复杂度分析】
// - 时间复杂度：O(n * m * K)，三重循环遍历所有状态，单次转移 O(1)。
// - 空间复杂度：O(n * m * K)，用于存储三维 DP 表。
// ============================================================================
// clang-format on

class Solution {
    public long maxScore(int[] nums1, int[] nums2, int K) {
        int n = nums1.length, m = nums2.length;
        // 使用 Long.MIN_VALUE / 4 作为负无穷，避免后续运算下溢
        long NEG = Long.MIN_VALUE / 4;
        long[][][] f = new long[n + 1][m + 1][K + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                Arrays.fill(f[i][j], NEG);
            }
        }
        f[0][0][0] = 0;
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j <= m; j++) {
                for (int k = 0; k <= K; k++) {
                    if (i > 0) {
                        // 跳过 nums1[i-1] 或跳过 nums2[j-1] 的不配对转移
                        f[i][j][k] = Math.max(f[i][j][k], f[i - 1][j][k]);
                    }
                    if (j > 0) {
                        f[i][j][k] = Math.max(f[i][j][k], f[i][j - 1][k]);
                    }
                    if (i > 0 && j > 0 && k > 0) {
                        f[i][j][k] = Math.max(f[i][j][k],
                            // 将 nums1[i-1] 与 nums2[j-1] 配对组成第 k 对
                            f[i - 1][j - 1][k - 1] + (long) nums1[i - 1] * nums2[j - 1]);
                    }
                }
            }
        }
        return f[n][m][K];
    }
}
