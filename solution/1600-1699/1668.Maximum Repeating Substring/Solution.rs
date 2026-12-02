// ============================================================================
// 1668. 最大重复子字符串 - 方法一：直接枚举
//
// 【算法思路】
// 由于 sequence 和 word 的长度均不超过 100，最大可能重复次数为 floor(len(sequence) / len(word))。
// 枚举重复次数 k（从大到小或从小到大），将 word 重复 k 次构造模式串，
// 判断其是否为 sequence 的子串；若从大到小枚举，首次命中即可直接返回 k。
//
// 【图示推演】
// 示例：sequence = 「ababc」, word = 「ab」
//   最大可能次数：5 / 2 = 2
//   k = 2: word * 2 = 「abab」，是 「ababc」 的子串 -> 直接返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为 sequence 长度，最多枚举 n / m 次，每次匹配 O(n * m) 或线性匹配。
// 空间复杂度：O(n)，构造重复子串占用的空间。
//
// 【语言实现说明】
// 本 Rust 实现采用动态规划：dp[i] 表示以位置 i 开头的连续匹配次数（向左回溯 i - m），时间复杂度 O(n * m)，空间复杂度 O(n)。
// ============================================================================

impl Solution {
    pub fn max_repeating(sequence: String, word: String) -> i32 {
        let n = sequence.len();
        let m = word.len();
        if n < m {
            return 0;
        }
        // dp[i] 记录以位置 i 为起点（向后延续）对应的累计连续重复次数
        let mut dp = vec![0; n - m + 1];
        for i in 0..=n - m {
            let s = &sequence[i..i + m];
            // 若切片 sequence[i..i+m] 等于 word，则从 dp[i-m] 转移加 1
            if s == word {
                dp[i] = (if (i as i32) - (m as i32) < 0 {
                    0
                } else {
                    dp[i - m]
                }) + 1;
            }
        }
        // 返回所有位置中最大的连续重复次数
        *dp.iter().max().unwrap()
    }
}
