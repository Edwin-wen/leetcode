// clang-format off
// ============================================================================
// 1814. 统计一个数组中好对子的数目 - 方法一：式子变换 + 哈希表
//
// 【算法思路】
// 将好对子条件 nums[i] + rev(nums[j]) == nums[j] + rev(nums[i]) 移项，
// 等价于 nums[i] - rev(nums[i]) == nums[j] - rev(nums[j])。
// 先用哈希表 cnt 统计每个差值 y = x - rev(x) 的出现次数 v，
// 再对每个分组累加组合数 v * (v - 1) / 2，并对 10^9 + 7 取模。
//
// 【图示推演】
// 示例: nums = [42, 11, 1, 97]
//   42 - 24 = 18, 11 - 11 = 0, 1 - 1 = 0, 97 - 79 = 18
//   计数: cnt[18] = 2, cnt[0] = 2
//   组合数之和: C(2,2) + C(2,2) = 1 + 1 = 2。
//
// 【复杂度分析】
// 时间复杂度：O(n log M)，其中 n 为数组长度，M 为数组最大值（反转数字耗时 O(log M)）。
// 空间复杂度：O(n)，哈希表存储各差值的频次。
// ============================================================================
// clang-format on

class Solution {
    public int countNicePairs(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : nums) {
            // 移项后以 x - rev(x) 为键统计出现频次
            int y = x - rev(x);
            cnt.merge(y, 1, Integer::sum);
        }
        final int mod = (int) 1e9 + 7;
        long ans = 0;
        for (int v : cnt.values()) {
            // 累加同差值分组的组合数 C(v, 2) 并取模
            ans = (ans + (long) v * (v - 1) / 2) % mod;
        }
        return (int) ans;
    }

    private int rev(int x) {
        int y = 0;
        // 逐位反转非负整数 x
        for (; x > 0; x /= 10) {
            y = y * 10 + x % 10;
        }
        return y;
    }
}