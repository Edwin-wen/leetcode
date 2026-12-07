// clang-format off
// ============================================================================
// 163. 缺失的区间 - 方法一：模拟
//
// 【题目描述】
// 给你一个闭区间 [lower, upper] 和一个 按从小到大排序 的整数数组 nums ，其中元素的范围在闭区间 [lower, upper] 当中。
//
// 如果一个数字 x 在 [lower, upper] 区间内，并且 x 不在 nums 中，则认为 x 缺失。
//
// 返回 准确涵盖所有缺失数字 的 最小排序 区间列表。也就是说，nums 的任何元素都不在任何区间内，并且每个缺失的数字都在其中一个区间内。
//
// 示例 1：
//
// 输入: nums = [0, 1, 3, 50, 75], lower = 0 , upper = 99
// 输出: [[2,2],[4,49],[51,74],[76,99]]
// 解释：返回的区间是：
// [2,2]
// [4,49]
// [51,74]
// [76,99]
//
// 示例 2：
//
// 输入： nums = [-1], lower = -1, upper = -1
// 输出： []
// 解释： 没有缺失的区间，因为没有缺失的数字。
//
// 提示：
//
// - -10^9 <= lower <= upper <= 10^9
//
// - 0 <= nums.length <= 100
//
// - lower <= nums[i] <= upper
//
// - nums 中的所有值 互不相同
//
// 【算法思路】
// 数组 nums 严格有序且元素均位于 [lower, upper] 内，所有缺失数字自然被 nums 中的元素分割成三类空隙：
// 1. 特判：若 nums 为空，则整个闭区间 [lower, upper] 均缺失；
// 2. 左端空隙：若 nums[0] > lower，则 [lower, nums[0] - 1] 缺失；
// 3. 中间与右端空隙：对相邻元素 nums[i-1], nums[i]，若差值 > 1，则 [nums[i-1] + 1, nums[i] - 1] 缺失；若 nums[n-1] < upper，则 [nums[n-1] + 1, upper] 缺失。
//
// 【图示推演】
// nums = [0, 1, 3, 50, 75], lower = 0, upper = 99
//   左端: nums[0]=0 == lower -> 无缺失
//   中间: (0,1)差1; (1,3)->[2,2]; (3,50)->[4,49]; (50,75)->[51,74]
//   右端: nums[4]=75 < upper=99 -> 补齐 [76,99]
//   结果: [[2,2], [4,49], [51,74], [76,99]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，顺序扫描一遍数组即可完成，其中 n 为 nums 长度。
// 空间复杂度：O(1)（不计返回结果所占空间）。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> findMissingRanges(int[] nums, int lower, int upper) {
        int n = nums.length;
        // 空数组无任何覆盖，直接返回单一区间 [lower, upper]
        if (n == 0) {
            return List.of(List.of(lower, upper));
        }
        List<List<Integer>> ans = new ArrayList<>();
        // 若首元素严格大于 lower，补齐左侧缺失区间
        if (nums[0] > lower) {
            ans.add(List.of(lower, nums[0] - 1));
        }
        for (int i = 1; i < n; ++i) {
            // 相邻元素间差值大于 1 说明中间有断点，加入 [nums[i-1]+1, nums[i]-1]
            if (nums[i] - nums[i - 1] > 1) {
                ans.add(List.of(nums[i - 1] + 1, nums[i] - 1));
            }
        }
        // 若末元素严格小于 upper，补齐右侧缺失区间
        if (nums[n - 1] < upper) {
            ans.add(List.of(nums[n - 1] + 1, upper));
        }
        return ans;
    }
}