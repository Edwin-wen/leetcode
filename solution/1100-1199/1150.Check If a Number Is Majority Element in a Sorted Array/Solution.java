// clang-format off
// ============================================================================
// 1150. 检查一个数是否在数组中占绝大多数 - 方法一：二分查找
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