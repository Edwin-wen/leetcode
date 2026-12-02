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
    public boolean isMajorityElement(int[] nums, int target) {
        int n = nums.length;
        // 一次二分定位第一个 >= target 的下标
        int left = search(nums, target);
        // 计算向后偏移 n/2 后的校验下标
        int right = left + n / 2;
        // 检查是否未越界且等于 target
        return right < n && nums[right] == target;
    }

    private int search(int[] nums, int x) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = (left + right) >> 1;
            // nums[mid] >= x 时收缩右边界
            if (nums[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}