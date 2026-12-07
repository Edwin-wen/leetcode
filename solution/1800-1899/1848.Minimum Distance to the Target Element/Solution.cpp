// clang-format off
// ============================================================================
// 1848. 到目标元素的最小距离 - 方法一：一次遍历
//
// 【题目描述】
// 给你一个整数数组 nums （下标 从 0 开始 计数）以及两个整数 target 和 start ，请你找出一个下标 i ，满足 nums[i] == target 且 abs(i - start) 最小化 。注意：abs(x) 表示 x 的绝对值。
//
// 返回 abs(i - start) 。
//
// 题目数据保证 target 存在于 nums 中。
//
// 示例 1：
//
// 输入：nums = [1,2,3,4,5], target = 5, start = 3
// 输出：1
// 解释：nums[4] = 5 是唯一一个等于 target 的值，所以答案是 abs(4 - 3) = 1 。
//
// 示例 2：
//
// 输入：nums = [1], target = 1, start = 0
// 输出：0
// 解释：nums[0] = 1 是唯一一个等于 target 的值，所以答案是 abs(0 - 0) = 0 。
//
// 示例 3：
//
// 输入：nums = [1,1,1,1,1,1,1,1,1,1], target = 1, start = 0
// 输出：0
// 解释：nums 中的每个值都是 1 ，但 nums[0] 使 abs(i - start) 的结果得以最小化，所以答案是 abs(0 - 0) = 0 。
//
// 提示：
//
// - 1
//
// - 1
//
// - 0
//
// - target 存在于 nums 中
//
// 【算法思路】
// 1. 遍历数组 nums 的每个元素，若 nums[i] == target，则计算当前下标 i 到 start 的绝对距离 |i - start|。
// 2. 维护所有满足条件位置的最小距离 ans，遍历结束后直接返回。
//
// 【图示推演】
// 以 nums = [1, 2, 3, 4, 5], target = 5, start = 3 为例：
//   i=0..3: nums[i] != 5，跳过
//   i=4: nums[4] == 5 -> |4 - 3| = 1，ans = min(5, 1) = 1
//   遍历结束，返回 ans = 1
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为数组长度。
// - 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int getMinDistance(vector<int>& nums, int target, int start) {
        int n = nums.size();
        int ans = n;
        // 遍历所有下标寻找等于 target 的位置
        for (int i = 0; i < n; ++i) {
            if (nums[i] == target) {
                // 更新到 start 的最小绝对距离
                ans = min(ans, abs(i - start));
            }
        }
        return ans;
    }
};