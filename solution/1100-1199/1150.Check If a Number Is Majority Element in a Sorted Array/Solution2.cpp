// clang-format off
// ============================================================================
// 1150. 检查一个数是否在数组中占绝大多数 - 方法二：二分查找（优化）
// 【算法思路】
// 数组非递减有序，只需一次二分查找找到第一个 ≥ target 的下标 left。
// 若 target 出现次数超过 n / 2，则从 left 向右偏移 ⌊n/2⌋ 的位置 right = left + ⌊n/2⌋ 必然未越界且 nums[right] == target。
// 【图示推演】
// 以 nums = [2, 4, 5, 5, 5, 5, 5, 6, 6], target = 5, n = 9 为例：
//   1. 二分求得左边界 left = 2
//   2. 计算校验下标 right = 2 + 9 // 2 = 6
//   3. right = 6 < 9 且 nums[6] = 5 == target -> 区间 [2..6] 共 5 个 5 -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(log n)，仅需一次二分查找；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    bool isMajorityElement(vector<int>& nums, int target) {
        int n = nums.size();
        // 一次二分找到第一个 >= target 的下标 left
        int left = lower_bound(nums.begin(), nums.end(), target) - nums.begin();
        // 计算跨度为 n/2 的目标校验下标
        int right = left + n / 2;
        // 未越界且该位置仍为 target 即说明出现次数 > n/2
        return right < n && nums[right] == target;
    }
};