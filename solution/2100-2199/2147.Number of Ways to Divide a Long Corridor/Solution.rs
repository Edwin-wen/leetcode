// ============================================================================
// 2147. 分隔长廊的方案数 - 方法一：记忆化搜索
// 【算法思路】
// 定义 dfs(i, k) 表示处理到位置 i、且当前段已包含 k 个座位时的合法划分方案数（k 取值 0, 1, 2）。
// 若当前字符为 'S' 则 k 加 1，若 k > 2 则非法返回 0；否则可以继续留在当前段 dfs(i + 1, k)，当 k == 2 时还可额外选择在此处放屏风开启新段 dfs(i + 1, 0)，用记忆化数组 f 缓存状态。
// 【图示推演】
// 以 corridor = 「SSPPSPS」 为例：
//   位置 0..1 凑齐 2 个 'S' (k = 2)，位置 2, 3 为 'P'
//   在位置 1, 2, 3 之后均有机会放置屏风 (共 3 种切法)，后续恰剩 2 个 'S'
//   故 dfs(0, 0) = 3
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为走廊字符串长度。
// ============================================================================

impl Solution {
    pub fn number_of_ways(corridor: String) -> i32 {
        let n: usize = corridor.len();
        let bytes = corridor.as_bytes();
        let modv: i32 = 1_000_000_007;

        let mut f = vec![vec![-1; 3]; n];

        fn dfs(
            i: usize,
            k: usize,
            n: usize,
            bytes: &[u8],
            f: &mut Vec<Vec<i32>>,
            modv: i32,
        ) -> i32 {
            if i >= n {
                // 走到走廊末尾，恰好凑齐 2 个座位才算一种合法方案
                return if k == 2 { 1 } else { 0 };
            }
            if f[i][k] != -1 {
                return f[i][k];
            }

            let mut nk = k;
            if bytes[i] == b'S' {
                nk += 1;
            }
            if nk > 2 {
                return 0;
            }

            // 不放屏风，继续将后续位置归入当前段
            let mut res = dfs(i + 1, nk, n, bytes, f, modv);
            if nk == 2 {
                // 当前段已有 2 个座位时，可选择放置屏风开启新段
                res = (res + dfs(i + 1, 0, n, bytes, f, modv)) % modv;
            }

            f[i][k] = res;
            res
        }

        dfs(0, 0, n, bytes, &mut f, modv)
    }
}
