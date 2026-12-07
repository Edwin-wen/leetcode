// clang-format off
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
// ============================================================================
// clang-format on

class Solution {
    public boolean containsNearbyAlmostDuplicate(int[] nums, int indexDiff, int valueDiff) {
        TreeSet<Long> ts = new TreeSet<>();
        for (int i = 0; i < nums.length; ++i) {
            // 使用 long 防溢出，通过 TreeSet.ceiling 查找 >= v - valueDiff 的最小元素
            Long x = ts.ceiling((long) nums[i] - (long) valueDiff);
            // 校验找到的元素是否不超过 v + valueDiff
            if (x != null && x <= (long) nums[i] + (long) valueDiff) {
                return true;
            }
            ts.add((long) nums[i]);
            // 窗口超出 indexDiff 时删除左边界元素 nums[i - indexDiff]
            if (i >= indexDiff) {
                ts.remove((long) nums[i - indexDiff]);
            }
        }
        return false;
    }
}