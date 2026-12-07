// clang-format off
// ============================================================================
// 2746. 字符串连接删减字母 - 方法二：动态规划
// 【题目描述】
// 给你一个下标从 0 开始的数组 words ，它包含 n 个字符串。
//
// 定义 连接 操作 join(x, y) 表示将字符串 x 和 y 连在一起，得到 xy 。如果 x 的最后一个字符与 y 的第一个字符相等，连接后两个字符中的一个会被 删除 。
//
// 比方说 join("ab", "ba") = "aba" ， join("ab", "cde") = "abcde" 。
//
// 你需要执行 n - 1 次 连接 操作。令 str_0 = words[0] ，从 i = 1 直到 i = n - 1 ，对于第 i 个操作，你可以执行以下操作之一：
//
// - 令 str_i = join(str_i - 1, words[i])
//
// - 令 str_i = join(words[i], str_i - 1)
//
// 你的任务是使 str_n - 1 的长度 最小 。
//
// 请你返回一个整数，表示 str_n - 1 的最小长度。
//
// 示例 1：
//
// 输入：words = ["aa","ab","bc"]
// 输出：4
// 解释：这个例子中，我们按以下顺序执行连接操作，得到 str_2 的最小长度：
// str_0 = "aa"
// str_1 = join(str_0, "ab") = "aab"
// str_2 = join(str_1, "bc") = "aabc"
// str_2 的最小长度为 4 。
//
// 示例 2：
//
// 输入：words = ["ab","b"]
// 输出：2
// 解释：这个例子中，str_0 = "ab"，可以得到两个不同的 str_1：
// join(str_0, "b") = "ab" 或者 join("b", str_0) = "bab" 。
// 第一个字符串 "ab" 的长度最短，所以答案为 2 。
//
// 示例 3：
//
// 输入：words = ["aaa","c","aba"]
// 输出：6
// 解释：这个例子中，我们按以下顺序执行连接操作，得到 str_2 的最小长度：
// str_0 = "aaa"
// str_1 = join(str_0, "c") = "aaac"
// str_2 = join("aba", str_1) = "abaaac"
// str_2 的最小长度为 6 。
//
// 提示：
//
// - 1 <= words.length <= 1000
//
// - 1 <= words[i].length <= 50
//
// - words[i] 中只包含小写英文字母。
//
// 【算法思路】
// 1. 将记忆化搜索改写为自底向上的三维 DP：f[i][a][b] 表示从 words[i] 开始、当前首尾为 (a, b) 时还需增加的最小长度。
// 2. 边界条件 f[n][a][b] = 0，按 i 从 n-1 递减到 1 枚举全部 26*26 种首尾组合。
// 3. 分别计算将 words[i] 接在右端与左端的代价，取最小值加上 |words[i]| 更新 f[i][a][b]。
// 【图示推演】
// 例: words = [「aa」, 「ab」, 「bc」], n=3
// 边界 f[3][*][*] = 0
// i=2 (「bc」, c='b', d='c'): f[2][a]['b'] = 2 + min(0-1, 0-(c==a)) = 1
// i=1 (「ab」, c='a', d='b'): f[1]['a']['a'] = 2 + min(f[2]['a']['b']-1, f[2]['a']['a']-0) = 2
// 答案 = len(「aa」) + f[1]['a']['a'] = 2 + 2 = 4
// 【复杂度分析】
// 时间复杂度：O(n * 26^2)；空间复杂度：O(n * 26^2)，其中 n 为单词个数。
// ============================================================================
// clang-format on

class Solution {
    public int minimizeConcatenatedLength(String[] words) {
        int n = words.length;
        int[][][] f = new int[n + 1][26][26];
        // 从最后一个单词倒推至第 1 个单词
        for (int i = n - 1; i > 0; --i) {
            String s = words[i];
            int m = s.length();
            int c = s.charAt(0) - 'a';
            int d = s.charAt(m - 1) - 'a';
            for (int a = 0; a < 26; ++a) {
                for (int b = 0; b < 26; ++b) {
                    // 将 s 接到右侧：新尾为 d，若 c == b 则抵消 1 个字符
                    int x = f[i + 1][a][d] - (c == b ? 1 : 0);
                    // 将 s 接到左侧：新首为 c，若 d == a 则抵消 1 个字符
                    int y = f[i + 1][c][b] - (d == a ? 1 : 0);
                    // 状态转移：取两种接法较小值并加上当前单词长度
                    f[i][a][b] = m + Math.min(x, y);
                }
            }
        }
        int a = words[0].charAt(0) - 'a';
        int b = words[0].charAt(words[0].length() - 1) - 'a';
        return words[0].length() + f[1][a][b];
    }
}
