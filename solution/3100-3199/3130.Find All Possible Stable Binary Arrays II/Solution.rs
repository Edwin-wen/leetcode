// ============================================================================
// 3130. 找出所有稳定的二进制数组 II - 方法一：记忆化搜索
//
// 【算法思路】
// 本题与 3129 题题意相同但数据范围更大。定义 dfs(i, j, k) 表示还剩 i 个 0、j 个 1 且当前位填 k 的稳定数组方案数。
// 通过容斥原理，在累加前一位为 0 与 1 的方案后，减去末尾恰好连续出现 limit+1 个相同数字的非法分支（即倒数第 limit+1 位为另一种数字的状态），从而在 O(1) 时间内完成单次转移。
//
// 【图示推演】
// 示例：zero = 1, one = 2, limit = 1
//   dfs(1, 2, 0)：填 0 后剩 (0, 2)，因 2 > limit 返回 0
//   dfs(1, 2, 1)：
//     dfs(1, 1, 0) = 1 ([1,0])，dfs(1, 1, 1) = 1 ([0,1])
//     超限非法项：dfs(1, 0, 0) = 1 ([0,1,1])
//     dfs(1, 2, 1) = (1 + 1 - 1 + mod) % mod = 1  (对应 [1,0,1])
//   最终答案 = (0 + 1) % mod = 1
//
// 【复杂度分析】
// 时间复杂度：O(zero * one)，状态总数为 2 * (zero + 1) * (one + 1)，单次转移 O(1)。
// 空间复杂度：O(zero * one)，记忆化数组及递归栈空间。
// ============================================================================

impl Solution {
    pub fn number_of_stable_arrays(zero: i32, one: i32, limit: i32) -> i32 {
        const MOD: i64 = 1_000_000_007;

        fn dfs(i: i32, j: i32, k: usize, limit: i32, f: &mut Vec<Vec<[i64; 2]>>) -> i64 {
            if i < 0 || j < 0 {
                return 0;
            }

            // 边界：剩余 0 为 0 时，仅允许填 1 且 j <= limit
            if i == 0 {
                return if k == 1 && j <= limit { 1 } else { 0 };
            }

            if j == 0 {
                return if k == 0 && i <= limit { 1 } else { 0 };
            }

            let (iu, ju) = (i as usize, j as usize);

            // 已计算过的状态直接从缓存返回
            if f[iu][ju][k] != -1 {
                return f[iu][ju][k];
            }

            let res = if k == 0 {
                (dfs(i - 1, j, 0, limit, f) + dfs(i - 1, j, 1, limit, f)
                    - dfs(i - limit - 1, j, 1, limit, f)
                    // 填 0 时扣除连续 limit+1 个 0 的非法项并取模
                    + MOD)
                    % MOD
            } else {
                (dfs(i, j - 1, 0, limit, f) + dfs(i, j - 1, 1, limit, f)
                    - dfs(i, j - limit - 1, 0, limit, f)
                    + MOD)
                    % MOD
            };

            f[iu][ju][k] = res;
            res
        }

        let mut f = vec![vec![[-1_i64; 2]; (one + 1) as usize]; (zero + 1) as usize];

        ((dfs(zero, one, 0, limit, &mut f) + dfs(zero, one, 1, limit, &mut f)) % MOD) as i32
    }
}
