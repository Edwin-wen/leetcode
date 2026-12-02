// ============================================================================
// 1671. 得到山形数组的最少删除次数 - 方法一：动态规划
//
// 【算法思路】
// 使删除次数最少等价于保留最长的山形子序列。
// 定义 left[i] 为以 nums[i] 结尾的最长严格上升子序列（LIS）长度，
// right[i] 为以 nums[i] 开头的最长严格下降子序列（LDS）长度。
// 枚举每个满足 left[i] > 1 且 right[i] > 1 的峰顶 i，最长山形长度为 max(left[i] + right[i] - 1)，答案为 n 减去该最大值。
//
// 【图示推演】
// 示例：nums = [2, 1, 1, 5, 6, 2, 3, 1]
//   left  = [1, 1, 1, 2, 3, 2, 3, 1]
//   right = [2, 1, 1, 3, 3, 2, 2, 1]
//   峰顶 i=4(值 6): left[4]=3, right[4]=3 -> 山形长 3+3-1 = 5（[1,5,6,3,1]）
//   最少删除次数 = 8 - 5 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，分别计算 left 和 right 的 DP 数组。
// 空间复杂度：O(n)，left 和 right 数组占用空间。
// ============================================================================

impl Solution {
    pub fn minimum_mountain_removals(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        let mut left = vec![1; n];
        let mut right = vec![1; n];
        for i in 1..n {
            for j in 0..i {
                if nums[i] > nums[j] {
                    // DP 计算以 i 结尾的最长严格上升子序列长度
                    left[i] = left[i].max(left[j] + 1);
                }
            }
        }
        for i in (0..n - 1).rev() {
            for j in i + 1..n {
                if nums[i] > nums[j] {
                    // DP 计算以 i 开头的最长严格下降子序列长度
                    right[i] = right[i].max(right[j] + 1);
                }
            }
        }

        let mut ans = 0;
        for i in 0..n {
            // 峰顶两侧均须严格存在上升/下降段，更新最长山形长度
            if left[i] > 1 && right[i] > 1 {
                ans = ans.max(left[i] + right[i] - 1);
            }
        }

        (n as i32) - ans
    }
}
