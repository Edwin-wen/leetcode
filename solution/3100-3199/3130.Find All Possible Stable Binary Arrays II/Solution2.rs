// ============================================================================
// 3130. 找出所有稳定的二进制数组 II - 方法二：动态规划
//
// 【算法思路】
// 将记忆化搜索改写为迭代动态规划，避免大数据下的递归栈开销。定义 f[i][j][k] 表示使用 i 个 0、j 个 1 且末位为 k 的稳定数组个数。
// 初始化单色且长度不超过 limit 的状态为 1，按 i、j 升序填表，利用容斥减去连续 limit+1 个相同数字的非法方案，最终返回 f[zero][one][0] + f[zero][one][1] 模 10^9+7。
//
// 【图示推演】
// 示例：zero = 1, one = 2, limit = 1
//   初始：f[1][0][0] = 1, f[0][1][1] = 1
//   填表 (i=1, j=1)：f[1][1][0] = 1, f[1][1][1] = 1
//   填表 (i=1, j=2)：
//     f[1][2][0] = f[0][2][0] + f[0][2][1] - 0 = 0
//     f[1][2][1] = f[1][1][0] + f[1][1][1] - f[1][0][0] = 1
//   答案 = (0 + 1) % mod = 1
//
// 【复杂度分析】
// 时间复杂度：O(zero * one)，双重循环遍历所有状态，每次 O(1) 转移。
// 空间复杂度：O(zero * one)，存储三维 DP 表 f。
// ============================================================================

impl Solution {
    pub fn number_of_stable_arrays(zero: i32, one: i32, limit: i32) -> i32 {
        let mod_: i64 = 1_000_000_007;

        let zero = zero as usize;
        let one = one as usize;
        let limit = limit as usize;

        let mut f = vec![vec![[0_i64; 2]; one + 1]; zero + 1];

        // 初始化仅含 0 且长度不超过 limit 的稳定序列
        for i in 1..=zero.min(limit) {
            f[i][0][0] = 1;
        }

        for j in 1..=one.min(limit) {
            f[0][j][1] = 1;
        }

        for i in 1..=zero {
            for j in 1..=one {
                // 提取末尾连续 limit+1 个 0 的非法方案数
                let x = if i > limit { f[i - limit - 1][j][1] } else { 0 };
                let y = if j > limit { f[i][j - limit - 1][0] } else { 0 };

                // 状态转移并加上 mod_ 防止减法溢出为负
                f[i][j][0] = (f[i - 1][j][0] + f[i - 1][j][1] - x + mod_) % mod_;
                f[i][j][1] = (f[i][j - 1][0] + f[i][j - 1][1] - y + mod_) % mod_;
            }
        }

        ((f[zero][one][0] + f[zero][one][1]) % mod_) as i32
    }
}
