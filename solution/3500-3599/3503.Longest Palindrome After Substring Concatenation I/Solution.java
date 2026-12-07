// clang-format off
// ============================================================================
// 3503. 子字符串连接后的最长回文串 I - 方法一：枚举回文中点 + 动态规划
// 【题目描述】
// 给你两个字符串 s 和 t。
//
// 你可以从 s 中选择一个子串（可以为空）以及从 t 中选择一个子串（可以为空），然后将它们 按顺序 连接，得到一个新的字符串。
//
// 返回可以由上述方法构造出的 最长 回文串的长度。
//
// 回文串 是指正着读和反着读都相同的字符串。
//
// 子字符串 是指字符串中的一个连续字符序列。
//
// 示例 1：
//
// 输入： s = "a", t = "a"
//
// 输出： 2
//
// 解释：
//
// 从 s 中选择 "a"，从 t 中选择 "a"，拼接得到 "aa"，这是一个长度为 2 的回文串。
//
// 示例 2：
//
// 输入： s = "abc", t = "def"
//
// 输出： 1
//
// 解释：
//
// 由于两个字符串的所有字符都不同，最长的回文串只能是任意一个单独的字符，因此答案是 1。
//
// 示例 3：
//
// 输入： s = "b", t = "aaaa"
//
// 输出： 4
//
// 解释：
//
// 可以选择 "aaaa" 作为回文串，其长度为 4。
//
// 示例 4：
//
// 输入： s = "abcde", t = "ecdba"
//
// 输出： 5
//
// 解释：
//
// 从 s 中选择 "abc"，从 t 中选择 "ba"，拼接得到 "abcba"，这是一个长度为 5 的回文串。
//
// 提示：
//
// - 1 <= s.length, t.length <= 30
//
// - s 和 t 仅由小写英文字母组成。
//
// 【算法思路】
// 将字符串 t 反转后，原问题中 「s 的某子串与 t 的某子串首尾对称匹配」 等价于 「s 与反转后的 t 存在相同的公共子串」。
// 先通过中心扩展法分别预处理 g1[i]（s 中以下标 i 开头的最长回文子串长度）和 g2[j]（反转 t 中以下标 j 开头的最长回文子串长度），并以两数组最大值初始化 ans（覆盖仅选单个字符串的情况）。
// 再用 DP 计算 f[i][j]（s 以 i-1 结尾、反转 t 以 j-1 结尾的最长公共后缀长度）：当 s[i-1] == t[j-1] 时 f[i][j] = f[i-1][j-1] + 1，此时两端对称部分总长为 2 * f[i][j]，中间还可在 s[i..] 或 t[j..] 紧接一个回文核（长度 g1[i] 或 g2[j]），据此更新 ans。
// 【图示推演】
// 以 s = 「abcde」, t = 「ecdba」 为例：
//   1. 反转 t 得 t_rev = 「abdce」
//   2. 预处理 g1 = [1,1,1,1,1], g2 = [1,1,1,1,1]
//   3. DP 求公共子串：s[0..1]=「ab」 与 t_rev[0..1]=「ab」 匹配 -> f[2][2] = 2
//      在 s[2] 接回文核 g1[2]=1（「c」） -> 拼出 「ab」 + 「c」 + 「ba」 = 「abcba」，总长 2*2 + 1 = 5。
// 【复杂度分析】
// 时间复杂度：O(m^2 + n^2 + m * n)，中心扩展预处理耗时 O(m^2 + n^2)，二维 DP 耗时 O(m * n)。
// 空间复杂度：O(m * n)，用于存储二维 DP 数组 f 及预处理数组 g1、g2。
// ============================================================================
// clang-format on

class Solution {
    public int longestPalindrome(String S, String T) {
        char[] s = S.toCharArray();
        // 反转 T，使对称子串匹配转化为公共子串匹配
        char[] t = new StringBuilder(T).reverse().toString().toCharArray();
        int m = s.length, n = t.length;
        // 中心扩展法预处理每个位置起始的最长回文子串长度 g1、g2
        int[] g1 = calc(s), g2 = calc(t);
        int ans = Math.max(Arrays.stream(g1).max().getAsInt(), Arrays.stream(g2).max().getAsInt());
        int[][] f = new int[m + 1][n + 1];
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                if (s[i - 1] == t[j - 1]) {
                    f[i][j] = f[i - 1][j - 1] + 1;
                    // 对称部分 2*f[i][j] 拼接 s[i] 或 t[j] 处的回文核更新最优解
                    ans = Math.max(ans, f[i][j] * 2 + (i < m ? g1[i] : 0));
                    ans = Math.max(ans, f[i][j] * 2 + (j < n ? g2[j] : 0));
                }
            }
        }
        return ans;
    }

    private void expand(char[] s, int[] g, int l, int r) {
        while (l >= 0 && r < s.length && s[l] == s[r]) {
            g[l] = Math.max(g[l], r - l + 1);
            --l;
            ++r;
        }
    }

    private int[] calc(char[] s) {
        int n = s.length;
        int[] g = new int[n];
        for (int i = 0; i < n; ++i) {
            expand(s, g, i, i);
            expand(s, g, i, i + 1);
        }
        return g;
    }
}