// clang-format off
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
// clang-format on

class Solution {
    public int longestPalindrome(String word1, String word2) {
        String s = word1 + word2;
        int n = s.length();
        int[][] f = new int[n][n];
        for (int i = 0; i < n; ++i) {
            f[i][i] = 1;
        }
        int ans = 0;
        for (int i = n - 2; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                if (s.charAt(i) == s.charAt(j)) {
                    // 两端字符匹配，区间回文长度加 2
                    f[i][j] = f[i + 1][j - 1] + 2;
                    // 判断 i 属于 word1 且 j 属于 word2，保证两串均有非空贡献
                    if (i < word1.length() && j >= word1.length()) {
                        ans = Math.max(ans, f[i][j]);
                    }
                } else {
                    // 两端不匹配，取收缩左端或右端后的最大值
                    f[i][j] = Math.max(f[i + 1][j], f[i][j - 1]);
                }
            }
        }
        return ans;
    }
}