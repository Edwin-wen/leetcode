// ============================================================================
// 1411. 给 N x 3 网格图涂色的方案数 - 方法二：状态压缩 + 动态规划
// 【题目描述】
// 你有一个 n x 3 的网格图 grid ，你需要用 红，黄，绿 三种颜色之一给每一个格子上色，且确保相邻格子颜色不同（也就是有相同水平边或者垂直边的格子颜色不同）。
//
// 给你网格图的行数 n 。
//
// 请你返回给 grid 涂色的方案数。由于答案可能会非常大，请你返回答案对 10^9 + 7 取余的结果。
//
// 示例 1：
//
// 输入：n = 1
// 输出：12
// 解释：总共有 12 种可行的方法：
// [图示见题面]
//
// 示例 2：
//
// 输入：n = 2
// 输出：54
//
// 示例 3：
//
// 输入：n = 3
// 输出：246
//
// 示例 4：
//
// 输入：n = 7
// 输出：106494
//
// 示例 5：
//
// 输入：n = 5000
// 输出：30228214
//
// 提示：
//
// - n == grid.length
//
// - grid[i].length == 3
//
// - 1 <= n <= 5000
//
// 【算法思路】
// 将一行的 3 个格子编码为 0~26 的三进制数，先用 f1 筛选出行内相邻不同色的合法状态集合 valid，再用 f2 预处理每个合法状态可转移到的下一行相容状态表 d。
// 使用滚动数组 f 维护当前行各状态的方案数，每新增一行即按邻接表 d 累加转移并取模，最终对所有状态求和。
// 【图示推演】
// 三进制编码（0=红, 1=黄, 2=绿），共 3^3 = 27 种状态：
// f1 过滤掉相邻同色状态 -> 保留 12 个合法状态，初值 f[i] = 1
// f2 建图：若状态 i 与 j 在 3 列上均不同色，则连边 i -> j
// 迭代 n - 1 轮：g[j] = sum(f[i]) % mod -> 最终 sum(f) % mod
// 【复杂度分析】
// 时间复杂度：O(n * 12 * 5) = O(n)（通用列数 m 为 O((m + n) * 3^(2m))）；空间复杂度：O(3^m) = O(1)。
// ============================================================================

use std::collections::{HashMap, HashSet};

impl Solution {
    pub fn num_of_ways(n: i32) -> i32 {
        const MOD: i32 = 1_000_000_007;
        let m = 27;
        let mut valid = HashSet::new();
        let mut f = vec![0; m];

        for i in 0..m {
            if Self::f1(i as i32) {
                valid.insert(i as i32);
                f[i] = 1;
            }
        }

        let mut d: HashMap<i32, Vec<i32>> = HashMap::new();
        for &i in &valid {
            for &j in &valid {
                if Self::f2(i, j) {
                    // 预处理所有相容的上下行状态转移边
                    d.entry(i).or_insert_with(Vec::new).push(j);
                }
            }
        }

        for _ in 1..n {
            let mut g = vec![0; m];
            for &i in &valid {
                if let Some(neighbors) = d.get(&i) {
                    for &j in neighbors {
                        // 滚动数组累加相容状态的方案数
                        g[j as usize] = (g[j as usize] + f[i as usize]) % MOD;
                    }
                }
            }
            f = g;
        }

        let mut ans = 0;
        for x in f {
            ans = (ans + x) % MOD;
        }
        ans
    }

    // f1：检查三进制状态 x 的行内相邻格是否异色
    fn f1(mut x: i32) -> bool {
        let mut last = -1;
        for _ in 0..3 {
            if x % 3 == last {
                return false;
            }
            last = x % 3;
            x /= 3;
        }
        true
    }

    fn f2(mut x: i32, mut y: i32) -> bool {
        for _ in 0..3 {
            if x % 3 == y % 3 {
                return false;
            }
            x /= 3;
            y /= 3;
        }
        true
    }
}
