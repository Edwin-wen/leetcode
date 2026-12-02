// ============================================================================
// 1771. 由子序列构造的最长回文串的长度 - 方法一：动态规划
//
// 【算法思路】
// 将两个字符串拼接为 s = word1 + word2，问题转化为求 s 的最长回文子序列，且要求回文子序列至少各取一个字符自 word1 与 word2。
// 定义 f[i][j] 表示 s[i..j] 内的最长回文子序列长度：若 s[i] == s[j]，则 f[i][j] = f[i+1][j-1] + 2；否则 f[i][j] = max(f[i+1][j], f[i][j-1])。
// 只有当 s[i] == s[j] 且 i < len(word1) <= j 时，说明这对回文两端恰好分别来自 word1 和 word2，此时用 f[i][j] 更新答案。
//
// 【图示推演】
// 以 word1 = 「cacb」 (len=4), word2 = 「cbba」 为例，s = 「cacbcbba」：
//   倒序枚举左端点 i，正序枚举右端点 j：
//   i=1('a'), j=7('a'): s[1]==s[7] 且 1 < 4 <= 7 -> f[1][7] = f[2][6] + 2 = 3 + 2 = 5
//   其中内部 s[2..6]=「cbcbb」 的最长回文子序列为 「bcb」(长度 3)
//   故最终最长回文长度为 5 (「abcba」)
//
// 【复杂度分析】
// 时间复杂度：O((m + n)^2)，其中 m、n 分别为 word1 与 word2 的长度。
// 空间复杂度：O((m + n)^2)，二维区间 DP 表占用 O((m + n)^2) 空间。
// ============================================================================

impl Solution {
    pub fn longest_palindrome(word1: String, word2: String) -> i32 {
        let s: Vec<char> = format!("{}{}", word1, word2).chars().collect();
        let n = s.len();
        let mut f = vec![vec![0; n]; n];
        for i in 0..n {
            f[i][i] = 1;
        }
        let mut ans = 0;
        for i in (0..n - 1).rev() {
            for j in i + 1..n {
                if s[i] == s[j] {
                    // s[i] == s[j] 时，将两端字符纳入回文子序列
                    f[i][j] = f[i + 1][j - 1] + 2;
                    // 仅当两端分别来自 word1 和 word2 时更新最大长度
                    if i < word1.len() && j >= word1.len() {
                        ans = ans.max(f[i][j]);
                    }
                } else {
                    // 两端不等时取两个子区间的最大值
                    f[i][j] = f[i + 1][j].max(f[i][j - 1]);
                }
            }
        }
        ans
    }
}
