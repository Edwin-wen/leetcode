// clang-format off
// ============================================================================
// 1855. 下标对中的最大距离 - 方法一：二分查找
//
// 【算法思路】
// 1. 数组 nums2 是非递增的，对于固定的 nums1[i]，满足 nums2[j] >= nums1[i] 的下标 j 构成一段前缀，可通过二分查找找到最远的合法位置 j。
// 2. 在非递增数组 nums2[i..n-1] 上直接二分最后一个 >= nums1[i] 的位置（或将 nums2 反转后用 lower_bound/bisect_left 转换下标），用 j - i 更新最大距离 ans。
//
// 【图示推演】
// 以 nums1 = [55,30,5,4,2], nums2 = [100,20,10,10,5] 为例：
//   i=0 (55): nums2 中最后 >=55 的位置 j=0 -> 距离 0
//   i=1 (30): nums2[1..4] 无 >=30 -> 距离 0
//   i=2 (5):  nums2 中最后 >=5 的位置 j=4 -> 距离 4-2 = 2
//   最终最大距离为 2
//
// 【复杂度分析】
// - 时间复杂度：O(m log n)，遍历 nums1 并在 nums2 中二分查找，其中 m、n 为两数组长度。
// - 空间复杂度：O(1)（原地二分或反转）。
// ============================================================================
// clang-format on

class Solution {
    public int maxDistance(int[] nums1, int[] nums2) {
        int ans = 0;
        int m = nums1.length, n = nums2.length;
        for (int i = 0; i < m; ++i) {
            int left = i, right = n - 1;
            while (left < right) {
                // 向上取整二分查找最后一个 >= nums1[i] 的下标
                int mid = (left + right + 1) >> 1;
                // 满足条件时尝试向右寻找更远位置
                if (nums2[mid] >= nums1[i]) {
                    left = mid;
                } else {
                    right = mid - 1;
                }
            }
            // 更新最大距离
            ans = Math.max(ans, left - i);
        }
        return ans;
    }
}