// ============================================================================
// 975. 奇偶跳 - 方法一：有序集合 + 记忆化搜索
//
// 【算法思路】
// 奇数跳需去右侧不小于 arr[i] 的最小值（同值取最小下标），偶数跳需去右侧不大于 arr[i] 的最大值（同值取最小下标）。
// 从右往左扫描数组，用有序映射（key=元素值，val=最新覆盖的最小下标）即可 O(log n) 查得每个位置的后继 g[i][1]（奇跳）和 g[i][0]（偶跳），无后继记为 -1。
// 接着以 dfs(i, k) 记忆化搜索从下标 i、下一步奇偶性为 k 出发能否到达终点 n-1，统计所有 dfs(i, 1) 为真的起点个数。
//
// 【图示推演】
// 以 arr = [10, 13, 12, 14, 15] 为例，从右往左构建有序表并求 g：
//   i=4 (15): d={15:4}
//   i=3 (14): g[3][1]=4(>=14最小), g[3][0]=-1; d={14:3, 15:4}
//   i=2 (12): g[2][1]=3(>=12最小), g[2][0]=-1; d={12:2, 14:3, 15:4}
//   i=1 (13): g[1][1]=3(>=13最小), g[1][0]=2(<=13最大); d={12:2, 13:1, 14:3, 15:4}
//   i=0 (10): g[0][1]=2(>=10最小), g[0][0]=-1
//   搜索起点奇跳：i=3->4(达), i=4(达)；其余均卡死，共 2 个好起点。
//
// 【复杂度分析】
// 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
// ============================================================================

use std::collections::BTreeMap;

impl Solution {
    pub fn odd_even_jumps(arr: Vec<i32>) -> i32 {
        let n: usize = arr.len();
        let mut f: Vec<Vec<Option<i32>>> = vec![vec![None; 2]; n];
        let mut g: Vec<Vec<i32>> = vec![vec![-1; 2]; n];
        let mut tm: BTreeMap<i32, usize> = BTreeMap::new();

        for i in (0..n).rev() {
            // range(arr[i]..) 的首项即右侧不小于 arr[i] 的最小元素（奇跳后继）
            if let Some((_, &v)) = tm.range(arr[i]..).next() {
                g[i][1] = v as i32;
            }
            // range(..=arr[i]) 的末项即右侧不大于 arr[i] 的最大元素（偶跳后继）
            if let Some((_, &v)) = tm.range(..=arr[i]).next_back() {
                g[i][0] = v as i32;
            }
            tm.insert(arr[i], i);
        }

        fn dfs(
            i: usize,
            k: usize,
            n: usize,
            f: &mut Vec<Vec<Option<i32>>>,
            g: &Vec<Vec<i32>>,
        ) -> i32 {
            if i == n - 1 {
                return 1;
            }
            if g[i][k] == -1 {
                return 0;
            }
            if let Some(v) = f[i][k] {
                return v;
            }
            // 记忆化计算：跳往后继并切换奇偶性，将可达性存入 Option
            let res = dfs(g[i][k] as usize, k ^ 1, n, f, g);
            f[i][k] = Some(res);
            res
        }

        let mut ans: i32 = 0;
        for i in 0..n {
            // 枚举所有起始索引并从奇数跳（k=1）开始计数
            ans += dfs(i, 1, n, &mut f, &g);
        }
        ans
    }
}
