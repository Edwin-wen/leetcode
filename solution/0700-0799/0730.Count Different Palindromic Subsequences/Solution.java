// clang-format off
// ============================================================================
// 730. 统计不同回文子序列 - 方法一：区间动态规划
//
// 【算法思路】
// 由于只有 'a'~'d' 四种字符，为避免同一回文串在不同位置重复计数，按回文串首尾字符分类进行区间 DP。
// 定义 dp[i][j][k] 表示子串 s[i..j] 中以字符 c = 'a' + k 作为首尾字母的不同非空回文子序列数目。
// 状态转移：
// 1. 当 s[i] == c 且 s[j] == c 时，在内部所有不同回文子序列两端包上字符 c，再加上单字符 「c」 与双字符 「cc」 共 2 种，即 dp[i][j][k] = 2 + sum(dp[i+1][j-1][0..3])。
// 2. 否则向不包含字符 c 的那一端或两端收缩区间：分别继承 dp[i][j-1][k]、dp[i+1][j][k] 或 dp[i+1][j-1][k]。
//
// 【图示推演】
// s = 「bccb」, n = 4:
// len=1: dp[0][0]['b']=1, dp[1][1]['c']=1, dp[2][2]['c']=1, dp[3][3]['b']=1
// len=2: s[1..2]=「cc」 -> dp[1][2]['c'] = 2 + 0 = 2 (「c」, 「cc」)
// len=4: s[0..3]=「bccb」 -> 两端均为 'b', dp[0][3]['b'] = 2 + dp[1][2]['c'] = 4 (「b」,「bb」,「bcb」,「bccb」)
//        字符 'c' 仅继承 dp[1][2]['c'] = 2 (「c」,「cc」) -> 总和 4 + 2 = 6
//
// 【复杂度分析】
// 时间复杂度 O(C * n^2)，空间复杂度 O(C * n^2)，其中 n 为字符串长度，字符集大小 C = 4。
// ============================================================================
// clang-format on

class Solution {
    private final int MOD = (int) 1e9 + 7;

    public int countPalindromicSubsequences(String s) {
        int n = s.length();
        long[][][] dp = new long[n][n][4];
        for (int i = 0; i < n; ++i) {
            // 长度为 1 的子串仅能构成 1 种以 s[i] 为首尾的回文
            dp[i][i][s.charAt(i) - 'a'] = 1;
        }
        for (int l = 2; l <= n; ++l) {
            for (int i = 0; i + l <= n; ++i) {
                int j = i + l - 1;
                for (char c = 'a'; c <= 'd'; ++c) {
                    int k = c - 'a';
                    if (s.charAt(i) == c && s.charAt(j) == c) {
                        // 两端均为 c 时，枚举内部区间 s[i+1..j-1] 的四种收尾回文并加 2
                        dp[i][j][k] = 2 + dp[i + 1][j - 1][0] + dp[i + 1][j - 1][1]
                            + dp[i + 1][j - 1][2] + dp[i + 1][j - 1][3];
                        dp[i][j][k] %= MOD;
                    } else if (s.charAt(i) == c) {
                        // 只有左端是 c 时，以 c 为首尾的回文不可能用到 s[j]，继承 dp[i][j-1][k]
                        dp[i][j][k] = dp[i][j - 1][k];
                    } else if (s.charAt(j) == c) {
                        // 右端是 c 或两端皆非 c 时，相应地收缩左边界或双侧边界
                        dp[i][j][k] = dp[i + 1][j][k];
                    } else {
                        dp[i][j][k] = dp[i + 1][j - 1][k];
                    }
                }
            }
        }
        long ans = 0;
        for (int k = 0; k < 4; ++k) {
            ans += dp[0][n - 1][k];
        }
        return (int) (ans % MOD);
    }
}