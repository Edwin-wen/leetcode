// clang-format off
// ============================================================================
// 1150. 检查一个数是否在数组中占绝大多数 - 方法一：二分查找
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
// 数组 nums 非递减有序，target 若存在则必然占据一段连续区间 [left, right)。
// 通过两次二分查找分别定位第一个 ≥ target 的下标 left 与第一个 > target 的下标 right，若区间长度 right - left > n / 2 则占绝大多数。
// 【图示推演】
// 以 nums = [2, 4, 5, 5, 5, 5, 5, 6, 6], target = 5, n = 9 为例：
//   下标:  0  1  2  3  4  5  6  7  8
//   数值: [2, 4, 5, 5, 5, 5, 5, 6, 6]
//               ▲              ▲
//             left=2        right=7
//   出现次数 = 7 - 2 = 5 > 9 / 2 (4) -> 返回 true。
// 【复杂度分析】
// 时间复杂度：O(log n)，执行两次二分查找；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean isMajorityElement(int[] nums, int target) {
        // 二分查找左边界：第一个 >= target 的下标
        int left = search(nums, target);
        // 二分查找右边界：第一个 >= target+1 的下标
        int right = search(nums, target + 1);
        // 判断出现次数是否严格大于 n/2
        return right - left > nums.length / 2;
    }

    private int search(int[] nums, int x) {
        int left = 0, right = nums.length;
        while (left < right) {
            int mid = (left + right) >> 1;
            // 满足 >= x 时收缩右边界以寻找最左位置
            if (nums[mid] >= x) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
}