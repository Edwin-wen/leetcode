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

impl Solution {
    pub fn sum_of_floored_pairs(nums: Vec<i32>) -> i32 {
        const MOD: i32 = 1_000_000_007;
        let mut mx = 0;
        for &x in nums.iter() {
            mx = mx.max(x);
        }

        let mut cnt = vec![0; (mx + 1) as usize];
        let mut s = vec![0; (mx + 1) as usize];

        for &x in nums.iter() {
            cnt[x as usize] += 1;
        }

        for i in 1..=mx as usize {
            // 构建值域频次前缀和
            s[i] = s[i - 1] + cnt[i];
        }

        let mut ans = 0;
        for y in 1..=mx as usize {
            if cnt[y] > 0 {
                let mut d = 1;
                // 枚举商 d 对应的分子值域区间
                while d * y <= (mx as usize) {
                    // 累加分母频次 * 商 * 区间分子个数并取模
                    ans += ((cnt[y] as i64)
                        * (d as i64)
                        * (s[std::cmp::min(mx as usize, d * y + y - 1)] - s[d * y - 1]))
                        % (MOD as i64);
                    ans %= MOD as i64;
                    d += 1;
                }
            }
        }

        ans as i32
    }
}
