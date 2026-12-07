// ============================================================================
// 1814. 统计一个数组中好对子的数目 - 方法一：式子变换 + 哈希表
//
// 【题目描述】
// 给你一个数组 nums ，数组中只包含非负整数。定义 rev(x) 的值为将整数 x 各个数字位反转得到的结果。比方说 rev(123) = 321 ， rev(120) = 21 。我们称满足下面条件的下标对 (i, j) 是 好的 ：
//
// - 0 <= i < j < nums.length
//
// - nums[i] + rev(nums[j]) == nums[j] + rev(nums[i])
//
// 请你返回好下标对的数目。由于结果可能会很大，请将结果对 10^9 + 7 取余 后返回。
//
// 示例 1：
//
// 输入：nums = [42,11,1,97]
// 输出：2
// 解释：两个坐标对为：
// - (0,3)：42 + rev(97) = 42 + 79 = 121, 97 + rev(42) = 97 + 24 = 121 。
// - (1,2)：11 + rev(1) = 11 + 1 = 12, 1 + rev(11) = 1 + 11 = 12 。
//
// 示例 2：
//
// 输入：nums = [13,10,35,24,76]
// 输出：4
//
// 提示：
//
// - 1 <= nums.length <= 10^5
//
// - 0 <= nums[i] <= 10^9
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

public class Solution {
    public int CountNicePairs(int[] nums) {
        Dictionary<int, int> cnt = new Dictionary<int, int>();
        foreach (int x in nums) {
            // 移项后以 x - Rev(x) 为键统计出现频次
            int y = x - Rev(x);
            cnt[y] = cnt.GetValueOrDefault(y, 0) + 1;
        }
        int mod = (int)1e9 + 7;
        long ans = 0;
        foreach (int v in cnt.Values) {
            // 累加同差值分组的组合数 C(v, 2) 并取模
            ans = (ans + (long)v * (v - 1) / 2) % mod;
        }
        return (int)ans;
    }

    private int Rev(int x) {
        int y = 0;
        // 逐位反转非负整数 x
        while (x > 0) {
            y = y * 10 + x % 10;
            x /= 10;
        }
        return y;
    }
}
