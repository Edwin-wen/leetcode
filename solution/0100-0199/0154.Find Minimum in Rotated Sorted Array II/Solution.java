// clang-format off
// ============================================================================
// 154. 寻找旋转排序数组中的最小值 II - 方法一：二分查找
//
// 【算法思路】
// 数组可能包含重复元素，因此直接与固定的 nums[n-1] 比较会因首尾同值而失效，必须改为与当前右边界 nums[r] 比较：
// 1. 若 nums[mid] > nums[r]：mid 必处于左半高区，最小值严格在右侧，令 l = mid + 1；
// 2. 若 nums[mid] < nums[r]：mid 处于右半低区，最小值在 [l, mid] 中，令 r = mid；
// 3. 若 nums[mid] == nums[r]：无法判断最小值在 mid 左侧还是右侧（如 [3,3,1,3] 与 [3,1,3,3]），
//    但由于 nums[r] == nums[mid]（且 mid < r），安全地抛弃右端点令 r-- 不会丢失最小值。
//
// 【图示推演】
// 以 nums = [2, 2, 2, 0, 1] 为例：
// 1) l=0, r=4, mid=2: nums[2]=2 > nums[4]=1  -> l = 3
// 2) l=3, r=4, mid=3: nums[3]=0 < nums[4]=1  -> r = 3
// 3) l == r == 3 退出，返回 nums[3] = 0
// 再如全等特例 [2, 2, 2]：每次触发 nums[mid]==nums[r] 令 r--，退化为线性收缩。
//
// 【复杂度分析】
// 时间复杂度：平均 O(log n)，最坏情况（如所有元素相同）退化为 O(n)。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================
// clang-format on

class Solution {
    public int findMin(int[] nums) {
        int l = 0, r = nums.length - 1;
        while (l < r) {
            int mid = (l + r) >> 1;
            // nums[mid] > nums[r] 说明左半段尚未跨越旋转点
            if (nums[mid] > nums[r]) {
                l = mid + 1;
            // 出现重复值且与右端相等时，安全缩减右边界
            } else if (nums[mid] == nums[r]) {
                r--;
            } else {
                // nums[mid] < nums[r] 时 mid 可能是最小值，令 r = mid
                r = mid;
            }
        }
        return nums[l];
    }
}
