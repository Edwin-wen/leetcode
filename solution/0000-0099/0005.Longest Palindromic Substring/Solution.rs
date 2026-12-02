// ============================================================================
// 5. 最长回文子串 - 方法一：动态规划
//
// 【算法思路】
// 设 f[i][j] 表示子串 s[i..j] 是否为回文串。所有长度 <= 1 的子串均为回文，因此可先将表整体初始化为 true（包含 i >= j 的情况）。
// 对于 i < j，当且仅当 s[i] == s[j] 且内层区间 f[i + 1][j - 1] 为 true 时，f[i][j] 为 true。
// 由于状态转移依赖左下方的 f[i + 1][j - 1]，外层需从大到小枚举左端点 i，内层从小到大枚举右端点 j，同时实时记录最长回文子串的起始位置与长度。
//
// 【图示推演】
// 示例：s = 「babad」
// i=3 (a): j=4(d) s[3]!=s[4] -> f[3][4]=F
// i=2 (b): j=3(a) F, j=4(d) F
// i=1 (a): j=3(a) s[1]==s[3] 且 f[2][2]=T -> f[1][3]=T (「aba」, len=3)
// i=0 (b): j=2(b) s[0]==s[2] 且 f[1][1]=T -> f[0][2]=T (「bab」, len=3)
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，需填充二维状态表的上三角部分，n 为字符串长度。
// - 空间复杂度：O(n^2)，用于存储状态数组 f。
//
// 【语言实现说明】
// 按右端点 end 从小到大枚举，长度 <= 2 时直接判定两端相等，其余依赖 dp[start+1][end-1]。
// ============================================================================

impl Solution {
    pub fn longest_palindrome(s: String) -> String {
        let (n, mut ans) = (s.len(), &s[..1]);
        let mut dp = vec![vec![false; n]; n];
        let data: Vec<char> = s.chars().collect();

        // 外层按右端点 end 递增，保证 dp[*][end-1] 已更新
        for end in 1..n {
            for start in 0..=end {
                if data[start] == data[end] {
                    // 区间长度 <= 2 直接成立，否则继承内层 dp[start+1][end-1]
                    dp[start][end] = end - start < 2 || dp[start + 1][end - 1];
                    // 若为更长的回文子串，更新答案切片 ans
                    if dp[start][end] && end - start + 1 > ans.len() {
                        ans = &s[start..=end];
                    }
                }
            }
        }
        ans.to_string()
    }
}
