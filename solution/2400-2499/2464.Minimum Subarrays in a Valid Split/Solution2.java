// clang-format off
// ============================================================================
// 2464. 有效分割中的最少子数组数目 - 方法二：动态规划
// 【算法思路】
// 设 f[i] 表示从下标 i 开始将后缀 nums[i..n-1] 合法分割的最少段数，边界 f[n] = 0，其余初始化为无穷大。
// 从右向左枚举左端点 i (n-1 到 0)，再枚举右端点 j (i 到 n-1)，当 gcd(nums[i], nums[j]) > 1 时，以 1 + f[j + 1] 更新 f[i]。
// 最终若 f[0] 小于无穷大则返回 f[0]，否则返回 -1。
// 【图示推演】
// 示例: nums = [2, 6, 3, 4, 3], 初始 f = [inf, inf, inf, inf, inf, 0]
// i=4 (3): j=4 gcd(3,3)=3>1 -> f[4] = 1 + f[5] = 1
// i=3 (4): j=3 gcd(4,4)=4>1 -> f[3] = 1 + f[4] = 2
// i=2 (3): j=4 gcd(3,3)=3>1 -> f[2] = 1 + f[5] = 1
// i=1 (6): j=1 gcd(6,6)=6>1 -> f[1] = 1 + f[2] = 2
// i=0 (2): j=1 gcd(2,6)=2>1 -> f[0] = 1 + f[2] = 2 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(n^2 * log M)，其中 n 为数组长度，M 为数组元素最大值。
// 空间复杂度：O(n)，一维 DP 数组占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int validSubarraySplit(int[] nums) {
        int n = nums.length;
        int inf = 0x3f3f3f3f;
        int[] f = new int[n + 1];
        for (int i = 0; i < n; ++i) {
            f[i] = inf;
        }
        // 逆序枚举起始下标 i，f[n] 默认为 0
        for (int i = n - 1; i >= 0; --i) {
            for (int j = i; j < n; ++j) {
                // 若首尾不互质，则 [i, j] 为有效子数组
                if (gcd(nums[i], nums[j]) > 1) {
                    // 用当前 1 段加剩余后缀最优解更新 f[i]
                    f[i] = Math.min(f[i], 1 + f[j + 1]);
                }
            }
        }
        return f[0] < inf ? f[0] : -1;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
