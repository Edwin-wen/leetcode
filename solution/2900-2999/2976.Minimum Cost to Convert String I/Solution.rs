// ============================================================================
// 2976. 转换字符串的最小成本 I - 方法一：Floyd 算法
//
// 【算法思路】
// 将 26 个小写字母视作有向图的 26 个节点，每条转换规则 (original[i] -> changed[i], cost[i]) 为一条有向边（重边保留最小权值），自身到自身代价为 0。
// 运行 Floyd 算法在 O(26^3) 时间内求出任意两个字母之间的最小转换成本矩阵 g。
// 最后逐位遍历 source 和 target：若对应字符不同且 g[x][y] 为无穷大则返回 -1，否则累加 g[x][y]。
//
// 【图示推演】
// 以 source = 「abcd」, target = 「acbe」 为例：
//   建图并运行 Floyd 后得到最短路：g[b][c]=5, g[c][b]=g[c][e]+g[e][b]=1+2=3, g[d][e]=20
//   逐位比对：
//     i=0: a==a (0), i=1: b->c (5), i=2: c->b (3), i=3: d->e (20)
//   总最小成本 = 0 + 5 + 3 + 20 = 28
//
// 【复杂度分析】
// 时间复杂度：O(m + n + |Sigma|^3)，|Sigma| = 26，建图 O(m)，Floyd O(26^3)，扫描字符串 O(n)。
// 空间复杂度：O(|Sigma|^2)，存储 26 * 26 的最短路矩阵。
// ============================================================================

impl Solution {
    pub fn minimum_cost(
        source: String,
        target: String,
        original: Vec<char>,
        changed: Vec<char>,
        cost: Vec<i32>,
    ) -> i64 {
        let inf: i64 = i64::MAX / 4;
        let mut g = vec![vec![inf; 26]; 26];

        for i in 0..26 {
            g[i][i] = 0;
        }

        for i in 0..original.len() {
            let x = (original[i] as u8 - b'a') as usize;
            let y = (changed[i] as u8 - b'a') as usize;
            // 建有向图，重边保留最小转换成本
            g[x][y] = g[x][y].min(cost[i] as i64);
        }

        for k in 0..26 {
            for i in 0..26 {
                for j in 0..26 {
                    let v = g[i][k] + g[k][j];
                    if v < g[i][j] {
                        // Floyd 算法求任意两字母间的最小转换成本
                        g[i][j] = v;
                    }
                }
            }
        }

        let mut ans: i64 = 0;
        for (a, b) in source.bytes().zip(target.bytes()) {
            if a != b {
                let x = (a - b'a') as usize;
                let y = (b - b'a') as usize;
                // 若某字符对不可达则返回 -1，否则累加成本
                if g[x][y] >= inf {
                    return -1;
                }
                ans += g[x][y];
            }
        }

        ans
    }
}
