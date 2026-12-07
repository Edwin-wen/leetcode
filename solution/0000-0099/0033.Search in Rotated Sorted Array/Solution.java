// clang-format off
// ============================================================================
// 33. 搜索旋转排序数组 - 方法一：二分查找
//
// 【题目描述】
// 整数数组 nums 按升序排列，数组中的值 互不相同 。
//
// 在传递给函数之前，nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 向左旋转，使数组变为 [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]（下标 从 0 开始 计数）。例如， [0,1,2,4,5,6,7] 下标 3 上向左旋转后可能变为 [4,5,6,7,0,1,2] 。
//
// 给你 旋转后 的数组 nums 和一个整数 target ，如果 nums 中存在这个目标值 target ，则返回它的下标，否则返回 -1 。
//
// 你必须设计一个时间复杂度为 O(log n) 的算法解决此问题。
//
// 示例 1：
//
// 输入：nums = [4,5,6,7,0,1,2], target = 0
// 输出：4
//
// 示例 2：
//
// 输入：nums = [4,5,6,7,0,1,2], target = 3
// 输出：-1
//
// 示例 3：
//
// 输入：nums = [1], target = 0
// 输出：-1
//
// 提示：
//
// - 1 <= nums.length <= 5000
//
// - -10^4 <= nums[i] <= 10^4
//
// - nums 中的每个值都 独一无二
//
// - 题目数据保证 nums 在预先未知的某个下标上进行了旋转
//
// - -10^4 <= target <= 10^4
//
// 【算法思路】
// 旋转数组虽整体不再单调，但任取中点 mid 将区间一分为二后，左半段与右半段中至少有一段保持严格升序。
// 通过比较 nums[0] 与 nums[mid]（或 nums[l] 与 nums[mid]）即可判定哪一侧是有序区间。
// 若 target 落在有序那一半的值域闭区间内，则直接丢弃另一半；否则必定只可能出现在无序那一半，从而每轮将搜索空间减半。
//
// 【图示推演】
// nums = [4, 5, 6, 7, 0, 1, 2], target = 0
//   初始: left=0, right=6, mid=3 -> nums[3]=7
//   判定: nums[0]=4 <= nums[3]=7 (左半 [4,5,6,7] 有序)
//         0 不在 [4, 7] 内 -> 舍弃左半, left = mid + 1 = 4
//   下轮: left=4, right=6, mid=5 -> nums[5]=1
//         nums[0]=4 > nums[5]=1 (右半 [1, 2] 有序), 0 不在 (1, 2] -> right = 5
//   最终: left=4, right=4 -> nums[4] == 0, 返回 4
//
// 【复杂度分析】
// 时间复杂度：O(log n)，每轮二分严格将搜索区间缩小至少一半。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================
// clang-format on

class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int left = 0, right = n - 1;
        while (left < right) {
            // 取下中点 mid，注意与 right = mid、left = mid + 1 配合防止死循环
            int mid = (left + right) >> 1;
            // 判断 [0, mid] 是否为连续升序段
            if (nums[0] <= nums[mid]) {
                // target 在左半有序段范围内则保留左半段，否则去右半段寻找
                if (nums[0] <= target && target <= nums[mid]) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            } else {
                // 右半段有序时，用 (nums[mid], nums[n - 1]] 判定是否去右半段
                if (nums[mid] < target && target <= nums[n - 1]) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
        }
        return nums[left] == target ? left : -1;
    }
}