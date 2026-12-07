// ============================================================================
// 3740. 三个相等元素之间的最小距离 I - 方法一：哈希表
//
// 【算法思路】
// 对于三个满足 i < j < k 的下标，三元组距离 |i-j| + |j-k| + |k-i| = (j-i) + (k-j) + (k-i) = 2 * (k - i)，
// 只与首尾下标之差有关。因此对同一数值，最优三元组一定是其有序下标列表中连续相邻的三个下标。
// 用哈希表 g 按值收集所有下标，再对每条下标列表滑动长度为 3 的窗口，计算 2 * (ls[h+2] - ls[h]) 并取最小值。
//
// 【图示推演】
// 以 nums = [1, 1, 2, 3, 2, 1, 2] 为例：
// g[1] = [0, 1, 5] -> 窗口 (0, 1, 5): 距离 = 2 * (5 - 0) = 10
// g[2] = [2, 4, 6] -> 窗口 (2, 4, 6): 距离 = 2 * (6 - 2) = 8
// g[3] = [3] -> 长度不足 3，跳过。最终最小距离为 8。
//
// 【复杂度分析】
// 时间复杂度：O(n)，分组与遍历所有相邻三元组窗口均为线性时间。
// 空间复杂度：O(n)，哈希表存储全部下标。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn minimum_distance(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        let mut g: HashMap<i32, Vec<usize>> = HashMap::new();
        for (i, &num) in nums.iter().enumerate() {
            // 按值将下标收集到对应的 Vec 中
            g.entry(num).or_insert_with(Vec::new).push(i);
        }

        let inf = 1 << 30;
        let mut ans = inf;
        for ls in g.values() {
            let m = ls.len();
            if m < 3 {
                continue;
            }
            // 对长度至少为 3 的下标列表滑动三元组窗口
            for h in 0..m - 2 {
                let i = ls[h];
                let k = ls[h + 2];
                // 计算相邻三元组距离 2 * (k - i) 并更新最小值
                let t = (k - i) as i32 * 2;
                ans = ans.min(t);
            }
        }

        if ans == inf {
            -1
        } else {
            ans
        }
    }
}
