// clang-format off
// ============================================================================
// 1862. 向下取整数对和 - 方法一：值域前缀和 + 调和级数枚举
//
// 【算法思路】
// 1. 数组值域 mx = max(nums) <= 10^5，统计每个值出现次数 cnt[x]，并计算值域前缀和 s[i]（表示 <= i 的元素个数）。
// 2. 枚举存在的分母 y（cnt[y] > 0），再枚举商 d = 1, 2, ... 直至 d * y <= mx。
// 3. 商恰好为 d 的分子落在区间 [d*y, min(mx, d*y + y - 1)] 内，其个数由前缀和 O(1) 求出，乘以 cnt[y] * d 累加并取模。由调和级数性质，总枚举次数为 O(M log M)。
//
// 【图示推演】
// 以 nums = [2, 5, 9] 为例（mx=9, cnt={2:1,5:1,9:1}）：
//   y=2: d=1 区间[2,3]有1个(2) -> 1*1*1=1; d=2 [4,5]有1个(5) -> 2; d=4 [8,9]有1个(9) -> 4
//   y=5: d=1 区间[5,9]有2个(5,9) -> 1*1*2=2
//   y=9: d=1 区间[9,9]有1个(9) -> 1
//   总和 = 1 + 2 + 4 + 2 + 1 = 10
//
// 【复杂度分析】
// - 时间复杂度：O(n + M log M)，其中 M = max(nums)，调和级数枚举耗时 O(M log M)。
// - 空间复杂度：O(M)，计数数组与前缀和数组各占 O(M)。
// ============================================================================
// clang-format on

class Solution {
    public int sumOfFlooredPairs(int[] nums) {
        final int mod = (int) 1e9 + 7;
        int mx = 0;
        for (int x : nums) {
            mx = Math.max(mx, x);
        }
        int[] cnt = new int[mx + 1];
        int[] s = new int[mx + 1];
        for (int x : nums) {
            ++cnt[x];
        }
        for (int i = 1; i <= mx; ++i) {
            // 计算值域频次前缀和 s
            s[i] = s[i - 1] + cnt[i];
        }
        long ans = 0;
        for (int y = 1; y <= mx; ++y) {
            if (cnt[y] > 0) {
                // 枚举分母 y 的每个商区间 [d*y, (d+1)*y-1]
                for (int d = 1; d * y <= mx; ++d) {
                    // 累加 cnt[y] * d * 区间内分子个数并取模
                    ans += 1L * cnt[y] * d * (s[Math.min(mx, d * y + y - 1)] - s[d * y - 1]);
                    ans %= mod;
                }
            }
        }
        return (int) ans;
    }
}