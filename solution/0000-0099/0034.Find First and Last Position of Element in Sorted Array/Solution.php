// ============================================================================
// 34. 在排序数组中查找元素的第一个和最后一个位置 - 方法一：二分查找
//
// 【题目描述】
// 给你一个按照非递减顺序排列的整数数组 nums，和一个目标值 target。请你找出给定目标值在数组中的开始位置和结束位置。
//
// 如果数组中不存在目标值 target，返回 [-1, -1]。
//
// 你必须设计并实现时间复杂度为 O(log n) 的算法解决此问题。
//
// 示例 1：
//
// 输入：nums = [5,7,7,8,8,10], target = 8
// 输出：[3,4]
//
// 示例 2：
//
// 输入：nums = [5,7,7,8,8,10], target = 6
// 输出：[-1,-1]
//
// 示例 3：
//
// 输入：nums = [], target = 0
// 输出：[-1,-1]
//
// 提示：
//
// - 0 <= nums.length <= 10^5
//
// - -10^9 <= nums[i] <= 10^9
//
// - nums 是一个非递减数组
//
// - -10^9 <= target <= 10^9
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

class Solution {
    /**
     * @param Integer[] $nums
     * @param Integer $target
     * @return Integer[]
     */
    function searchRange($nums, $target) {
        $search = function ($x) use ($nums) {
            $left = 0;
            $right = count($nums);
            while ($left < $right) {
                // 整除计算左闭右开区间的中间索引
                $mid = intdiv($left + $right, 2);
                // 寻找第一个满足 nums[mid] >= x 的下标（lower_bound）
                if ($nums[$mid] >= $x) {
                    $right = $mid;
                } else {
                    $left = $mid + 1;
                }
            }
            return $left;
        };

        // 定位首个 >= target 的位置
        $l = $search($target);
        // 定位首个 > target（即 >= target + 1）的位置，若 l === r 则未找到
        $r = $search($target + 1);
        return $l === $r ? [-1, -1] : [$l, $r - 1];
    }
}
