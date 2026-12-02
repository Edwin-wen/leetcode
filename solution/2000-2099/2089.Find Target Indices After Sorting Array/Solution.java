// clang-format off
// ============================================================================
// 2089. 找出数组排序后的目标下标 - 方法一：排序
//
// 【算法思路】
// 1. 直接将数组 nums 按非递减顺序排序。
// 2. 从左到右遍历排序后的数组，将所有满足 nums[i] == target 的下标 i 依次加入结果列表，天然保证递增有序。
//
// 【图示推演】
// nums = [1, 2, 5, 2, 3], target = 2
// 排序后: [1, 2, 2, 3, 5]
// 下标:    0  1  2  3  4
// 匹配 target=2 的下标: [1, 2]
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时，其中 n 为数组长度。
// 空间复杂度：O(log n)，排序所需的栈空间。
// ============================================================================
// clang-format on

class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        // 对数组按非递减顺序排序
        Arrays.sort(nums);
        List<Integer> ans = new ArrayList<>();
        for (int i = 0; i < nums.length; ++i) {
            // 收集排序后所有等于 target 的下标
            if (nums[i] == target) {
                ans.add(i);
            }
        }
        return ans;
    }
}