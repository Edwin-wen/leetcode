// ============================================================================
// 3741. 三个相等元素之间的最小距离 II - 方法一：哈希表
//
// 【算法思路】
// 与第 3740 题相同，只是数组长度扩展到 n <= 10^5。对于有序三元组 i < j < k，
// 距离 |i-j| + |j-k| + |k-i| 恒等于 2 * (k - i)，故同一数值的最优三元组必为下标列表中相邻的三项。
// 用哈希表按值记录升序下标列表，线性扫描所有相邻三项 (ls[h], ls[h+1], ls[h+2]) 并取 2 * (k - i) 最小值即可。
//
// 【图示推演】
// 以 nums = [1, 2, 1, 1, 3] 为例：
// g[1] = [0, 2, 3] -> 窗口 (0, 2, 3): 距离 = 2 * (3 - 0) = 6
// g[2] = [1], g[3] = [4] -> 长度均不足 3，跳过。
// 最终返回 6。
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次建表与单次扫描所有下标列表。
// 空间复杂度：O(n)，哈希表共存储 n 个下标。
// ============================================================================

use std::collections::HashMap;

impl Solution {
    pub fn minimum_distance(nums: Vec<i32>) -> i32 {
        let n = nums.len();
        let mut g: HashMap<i32, Vec<usize>> = HashMap::new();
        for (i, &num) in nums.iter().enumerate() {
            // 按元素值分组收集下标
            g.entry(num).or_insert_with(Vec::new).push(i);
        }

        let inf = 1 << 30;
        let mut ans = inf;
        for ls in g.values() {
            let m = ls.len();
            if m < 3 {
                continue;
            }
            // 对长度 >= 3 的下标列表枚举相邻三元组
            for h in 0..m - 2 {
                let i = ls[h];
                let k = ls[h + 2];
                // 计算 2 * (k - i) 并维护最小距离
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
