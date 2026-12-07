// clang-format off
// ============================================================================
// 2524. 子数组的最大频率分数 - 方法一：哈希表 + 滑动窗口 + 快速幂
// 【题目描述】
// 给定一个整数数组 nums 和一个 正 整数 k 。
//
// 数组的 频率得分 是数组中 不同 值的 幂次 之和，并将和对 10^9 + 7 取模。
//
// 例如，数组 [5,4,5,7,4,4] 的频率得分为 (4^3 + 5^2 + 7^1) modulo (10^9 + 7) = 96 。
//
// 返回 nums 中长度为 k 的 子数组 的 最大 频率得分。你需要返回取模后的最大值，而不是实际值。
//
// 子数组 是一个数组的连续部分。
//
// 示例 1 ：
//
// 输入：nums = [1,1,1,2,1,2], k = 3
// 输出：5
// 解释：子数组 [2,1,2] 的频率分数等于 5。可以证明这是我们可以获得的最大频率分数。
//
// 示例 2 ：
//
// 输入：nums = [1,1,1,1,1,1], k = 4
// 输出：1
// 解释：所有长度为 4 的子数组的频率得分都等于 1。
//
// 提示：
//
// - 1 <= k <= nums.length <= 10^5
//
// - 1 <= nums[i] <= 10^6
//
// 【算法思路】
// 维护长度为 k 的定长滑动窗口及窗口内各元素的频次哈希表 cnt，先利用快速幂计算初始窗口 [0, k-1] 的频率得分 cur。
// 窗口右移时，移出左端元素 a = nums[i-k]，移入右端元素 b = nums[i]：若 a == b 则得分不变；否则，b 的频次从 c 增至 c+1 时，若 c > 0 则增量贡献为 b^(c+1) - b^c = (b - 1) * b^c，若 c == 0 则增量贡献为 b；同理，a 的频次从 c 减至 c-1 时，若 c > 1 则减少 (a - 1) * a^(c-1)，若 c == 1 则减少 a。每次取模后更新最大得分 ans。
// 【图示推演】
// 以 nums = [1, 1, 1, 2, 1, 2], k = 3 为例：
//   窗口 [1, 1, 1]：cur = 1^3 = 1, ans = 1
//   窗口 [1, 1, 2]：移出 1 (减 0), 移入 2 (加 2) -> cur = 3, ans = 3
//   窗口 [1, 2, 1]：移出 1, 移入 1 -> a == b，cur = 3
//   窗口 [2, 1, 2]：移出 1 (减 0), 移入 2 (加 (2-1)*2^1=2) -> cur = 5, ans = 5。
// 【复杂度分析】
// 时间复杂度：O(n log k)，每个元素进出窗口各做一次快速幂；空间复杂度：O(k)。
// ============================================================================
// clang-format on

class Solution {
    private final int mod = (int) 1e9 + 7;

    public int maxFrequencyScore(int[] nums, int k) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int i = 0; i < k; ++i) {
            cnt.merge(nums[i], 1, Integer::sum);
        }
        long cur = 0;
        for (var e : cnt.entrySet()) {
            // 利用快速幂计算初始长度为 k 的窗口频率得分
            cur = (cur + qpow(e.getKey(), e.getValue())) % mod;
        }
        long ans = cur;
        for (int i = k; i < nums.length; ++i) {
            int a = nums[i - k];
            int b = nums[i];
            if (a != b) {
                if (cnt.getOrDefault(b, 0) > 0) {
                    // 移入元素 b：频次由 c 变为 c+1，增量更新得分
                    cur += (b - 1) * qpow(b, cnt.get(b)) % mod;
                } else {
                    cur += b;
                }
                if (cnt.getOrDefault(a, 0) > 1) {
                    // 移出元素 a：频次由 c 变为 c-1，减量更新得分
                    cur -= (a - 1) * qpow(a, cnt.get(a) - 1) % mod;
                } else {
                    cur -= a;
                }
                cur = (cur + mod) % mod;
                cnt.put(b, cnt.getOrDefault(b, 0) + 1);
                cnt.put(a, cnt.getOrDefault(a, 0) - 1);
                // 取模后更新所有窗口的最大频率得分
                ans = Math.max(ans, cur);
            }
        }
        return (int) ans;
    }

    private long qpow(long a, long n) {
        long ans = 1;
        for (; n > 0; n >>= 1) {
            if ((n & 1) == 1) {
                ans = ans * a % mod;
            }
            a = a * a % mod;
        }
        return ans;
    }
}