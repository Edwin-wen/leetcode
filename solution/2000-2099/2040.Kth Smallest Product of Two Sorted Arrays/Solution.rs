// ============================================================================
// 2040. 两个有序数组的第 K 小乘积 - 方法一：二分查找
// 【算法思路】
// 乘积总数可达 m*n，不能直接枚举。由于「乘积 <= p 的个数」随 p 单调不减，可在值域 [-M, M] 上二分答案 p，找到最小的使 count(p) >= k 的 p。
// 计算 count(p) 时枚举 nums1 中的每个元素 x：若 x > 0，x*nums2[j] 单调递增，二分找首个 > p 的位置；若 x < 0，单调递减，二分找首个 <= p 的位置；若 x == 0，当 p >= 0 时贡献 n。
// 【图示推演】
// 示例：nums1 = [-4, -2, 0, 3], nums2 = [2, 4], k = 6
// 最大绝对值乘积 M = 4 * 4 = 16，值域二分 [-16, 16]：
//   mid = 0：x=-4 贡献 2，x=-2 贡献 2，x=0 贡献 2，x=3 贡献 0 -> count(0) = 6 >= 6，收缩右边界 r = 0
//   mid = -1：x=-4 贡献 2，x=-2 贡献 2，x=0 贡献 0，x=3 贡献 0 -> count(-1) = 4 < 6，收缩左边界 l = 0
// 最终 l == r == 0，第 6 小乘积为 0。
// 【复杂度分析】
// 时间复杂度：O(m log n log M)，其中 m、n 为两数组长度，M 为最大可能乘积绝对值。
// 空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn kth_smallest_product(nums1: Vec<i32>, nums2: Vec<i32>, k: i64) -> i64 {
        let m = nums1.len();
        let n = nums2.len();
        let a = nums1[0].abs().max(nums1[m - 1].abs()) as i64;
        let b = nums2[0].abs().max(nums2[n - 1].abs()) as i64;
        // 确定外层二分值域 [l, r]，使用 i64 防止乘积溢出
        let mut l = -a * b;
        let mut r = a * b;

        let count = |p: i64| -> i64 {
            let mut cnt = 0i64;
            for &x in &nums1 {
                if x > 0 {
                    let mut left = 0;
                    let mut right = n;
                    while left < right {
                        let mid = (left + right) / 2;
                        // x > 0 时乘积递增，二分查找首个大于 p 的下标
                        if (x as i64) * (nums2[mid] as i64) > p {
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    }
                    cnt += left as i64;
                } else if x < 0 {
                    let mut left = 0;
                    let mut right = n;
                    while left < right {
                        // x < 0 时乘积递减，二分查找首个小于等于 p 的下标
                        let mid = (left + right) / 2;
                        if (x as i64) * (nums2[mid] as i64) <= p {
                            right = mid;
                        } else {
                            left = mid + 1;
                        }
                    }
                    cnt += (n - left) as i64;
                } else if p >= 0 {
                    cnt += n as i64;
                }
            }
            cnt
        };

        while l < r {
            // 外层二分乘积阈值 mid，寻找最小的使 count(mid) >= k 的值
            let mid = l + (r - l) / 2;
            if count(mid) >= k {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        l
    }
}
