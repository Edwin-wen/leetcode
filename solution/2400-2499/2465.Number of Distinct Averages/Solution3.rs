// ============================================================================
// 2465. 不同的平均值数目 - 方法三：排序 + 集合判重计数
// 【算法思路】
// 对数组排序后，双指针首尾配对求两数之和 x = nums[i] + nums[n - 1 - i]。
// 使用 HashSet 记录已出现的和，若 x 尚未出现则插入集合并将答案加一。
// 【图示推演】
// 示例: nums = [4, 1, 4, 0, 3, 5] -> 排序: [0, 1, 3, 4, 4, 5]
// i=0: x = 5 不在 set -> 插入 5, ans = 1
// i=1: x = 5 已在 set -> 跳过
// i=2: x = 7 不在 set -> 插入 7, ans = 2
// 返回 ans = 2。
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序耗时 O(n log n)，集合判重耗时 O(n)。
// 空间复杂度：O(n)，哈希集合最多存储 n/2 个元素。
// ============================================================================

use std::collections::HashSet;

impl Solution {
    pub fn distinct_averages(nums: Vec<i32>) -> i32 {
        let mut set = HashSet::new();
        let mut ans = 0;
        let n = nums.len();
        let mut nums = nums;
        // 排序后首尾配对即为每轮删除的最值对
        nums.sort();

        for i in 0..n >> 1 {
            let x = nums[i] + nums[n - i - 1];

            // 若该和已记录过则跳过
            if set.contains(&x) {
                continue;
            }

            // 记录新出现的和并递增答案
            set.insert(x);
            ans += 1;
        }

        ans
    }
}
