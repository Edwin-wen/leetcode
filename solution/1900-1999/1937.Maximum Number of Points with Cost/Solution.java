// clang-format off
// ============================================================================
// 1937. 扣分后的最大得分 - 方法一：动态规划 + 前后缀最值优化
//
// 【算法思路】
// 设 f[j] 为处理到上一行且上一行选第 j 列时的最大得分。转移到当前行第 j 列时：
//   g[j] = points[i][j] + max_k (f[k] - |j - k|)。
// 拆开绝对值：当 k <= j 时为 (f[k] + k) - j，当 k >= j 时为 (f[k] - k) + j。
// 因此只需从左到右维护 lmx = max(f[k] + k)，从右到左维护 rmx = max(f[k] - k)，即可在 O(n) 内完成整行状态转移。
//
// 【图示推演】
// 以 points = [[1,2,3],[1,5,1],[3,1,1]] 为例：
//   第 0 行：f = [1, 2, 3]
//   第 1 行：lmx 扫描得 [1,2,3]→+p-j=[1,5,3]；rmx 扫描得 [3,2,1]→+p+j=[2,7,4]，综合 g = [2, 7, 4]
//   第 2 行：由 f=[2,7,4] 转移得 g = [9, 8, 7]，最大得分为 9。
//
// 【复杂度分析】
// 时间复杂度：O(mn)，每行左右各扫描一次，总计常数次遍历矩阵。
// 空间复杂度：O(n)，使用滚动一维数组保存当前行与上一行的 DP 值。
// ============================================================================
// clang-format on

class Solution {
    public long maxPoints(int[][] points) {
        int n = points[0].length;
        long[] f = new long[n];
        final long inf = 1L << 60;
        for (int[] p : points) {
            long[] g = new long[n];
            long lmx = -inf, rmx = -inf;
            for (int j = 0; j < n; ++j) {
                // 从左向右维护前缀最大值 max(f[k] + k)，更新 k <= j 方向的转移
                lmx = Math.max(lmx, f[j] + j);
                g[j] = Math.max(g[j], p[j] + lmx - j);
            }
            for (int j = n - 1; j >= 0; --j) {
                // 从右向左维护后缀最大值 max(f[k] - k)，更新 k >= j 方向的转移
                rmx = Math.max(rmx, f[j] - j);
                g[j] = Math.max(g[j], p[j] + rmx + j);
            }
            // 滚动数组替换上一行状态
            f = g;
        }
        long ans = 0;
        for (long x : f) {
            ans = Math.max(ans, x);
        }
        return ans;
    }
}