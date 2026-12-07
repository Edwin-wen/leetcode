// clang-format off
// ============================================================================
// 3366. 最小数组和 - 方法一：动态规划
//
// 【算法思路】
// 记题目中的 k 为 d。定义三维 DP 状态 f[i][j][k] 表示处理完前 i 个元素，恰好使用了 j 次操作 1 与 k 次操作 2 后的最小数组和。
// 对于第 i 个元素 x = nums[i-1]，共有 5 种合法转移方式：不操作、仅做操作 1（变为 ceil(x/2)）、仅做操作 2（需 x >= d，变为 x - d）、先操作 1 再操作 2（需 ceil(x/2) >= d）、先操作 2 再操作 1（需 x >= d）。
// 最终答案即为 f[n][j][k] 在所有 0 <= j <= op1、0 <= k <= op2 范围内的最小值。
//
// 【图示推演】
// 对当前元素 x 的状态转移分支：
//   f[i-1][j][k]     + x                (不使用任何操作)
//   f[i-1][j-1][k]   + ceil(x/2)        (仅操作 1)
//   f[i-1][j][k-1]   + (x - d)          (仅操作 2，要求 x >= d)
//   f[i-1][j-1][k-1] + ceil(x/2) - d    (先操作 1 再操作 2，要求 ceil(x/2) >= d)
//   f[i-1][j-1][k-1] + ceil((x-d)/2)    (先操作 2 再操作 1，要求 x >= d)
//
// 【复杂度分析】
// 时间复杂度：O(n * op1 * op2)，其中 n 为数组长度。
// 空间复杂度：O(n * op1 * op2)，用于存储三维 DP 表 f。
// ============================================================================
// clang-format on

class Solution {
    public int minArraySum(int[] nums, int d, int op1, int op2) {
        int n = nums.length;
        // f[i][j][k] 表示前 i 个数用 j 次操作 1 和 k 次操作 2 的最小和
        int[][][] f = new int[n + 1][op1 + 1][op2 + 1];
        final int inf = 1 << 29;
        for (var g : f) {
            for (var h : g) {
                Arrays.fill(h, inf);
            }
        }
        f[0][0][0] = 0;
        for (int i = 1; i <= n; ++i) {
            int x = nums[i - 1];
            for (int j = 0; j <= op1; ++j) {
                for (int k = 0; k <= op2; ++k) {
                    // 情况 1：当前元素 x 不执行任何操作
                    f[i][j][k] = f[i - 1][j][k] + x;
                    if (j > 0) {
                        // 情况 2：仅对 x 执行操作 1（除 2 向上取整）
                        f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j - 1][k] + (x + 1) / 2);
                    }
                    if (k > 0 && x >= d) {
                        // 情况 3：仅对 x 执行操作 2（减去 d）
                        f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j][k - 1] + (x - d));
                    }
                    if (j > 0 && k > 0) {
                        int y = (x + 1) / 2;
                        if (y >= d) {
                            // 情况 4：先操作 1 再操作 2
                            f[i][j][k] = Math.min(f[i][j][k], f[i - 1][j - 1][k - 1] + (y - d));
                        }
                        if (x >= d) {
                            // 情况 5：先操作 2 再操作 1
                            f[i][j][k]
                                = Math.min(f[i][j][k], f[i - 1][j - 1][k - 1] + (x - d + 1) / 2);
                        }
                    }
                }
            }
        }
        int ans = inf;
        for (int j = 0; j <= op1; ++j) {
            for (int k = 0; k <= op2; ++k) {
                ans = Math.min(ans, f[n][j][k]);
            }
        }
        return ans;
    }
}
