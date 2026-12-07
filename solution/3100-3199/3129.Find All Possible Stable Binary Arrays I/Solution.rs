// ============================================================================
// 3129. 找出所有稳定的二进制数组 I - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j, k) 表示还剩 i 个 0、j 个 1 且当前位置填数字 k 时的稳定数组方案数。
// 以 k = 0 为例，前一位可填 0 或 1，方案数为 dfs(i-1, j, 0) + dfs(i-1, j, 1)；但若前一位填 0 且加上当前位恰好连续出现 limit+1 个 0，则非法，需减去倒数第 limit+1 位为 1 的情况 dfs(i-limit-1, j, 1)。k = 1 时同理，配合记忆化避免重复计算。
//
// 【图示推演】
// 示例：zero = 1, one = 2, limit = 1
//   dfs(1, 2, 0)：填 0 后剩 (0, 2)，前一位可为 0 或 1，再减超限项：
//     dfs(0, 2, 0) = 0, dfs(0, 2, 1) = 0 (因 2 > limit) -> 0
//   dfs(1, 2, 1)：填 1 后剩 (1, 1)：
//     dfs(1, 1, 0) = dfs(0, 1, 0) + dfs(0, 1, 1) - 0 = 0 + 1 = 1  (对应 [1,0])
//     dfs(1, 1, 1) = dfs(1, 0, 0) + dfs(1, 0, 1) - 0 = 1 + 0 = 1  (对应 [0,1])
//     减去超限项 dfs(1, 0, 0) = 1 (对应连续两个 1：[0,1,1])
//     结果 = 1 + 1 - 1 = 1  (唯一合法序列 [1,0,1])
//
// 【复杂度分析】
// 时间复杂度：O(zero * one)，共有 2 * (zero + 1) * (one + 1) 个状态，每个状态 O(1) 转移。
// 空间复杂度：O(zero * one)，用于记忆化表与递归调用栈。
// ============================================================================

impl Solution {
    pub fn number_of_stable_arrays(zero: i32, one: i32, limit: i32) -> i32 {
        const MOD: i64 = 1_000_000_007;

        fn dfs(i: i32, j: i32, k: usize, limit: i32, f: &mut Vec<Vec<[i64; 2]>>) -> i64 {
            if i < 0 || j < 0 {
                return 0;
            }

            // 边界：0 用尽时仅允许填 1 且剩余 1 不超过 limit
            if i == 0 {
                return if k == 1 && j <= limit { 1 } else { 0 };
            }

            if j == 0 {
                return if k == 0 && i <= limit { 1 } else { 0 };
            }

            let (iu, ju) = (i as usize, j as usize);

            // 命中记忆化缓存直接返回
            if f[iu][ju][k] != -1 {
                return f[iu][ju][k];
            }

            let res = if k == 0 {
                (dfs(i - 1, j, 0, limit, f) + dfs(i - 1, j, 1, limit, f)
                    - dfs(i - limit - 1, j, 1, limit, f)
                    // 填 0 时减去连续 limit+1 个 0 的非法方案，加 MOD 防负数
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
