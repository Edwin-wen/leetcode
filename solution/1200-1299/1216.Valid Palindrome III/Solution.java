// clang-format off
// ============================================================================
// 1216. 验证回文串 III - 方法一：区间动态规划（最长回文子序列）
// 【算法思路】
// 1. 删去最多 k 个字符可变为回文串，等价于 s 的最长回文子序列（LPS）长度至少为 n - k。
// 2. 定义 f[i][j] 表示子串 s[i..j] 的最长回文子序列长度，初始化 f[i][i] = 1；倒序枚举左端点 i、正序枚举右端点 j，若 s[i] == s[j] 则 f[i][j] = f[i+1][j-1] + 2，否则取 max(f[i+1][j], f[i][j-1])，一旦 f[i][j] + k >= n 立即返回 true。
// 【图示推演】
// s = 「abcdeca」, n = 7, k = 2 (需 LPS >= 5)
// 两端 'a'=='a': f[0][6] = f[1][5] + 2
// 内部 「bcdec」 含回文子序列 「cdc」(长度 3) -> f[0][6] = 3 + 2 = 5
// 5 + 2 >= 7 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n^2)；空间复杂度：O(n^2)。
// ============================================================================
// clang-format on

class Solution {
    public boolean isValidPalindrome(String s, int k) {
        int n = s.length();
        int[][] f = new int[n][n];
        for (int i = 0; i < n; ++i) {
            // 单个字符构成长度为 1 的回文子序列
            f[i][i] = 1;
        }
        for (int i = n - 2; i >= 0; --i) {
            for (int j = i + 1; j < n; ++j) {
                // 两端相等时内缩加 2，否则取舍弃左端或右端的较大值
                if (s.charAt(i) == s.charAt(j)) {
                    f[i][j] = f[i + 1][j - 1] + 2;
                } else {
                    f[i][j] = Math.max(f[i + 1][j], f[i][j - 1]);
                }
                // 当前最长回文子序列长度达到 n - k 即满足 k 回文条件
                if (f[i][j] + k >= n) {
                    return true;
                }
            }
        }
        return false;
    }
}