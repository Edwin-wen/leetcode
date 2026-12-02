// clang-format off
// ============================================================================
// 1981. 最小化目标值与所选元素的差 - 方法一：动态规划（分组背包 + 滚动数组）
//
// 【算法思路】
// 1. 每行必须恰好选一个数，属于分组背包可达性问题。由于 m, n, mat[i][j] <= 70，最大可能和不超过 4900，可直接布尔 DP。
// 2. 用滚动数组 f[j] 表示前若干行能否凑出总和 j，初始 f = {true}（0 行凑出和 0）。
// 3. 遍历新的一行 row，新数组 g 的长度为 len(f) + max(row)；对 row 中每个元素 x，若 f[j - x] 为真则置 g[j] = true。
// 4. 所有行处理完毕后，遍历 f 中所有可达的和 j，取 |j - target| 的最小值。
//
// 【图示推演】
// 示例：mat = [[1, 2], [4, 5]], target = 6
//   初始 f 可达和：{0}
//   第 1 行 [1, 2] -> 可达和：{1, 2}
//   第 2 行 [4, 5] -> 可达和：{5, 6, 7}
//   与 target=6 的最小绝对差为 |6 - 6| = 0
//
// 【复杂度分析】
// 时间复杂度：O(m² * n * C)，其中 m、n 为矩阵行列数，C 为矩阵元素最大值（<= 70）。
// 空间复杂度：O(m * C)，滚动数组长度不超过所有行最大值之和。
// ============================================================================
// clang-format on

class Solution {
    public int minimizeTheDifference(int[][] mat, int target) {
        boolean[] f = {true};
        for (var row : mat) {
            int mx = 0;
            for (int x : row) {
                mx = Math.max(mx, x);
            }
            // 根据当前行最大值动态扩展可达和数组 g
            boolean[] g = new boolean[f.length + mx];
            for (int x : row) {
                for (int j = x; j < f.length + x; ++j) {
                    // 分组背包转移：若 j-x 可达，则加上当前行元素 x 后 j 可达
                    g[j] |= f[j - x];
                }
            }
            f = g;
        }
        int ans = 1 << 30;
        for (int j = 0; j < f.length; ++j) {
            if (f[j]) {
                // 在所有可达和中找出与 target 绝对差最小的值
                ans = Math.min(ans, Math.abs(j - target));
            }
        }
        return ans;
    }
}
