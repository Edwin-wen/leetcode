// clang-format off
// ============================================================================
// 3584. 子序列首尾元素的最大乘积 - 方法一：枚举 + 维护前缀最值
//
// 【算法思路】
// 大小为 m 的子序列首尾元素下标分别为 j 和 i，只需满足 0 <= j <= i - m + 1 < n。
// 枚举右端下标 i（从 m - 1 到 n - 1），将新合法的左端候选 y = nums[i - m + 1] 纳入前缀最小值 mi 和前缀最大值 mx。
// 由于元素可能为负数，最大乘积必然来自 x * mi 或 x * mx（负负得正或正正得正），用两者更新全局最大值即可。
//
// 【图示推演】
// 以 nums = [1, 3, -5, 5, 6, -4], m = 3 为例：
// i=2 (x=-5): 纳入 y=nums[0]=1  -> mi=1,  mx=1, ans=-5
// i=3 (x=5):  纳入 y=nums[1]=3  -> mi=1,  mx=3, ans=15
// i=4 (x=6):  纳入 y=nums[2]=-5 -> mi=-5, mx=3, ans=18
// i=5 (x=-4): 纳入 y=nums[3]=5  -> mi=-5, mx=5, (-4)*(-5)=20 -> ans=20
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)，其中 n 为数组长度。
// ============================================================================
// clang-format on

class Solution {
    public long maximumProduct(int[] nums, int m) {
        long ans = Long.MIN_VALUE;
        int mx = Integer.MIN_VALUE;
        int mi = Integer.MAX_VALUE;
        for (int i = m - 1; i < nums.length; ++i) {
            int x = nums[i];
            // y 为当前右端 i 对应的新增合法左端候选元素
            int y = nums[i - m + 1];
            // 维护前缀 [0..i-m+1] 的最小值与最大值
            mi = Math.min(mi, y);
            mx = Math.max(mx, y);
            // 同时考虑 x * mi 与 x * mx，更新最大首尾乘积
            ans = Math.max(ans, Math.max(1L * x * mi, 1L * x * mx));
        }
        return ans;
    }
}