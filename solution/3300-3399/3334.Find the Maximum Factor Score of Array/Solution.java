// clang-format off
// ============================================================================
// 3334. 数组的最大因子得分 - 方法一：前后缀分解
// 【算法思路】
// 题目允许最多移除一个元素，求剩余元素 GCD 与 LCM 乘积的最大值。
// 预处理后缀数组 sufGcd[i] 和 sufLcm[i]，分别表示 nums[i..n-1] 的最大公约数与最小公倍数（约定空后缀 GCD=0、LCM=1）。
// 初始答案为不移除元素时的 sufGcd[0] * sufLcm[0]；随后从左到右维护前缀 preGcd、preLcm，枚举移除下标 i，合并前缀与 suf[i+1] 更新答案。
// 【图示推演】
// 示例：nums = [2, 4, 8, 16]
// 后缀 sufGcd = [2, 4, 8, 16, 0]，sufLcm = [16, 16, 16, 16, 1]
// 不移除：2 * 16 = 32
// 移除 i=0(2)：gcd(0,4)*lcm(1,16) = 4 * 16 = 64
// 移除 i=1(4)：gcd(2,8)*lcm(2,16) = 2 * 16 = 32 -> 最终最大值 64
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 M = max(nums)，前后缀遍历与每次 gcd/lcm 计算共 O(n log M)。
// 空间复杂度：O(n)，存储后缀 GCD 与后缀 LCM 数组。
// ============================================================================
// clang-format on

class Solution {
    public long maxScore(int[] nums) {
        int n = nums.length;
        long[] sufGcd = new long[n + 1];
        long[] sufLcm = new long[n + 1];
        sufLcm[n] = 1;
        for (int i = n - 1; i >= 0; --i) {
            // 从右向左预处理后缀 GCD
            sufGcd[i] = gcd(sufGcd[i + 1], nums[i]);
            // 从右向左预处理后缀 LCM
            sufLcm[i] = lcm(sufLcm[i + 1], nums[i]);
        }
        // 初始答案为不移除任何元素时的因子得分
        long ans = sufGcd[0] * sufLcm[0];
        long preGcd = 0, preLcm = 1;
        for (int i = 0; i < n; ++i) {
            // 枚举移除 nums[i]，合并前缀与后缀 [i+1..n-1] 更新最大得分
            ans = Math.max(ans, gcd(preGcd, sufGcd[i + 1]) * lcm(preLcm, sufLcm[i + 1]));
            preGcd = gcd(preGcd, nums[i]);
            preLcm = lcm(preLcm, nums[i]);
        }
        return ans;
    }

    private long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}
