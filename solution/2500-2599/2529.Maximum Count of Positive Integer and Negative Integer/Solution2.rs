// ============================================================================
// 2529. 正整数和负整数的最大计数 - 方法二：二分查找
// 【算法思路】
// 利用数组非递减有序的性质，通过两次二分查找（lower_bound）定位边界：
// 1. 找到第一个 >= 1 的下标 i，则正整数个数为 a = n - i；
// 2. 找到第一个 >= 0 的下标 j，则负整数个数为 b = j；
// 最后返回 max(a, b)。
// 【图示推演】
// 以 nums = [-3, -2, -1, 0, 0, 1, 2] (n = 7) 为例：
//   lower_bound(1) -> i = 5 -> 正整数个数 a = 7 - 5 = 2
//   lower_bound(0) -> j = 3 -> 负整数个数 b = 3
//   返回 max(2, 3) = 3。
// 【复杂度分析】
// 时间复杂度：O(log n)；空间复杂度：O(1)。
// ============================================================================

impl Solution {
    fn search(nums: &Vec<i32>, x: i32) -> usize {
        let mut left = 0;
        let mut right = nums.len();
        while left < right {
            let mid = (left + right) >> 1;
            // 二分查找第一个大于等于 x 的位置
            if nums[mid] >= x {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        left
    }

    pub fn maximum_count(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        // 定位第一个 >= 1 的下标，后缀长度即为正整数个数
        let i = Self::search(&nums, 1);
        // 定位第一个 >= 0 的下标，前缀长度即为负整数个数
        let j = Self::search(&nums, 0);
        (n - i).max(j) as i32
    }
}
