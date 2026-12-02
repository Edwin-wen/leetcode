// ============================================================================
// 34. 在排序数组中查找元素的第一个和最后一个位置 - 方法一：二分查找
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

impl Solution {
    pub fn search_range(nums: Vec<i32>, target: i32) -> Vec<i32> {
        let n = nums.len();
        let search = |x| {
            let mut left = 0;
            let mut right = n;
            while left < right {
                // 采用 left + (right - left) ╱ 2 防止无符号索引相加溢出
                let mid = left + (right - left) / 2;
                // 若 nums[mid] < x，说明第一个 >= x 的位置必定在 mid 右侧
                if nums[mid] < x {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            left
        };
        // 查找 target 首次出现的下界位置
        let l = search(target);
        // 查找 target + 1 的下界，用于确定 target 的右边界 r - 1
        let r = search(target + 1);
        if l == r {
            return vec![-1, -1];
        }
        vec![l as i32, (r - 1) as i32]
    }
}
