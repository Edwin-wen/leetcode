// ============================================================================
// 1668. 最大重复子字符串 - 方法一：直接枚举
//
// 【题目描述】
// 给你一个字符串 sequence ，如果字符串 word 连续重复 k 次形成的字符串是 sequence 的一个子字符串，那么单词 word 的 重复值为 k 。单词 word 的 最大重复值 是单词 word 在 sequence 中最大的重复值。如果 word 不是 sequence 的子串，那么重复值 k 为 0 。
//
// 给你一个字符串 sequence 和 word ，请你返回 最大重复值 k 。
//
// 示例 1：
//
// 输入：sequence = "ababc", word = "ab"
// 输出：2
// 解释："abab" 是 "ababc" 的子字符串。
//
// 示例 2：
//
// 输入：sequence = "ababc", word = "ba"
// 输出：1
// 解释："ba" 是 "ababc" 的子字符串，但 "baba" 不是 "ababc" 的子字符串。
//
// 示例 3：
//
// 输入：sequence = "ababc", word = "ac"
// 输出：0
// 解释："ac" 不是 "ababc" 的子字符串。
//
// 提示：
//
// - 1
//
// - 1
//
// - sequence 和 word 都只包含小写英文字母。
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
