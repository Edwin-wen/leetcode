// ============================================================================
// 2742. 给墙壁刷油漆 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示从第 i 堵墙开始，当前已累计的免费油漆匠可用时间额度为 j（编码时对非 Python 语言加偏移量 n 防负数）时，刷完剩余所有墙的最小开销。
// 若剩余墙数 n - i <= 免费时间额度，则剩余墙可全部免费刷完返回 0；若 i >= n 则方案非法返回无穷大；否则第 i 堵墙可由付费匠刷（花费 cost[i]，额度加 time[i]）或免费匠刷（花费 0，额度减 1），两者取较小值。
//
// 【图示推演】
// 以 cost = [1, 2, 3, 2], time = [1, 2, 3, 2] (n = 4) 为例：
//   i=0 选付费(花1, 额度+1): -> dfs(1, 1)
//   i=1 选付费(花2, 额度+2): -> dfs(2, 3)
//   i=2 时剩余 4-2=2 堵墙 <= 免费额度 3 -> 返回 0
//   总最小开销 = 1 + 2 + 0 = 3
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，状态数 (i, j) 为 O(n^2)，每个状态 O(1) 转移。
// 空间复杂度：O(n^2)，记忆化数组及递归栈空间。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn paint_walls(cost: Vec<i32>, time: Vec<i32>) -> i32 {
        let n = cost.len();
        let mut record_vec: Vec<Vec<i32>> = vec![vec![-1; n << 1 | 1]; n];
        Self::dfs(&mut record_vec, 0, n as i32, n as i32, &time, &cost)
    }

    #[allow(dead_code)]
    fn dfs(
        record_vec: &mut Vec<Vec<i32>>,
        i: i32,
        j: i32,
        n: i32,
        time: &Vec<i32>,
        cost: &Vec<i32>,
    ) -> i32 {
        // 剩余墙数不超过当前免费额度 (j - n)，剩余全免费刷完
        if n - i <= j - n {
            // All the remaining walls can be printed at no cost
            // Just return 0
            return 0;
        }
        // 已越界但免费额度不足，返回无穷大表示非法方案
        if i >= n {
            // No way this case can be achieved
            // Just return +INF
            return 1 << 30;
        }
        if record_vec[i as usize][j as usize] == -1 {
            // This record hasn't been written
            // 在付费刷与免费刷第 i 堵墙两种选择中取最小开销
            record_vec[i as usize][j as usize] = std::cmp::min(
                Self::dfs(record_vec, i + 1, j + time[i as usize], n, time, cost)
                    + cost[i as usize],
                Self::dfs(record_vec, i + 1, j - 1, n, time, cost),
            );
        }
        record_vec[i as usize][j as usize]
    }
}
