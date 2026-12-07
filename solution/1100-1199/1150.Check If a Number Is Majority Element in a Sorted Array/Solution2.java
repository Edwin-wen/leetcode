// clang-format off
// ============================================================================
// 1150. 检查一个数是否在数组中占绝大多数 - 方法二：二分查找（优化）
// 【题目描述】
// 给出一个按 非递减 顺序排列的数组 nums，和一个目标数值 target。假如数组 nums 中绝大多数元素的数值都等于 target，则返回 True，否则请返回 False。
//
// 所谓占绝大多数，是指在长度为 N 的数组中出现必须 超过 N/2 次。
//
// 示例 1：
//
// 输入：nums = [2,4,5,5,5,5,5,6,6], target = 5
// 输出：true
// 解释：
// 数字 5 出现了 5 次，而数组的长度为 9。
// 所以，5 在数组中占绝大多数，因为 5 次 > 9/2。
//
// 示例 2：
//
// 输入：nums = [10,100,101,101], target = 101
// 输出：false
// 解释：
// 数字 101 出现了 2 次，而数组的长度是 4。
// 所以，101 不是 数组占绝大多数的元素，因为 2 次 = 4/2。
//
// 提示：
//
// - 1
//
// - 1
//
// - 1
//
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