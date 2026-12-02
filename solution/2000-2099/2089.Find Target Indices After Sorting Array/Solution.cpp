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
public:
    vector<int> targetIndices(vector<int>& nums, int target) {
        // 将数组按非递减顺序排序
        sort(nums.begin(), nums.end());
        vector<int> ans;
        for (int i = 0; i < nums.size(); ++i) {
            // 收集所有等于 target 的元素下标
            if (nums[i] == target) {
                ans.push_back(i);
            }
        }
        return ans;
    }
};