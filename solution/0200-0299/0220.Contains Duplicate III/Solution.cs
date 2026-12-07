// ============================================================================
// 220. 存在重复元素 III - 方法一：滑动窗口 + 有序集合
//
// 【题目描述】
// 给你一个整数数组 nums 和两个整数 indexDiff 和 valueDiff 。
//
// 找出满足下述条件的下标对 (i, j)：
//
// - i != j,
//
// - abs(i - j) <= indexDiff
//
// - abs(nums[i] - nums[j]) <= valueDiff
//
// 如果存在，返回 true ；否则，返回 false 。
//
// 示例 1：
//
// 输入：nums = [1,2,3,1], indexDiff = 3, valueDiff = 0
// 输出：true
// 解释：可以找出 (i, j) = (0, 3) 。
// 满足下述 3 个条件：
// i != j --> 0 != 3
// abs(i - j) <= indexDiff --> abs(0 - 3) <= 3
// abs(nums[i] - nums[j]) <= valueDiff --> abs(1 - 1) <= 0
//
// 示例 2：
//
// 输入：nums = [1,5,9,1,5,9], indexDiff = 2, valueDiff = 3
// 输出：false
// 解释：尝试所有可能的下标对 (i, j) ，均无法满足这 3 个条件，因此返回 false 。
//
// 提示：
//
// - 2 <= nums.length <= 10^5
//
// - -10^9 <= nums[i] <= 10^9
//
// - 1 <= indexDiff <= nums.length
//
// - 0 <= valueDiff <= 10^9
//
// 【算法思路】
// 需要同时满足下标差 |i - j| <= indexDiff 和值差 |nums[i] - nums[j]| <= valueDiff（其中 i != j）。
// 从左向右扫描数组，用有序集合（红黑树 / 平衡树）维护当前下标窗口 [max(0, i - indexDiff), i - 1] 内的所有元素值。
// 对于新元素 v = nums[i]，在有序集合中查找大于等于 v - valueDiff 的最小元素 x（或分别查前驱与后继）：若 x 存在且 x <= v + valueDiff，立即返回 true；随后插入 v，并在窗口满时删除滑出窗口的 nums[i - indexDiff]。
//
// 【图示推演】
// 例：nums = [1, 2, 3, 1], indexDiff = 3, valueDiff = 0
//   i=0 (v=1): 查 >=1 无 -> 集合 {1}
//   i=1 (v=2): 查 >=2 无 -> 集合 {1, 2}
//   i=2 (v=3): 查 >=3 无 -> 集合 {1, 2, 3}
//   i=3 (v=1): 查 >=1 得 x=1 <= 1+0 -> 命中 (0, 3)，返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n log(min(n, indexDiff)))，每次窗口查询、插入、删除均为对数时间。
// 空间复杂度：O(min(n, indexDiff))，有序集合最多保留 indexDiff 个元素。
//
// 【语言实现说明】
// C# 版本使用 SortedList 维护窗口，插入 nums[i] 后通过其下标 j 分别检查紧邻前驱 j-1 与后继 j+1；若键已存在直接返回 true（题目中 t >= 0）。
// ============================================================================

public class Solution {
    public bool ContainsNearbyAlmostDuplicate(int[] nums, int k, int t) {
        if (k <= 0 || t < 0) return false;
        var index = new SortedList<int, object>();
        for (int i = 0; i < nums.Length; ++i) {
            // SortedList 不允许重复键，若当前值已在窗口中且 t >= 0 则差为 0 必定达标
            if (index.ContainsKey(nums[i])) {
                return true;
            }
            index.Add(nums[i], null);
            var j = index.IndexOfKey(nums[i]);
            // 检查有序列表中紧邻的较小元素（前驱）与当前元素差值是否 <= t
            if (j > 0 && (long)nums[i] - index.Keys[j - 1] <= t) {
                return true;
            }
            // 检查紧邻的较大元素（后继）与当前元素差值是否 <= t
            if (j < index.Count - 1 && (long)index.Keys[j + 1] - nums[i] <= t) {
                return true;
            }
            // 窗口元素个数超过 k 时删去最左侧滑出窗口的元素
            if (index.Count > k) {
                index.Remove(nums[i - k]);
            }
        }
        return false;
    }
}
