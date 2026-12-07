// clang-format off
// ============================================================================
// 3251. 单调数组对的数目 II - 方法一：动态规划 + 前缀和优化
// 【算法思路】
// 设 f[i][j] 表示构造前 i+1 个位置且 arr1[i] = j 时的单调数组对数目。由 arr1[i-1] <= arr1[i] 得 j' <= j，由 arr2[i-1] >= arr2[i] 即 nums[i-1] - j' >= nums[i] - j 得 j' <= j + nums[i-1] - nums[i]。
// 综合两约束得 j' <= k = min(j, j + nums[i-1] - nums[i])。对上一行 f[i-1] 预处理前缀和 g，即可 O(1) 转移 f[i][j] = g[k]（k >= 0）。
// 【图示推演】
// 以 nums = [2, 3, 2] 为例：
// i=0 (nums[0]=2): f[0] = [1, 1, 1, 0]
// i=1 (nums[1]=3): 前缀和 g = [1, 2, 3, 3]，k = min(j, j-1) = j-1 -> f[1] = [0, 1, 2, 3]
// i=2 (nums[2]=2): 前缀和 g = [0, 1, 3, 6]，k = min(j, j+1) = j -> f[2] = [0, 1, 3, 0]
// 答案 = sum(f[2][0..2]) = 0 + 1 + 3 = 4。
// 【复杂度分析】
// 时间复杂度 O(nm)，空间复杂度 O(nm)，其中 n 为数组长度，m = max(nums)。
// ============================================================================
// clang-format on

class Solution {
    public int countOfPairs(int[] nums) {
        final int mod = (int) 1e9 + 7;
        int n = nums.length;
        int m = Arrays.stream(nums).max().getAsInt();
        int[][] f = new int[n][m + 1];
        for (int j = 0; j <= nums[0]; ++j) {
            f[0][j] = 1;
        }
        int[] g = new int[m + 1];
        for (int i = 1; i < n; ++i) {
            g[0] = f[i - 1][0];
            for (int j = 1; j <= m; ++j) {
                // 递推上一行 f[i-1] 的前缀和
                g[j] = (g[j - 1] + f[i - 1][j]) % mod;
            }
            for (int j = 0; j <= nums[i]; ++j) {
                // 确定前驱下标 j' 的上界 k = min(j, j + nums[i-1] - nums[i])
                int k = Math.min(j, j + nums[i - 1] - nums[i]);
                if (k >= 0) {
                    // 当上界非负时直接用前缀和 g[k] 转移
                    f[i][j] = g[k];
                }
            }
        }
        int ans = 0;
        for (int j = 0; j <= nums[n - 1]; ++j) {
            ans = (ans + f[n - 1][j]) % mod;
        }
        return ans;
    }
}
