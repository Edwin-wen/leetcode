// clang-format off
// ============================================================================
// 97. 交错字符串 - 方法二：动态规划
//
// 【题目描述】
// 给定三个字符串 s1、s2、s3，请你帮忙验证 s3 是否是由 s1 和 s2 交错 组成的。
//
// 两个字符串 s 和 t 交错 的定义与过程如下，其中每个字符串都会被分割成若干 非空 子字符串：
//
// - s = s_1 + s_2 + ... + s_n
//
// - t = t_1 + t_2 + ... + t_m
//
// - |n - m| <= 1
//
// - 交错 是 s_1 + t_1 + s_2 + t_2 + s_3 + t_3 + ... 或者 t_1 + s_1 + t_2 + s_2 + t_3 + s_3 + ...
//
// 注意：a + b 意味着字符串 a 和 b 连接。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：s1 = "aabcc", s2 = "dbbca", s3 = "aadbbcbcac"
// 输出：true
//
// 示例 2：
//
// 输入：s1 = "aabcc", s2 = "dbbca", s3 = "aadbbbaccc"
// 输出：false
//
// 示例 3：
//
// 输入：s1 = "", s2 = "", s3 = ""
// 输出：true
//
// 提示：
//
// - 0 <= s1.length, s2.length <= 100
//
// - 0 <= s3.length <= 200
//
// - s1、s2、和 s3 都由小写英文字母组成
//
// 进阶：您能否仅使用 O(s2.length) 额外的内存空间来解决它?
//
// 【算法思路】
// 将方法一转为自底向上的二维动态规划：定义 f[i][j] 表示 s1 的前 i 个字符与 s2 的前 j 个字符能否交错构成 s3 的前 i + j 个字符，初始化 f[0][0] = true。
// 考察 s3 的第 i + j 个字符（下标 k = i + j - 1）：若 i > 0 且 s1[i-1] == s3[k]，则 f[i][j] 可由 f[i-1][j] 转移而来；若 j > 0 且 s2[j-1] == s3[k]，则 f[i][j] 还可由 f[i][j-1] 转移而来（取逻辑或）。最终返回 f[m][n]。
//
// 【图示推演】
// 示例：s1 = 「ab」, s2 = 「bc」, s3 = 「abbc」
// DP 表 f[i][j] (i 为行 0..2, j 为列 0..2):
//       j=0   j=1(b)  j=2(c)
// i=0:   T     F       F
// i=1(a):T     T(ab)   F
// i=2(b):F     T(abb)  T(abbc)
// 最终 f[2][2] = true
//
// 【复杂度分析】
// 时间复杂度：O(mn)；空间复杂度：O(mn)。
// ============================================================================
// clang-format on

class Solution {
    public boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length(), n = s2.length();
        // 长度之和不为 s3.length() 时直接返回 false
        if (m + n != s3.length()) {
            return false;
        }
        boolean[][] f = new boolean[m + 1][n + 1];
        // 初始化边界 f[0][0] = true
        f[0][0] = true;
        for (int i = 0; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                int k = i + j - 1;
                // 尝试由 s1 的第 i 个字符提供 s3 的第 i+j 个字符
                if (i > 0 && s1.charAt(i - 1) == s3.charAt(k)) {
                    f[i][j] = f[i - 1][j];
                }
                // 尝试由 s2 的第 j 个字符提供 s3 的第 i+j 个字符
                if (j > 0 && s2.charAt(j - 1) == s3.charAt(k)) {
                    f[i][j] |= f[i][j - 1];
                }
            }
        }
        return f[m][n];
    }
}