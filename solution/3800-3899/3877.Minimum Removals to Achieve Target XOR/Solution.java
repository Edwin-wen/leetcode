// clang-format off
// ============================================================================
// 3877. 达到目标异或值的最少删除次数 - 方法一：0-1 背包动态规划
//
// 【算法思路】
// 删除最少元素使剩余元素异或和等于 target，等价于从 nums 中保留尽可能多的元素使它们的异或和等于 target，最终删除次数为 n - 最大保留数。
// 设数组最大值的二进制位数为 m，则任意子集的异或和必小于 2^m；若 target >= 2^m，直接返回 -1。
// 定义 f[i][j] 表示前 i 个元素中选出若干个、异或和恰好为 j 时最多能保留的元素个数。初始 f[0][0] = 0，其余为负无穷；状态转移为 f[i][j] = max(f[i - 1][j], f[i - 1][j ^ x] + 1)（不选或选当前元素 x）。
//
// 【图示推演】
// 示例: nums = [1, 2, 3], target = 2 -> mx = 3, m = 2, 2^m = 4
//   初始: f[0] = [0, -inf, -inf, -inf]
//   i=1 (x=1): f[1] = [0, 1, -inf, -inf]
//   i=2 (x=2): f[2] = [0, 1, 1, 2]
//   i=3 (x=3): f[3][2] = max(f[2][2]=1, f[2][2^3=1]+1=2) = 2 (保留 [1, 3])
//   最少删除次数 = 3 - 2 = 1
//
// 【复杂度分析】
// 时间复杂度：O(n * 2^m)，其中 n <= 40，2^m <= 16384。
// 空间复杂度：O(n * 2^m)，用于存储二维 DP 状态表。
// ============================================================================
// clang-format on

class Solution {
    public int minRemovals(int[] nums, int target) {
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }
        int m = 32 - Integer.numberOfLeadingZeros(mx);
        // target 超出 2^m - 1 时不可能凑出，直接返回 -1
        if ((1 << m) <= target) {
            return -1;
        }

        int n = nums.length;
        int[][] f = new int[n + 1][1 << m];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(f[i], Integer.MIN_VALUE);
        }
        // 初始状态：前 0 个元素异或和为 0 时保留 0 个
        f[0][0] = 0;

        for (int i = 1; i <= n; i++) {
            int x = nums[i - 1];
            for (int j = 0; j < (1 << m); j++) {
                // 0-1 背包转移：不选或选当前元素 x
                f[i][j] = Math.max(f[i - 1][j], f[i - 1][j ^ x] + 1);
            }
        }

        if (f[n][target] < 0) {
            return -1;
        }
        return n - f[n][target];
    }
}
