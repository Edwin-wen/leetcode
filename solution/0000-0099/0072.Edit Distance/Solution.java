// clang-format off
// ============================================================================
// 72. 编辑距离 - 方法一：动态规划
//
// 【题目描述】
// 给你两个单词 word1 和 word2， 请返回将 word1 转换成 word2 所使用的最少操作数 。
//
// 你可以对一个单词进行如下三种操作：
//
// - 插入一个字符
//
// - 删除一个字符
//
// - 替换一个字符
//
// 示例 1：
//
// 输入：word1 = "horse", word2 = "ros"
// 输出：3
// 解释：
// horse -> rorse (将 'h' 替换为 'r')
// rorse -> rose (删除 'r')
// rose -> ros (删除 'e')
//
// 示例 2：
//
// 输入：word1 = "intention", word2 = "execution"
// 输出：5
// 解释：
// intention -> inention (删除 't')
// inention -> enention (将 'i' 替换为 'e')
// enention -> exention (将 'n' 替换为 'x')
// exention -> exection (将 'n' 替换为 'c')
// exection -> execution (插入 'u')
//
// 提示：
//
// - 0 <= word1.length, word2.length <= 500
//
// - word1 和 word2 由小写英文字母组成
//
// 【算法思路】
// 定义 f[i][j] 表示将 word1 前 i 个字符转换成 word2 前 j 个字符所需的最少操作数。
// 边界为空串转换：f[i][0] = i（全删除），f[0][j] = j（全插入）。
// 若 word1[i - 1] == word2[j - 1]，末尾字符已匹配无需操作，f[i][j] = f[i - 1][j - 1]；
// 否则从删除 word1[i - 1]（f[i - 1][j]）、插入 word2[j - 1]（f[i][j - 1]）、替换字符（f[i - 1][j - 1]）三者中取最小代价加 1。
//
// 【图示推演】
// 以 word1 = 「horse」, word2 = 「ros」 为例，f 表（行代表 horse 前缀，列代表 ros 前缀）：
//       ''  r  o  s
//   ''   0  1  2  3
//   h    1  1  2  3
//   o    2  2  1  2
//   r    3  2  2  2
//   s    4  3  3  2
//   e    5  4  4  3  => 最小编辑距离 f[5][3] = 3
//
// 【复杂度分析】
// 时间复杂度：O(mn)，m、n 分别为两单词长度；空间复杂度：O(mn)，用于维护二维 DP 表。
// ============================================================================
// clang-format on

class Solution {
    public int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] f = new int[m + 1][n + 1];
        // 初始化第 0 行：空串到长度为 j 的前缀需要 j 次插入
        for (int j = 1; j <= n; ++j) {
            f[0][j] = j;
        }
        for (int i = 1; i <= m; ++i) {
            // 初始化第 0 列：长度为 i 的前缀到空串需要 i 次删除
            f[i][0] = i;
            for (int j = 1; j <= n; ++j) {
                // 字符相等时不需要操作，转移自 f[i-1][j-1]
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    // 字符不等时从删除、插入、替换中选取最小代价加 1
                    f[i][j] = Math.min(f[i - 1][j], Math.min(f[i][j - 1], f[i - 1][j - 1])) + 1;
                }
            }
        }
        return f[m][n];
    }
}