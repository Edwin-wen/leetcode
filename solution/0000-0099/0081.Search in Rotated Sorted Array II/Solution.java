// clang-format off
// ============================================================================
// 81. 搜索旋转排序数组 II：二分查找
//
// 【题目描述】
// 已知存在一个按非降序排列的整数数组 nums ，数组中的值不必互不相同。
//
// 在传递给函数之前，nums 在预先未知的某个下标 k（0 <= k < nums.length）上进行了 旋转 ，使数组变为 [nums[k], nums[k+1], ..., nums[n-1], nums[0], nums[1], ..., nums[k-1]]（下标 从 0 开始 计数）。例如， [0,1,2,4,4,4,5,6,6,7] 在下标 5 处经旋转后可能变为 [4,5,6,6,7,0,1,2,4,4] 。
//
// 给你 旋转后 的数组 nums 和一个整数 target ，请你编写一个函数来判断给定的目标值是否存在于数组中。如果 nums 中存在这个目标值 target ，则返回 true ，否则返回 false 。
//
// 你必须尽可能减少整个操作步骤。
//
// 示例 1：
//
// 输入：nums = [2,5,6,0,0,1,2], target = 0
// 输出：true
//
// 示例 2：
//
// 输入：nums = [2,5,6,0,0,1,2], target = 3
// 输出：false
//
// 提示：
//
// - 1 <= nums.length <= 5000
//
// - -10^4 <= nums[i] <= 10^4
//
// - 题目数据保证 nums 在预先未知的某个下标上进行了旋转
//
// - -10^4 <= target <= 10^4
//
// 进阶：
//
// - 此题与 搜索旋转排序数组 相似，但本题中的 nums 可能包含 重复 元素。这会影响到程序的时间复杂度吗？会有怎样的影响，为什么？
//
// 【算法思路】
// 旋转后的非降序数组至多被分为两段各自有序的区间，每次取中点 mid，通过比较 nums[mid] 与右端点 nums[r] 即可判断哪一侧必然有序。
// 若某侧有序且 target 落在该侧值域内，则将搜索范围收缩至该侧；否则收缩至另一侧。由于数组存在重复元素，当 nums[mid] == nums[r] 时无法判断哪一侧有序，只能令 r 减 1 逐步排除右端重复项。
//
// 【图示推演】
// 示例：nums = [2, 5, 6, 0, 0, 1, 2], target = 0
// 1) l=0, r=6 -> mid=3: nums[3]=0 < nums[6]=2 -> 右半 [4..6] 有序
//    判断 nums[3] < 0 <= nums[6] 不成立 -> 收缩至左半 r = mid = 3
// 2) l=0, r=3 -> mid=1: nums[1]=5 > nums[3]=0 -> 左半 [0..1] 有序
//    判断 nums[0]=2 <= 0 <= nums[1]=5 不成立 -> 收缩至右半 l = mid+1 = 2
// 3) l=2, r=3 -> mid=2: nums[2]=6 > nums[3]=0 -> 左半 [2..2] 有序
//    判断 nums[2]=6 <= 0 <= nums[2]=6 不成立 -> l = mid+1 = 3，循环结束
// 4) 检查 nums[3] == 0，返回 true
//
// 【复杂度分析】
// 时间复杂度：平均 O(log n)，最坏 O(n)（全数组元素相同时每次只能令 r 减 1）；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean search(int[] nums, int target) {
        // 维护闭区间 [l, r]，搜索目标值 target
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            // nums[mid] > nums[r] 说明左半段 [l, mid] 有序，优先判断 target 是否在其中
            if (nums[mid] > nums[r]) {
                if (nums[l] <= target && target <= nums[mid]) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            // nums[mid] < nums[r] 说明右半段 [mid+1, r] 有序，检查 target 是否落入该段
            } else if (nums[mid] < nums[r]) {
                if (nums[mid] < target && target <= nums[r]) {
                    l = mid + 1;
                } else {
                    r = mid;
                }
            } else {
                // nums[mid] == nums[r] 无法判断有序侧，安全缩减右边界 r
                --r;
            }
        }
        // 二分终止于 l == r，返回是否命中 target
        return nums[l] == target;
    }
}