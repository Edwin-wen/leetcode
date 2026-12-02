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

impl Solution {
    pub fn max_distance(nums1: Vec<i32>, nums2: Vec<i32>) -> i32 {
        let m = nums1.len();
        let n = nums2.len();
        let mut res = 0;
        for i in 0..m {
            let mut left = i;
            let mut right = n;
            while left < right {
                // 在非递增区间 [i, n) 上二分首个 < nums1[i] 的位置
                let mid = left + (right - left) / 2;
                // 满足 nums2[mid] >= nums1[i] 时继续右移
                if nums2[mid] >= nums1[i] {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            // 最远合法下标为 left - 1，更新最大距离
            res = res.max(left as i32 - i as i32 - 1);
        }
        res
    }
}
