// clang-format off
// ============================================================================
// 34. 在排序数组中查找元素的第一个和最后一个位置 - 方法一：二分查找
//
// 【算法思路】
// 数组按非递减排列，寻找 target 的起始与结束位置可拆解为两次标准的下界（lower_bound）二分查找：
// 1) 第一次查找第一个 >= target 的位置 l，作为候选左边界；
// 2) 第二次查找第一个 >= target + 1 的位置 r，则 r - 1 即为最后一个 <= target 的位置（右边界）。
// 若 l == r，说明数组中不存在值等于 target 的元素，返回 [-1, -1]；否则返回 [l, r - 1]。
//
// 【图示推演】
// nums = [5, 7, 7, 8, 8, 10], target = 8
//   索引:   0  1  2  3  4   5   (n=6)
//   lower_bound(8): 首个 >= 8 的位置 l = 3
//   lower_bound(9): 首个 >= 9 的位置 r = 5
//   l != r -> 答案区间为 [3, 5 - 1] = [3, 4]
//
// 【复杂度分析】
// 时间复杂度：O(log n)，执行两次对数级二分查找。
// 空间复杂度：O(1)，仅使用常数级额外变量。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> searchRange(vector<int>& nums, int target) {
        // 查找第一个 >= target 的下标作为候选左边界
        int l = lower_bound(nums.begin(), nums.end(), target) - nums.begin();
        // 查找第一个 >= target + 1 的下标，其前一位即为最后一次出现的位置
        int r = lower_bound(nums.begin(), nums.end(), target + 1) - nums.begin();
        // 若两处下界重合，说明区间 [l, r) 为空，数组中不存在 target
        if (l == r) {
            return {-1, -1};
        }
        return {l, r - 1};
    }
};
