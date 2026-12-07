// clang-format off
// ============================================================================
// 583. 两个字符串的删除操作 - 方法一：动态规划
//
// 【题目描述】
// 给定两个单词 word1 和 word2 ，返回使得 word1 和 word2 相同所需的最小步数。
//
// 每步 可以删除任意一个字符串中的一个字符。
//
// 示例 1：
//
// 输入: word1 = "sea", word2 = "eat"
// 输出: 2
// 解释: 第一步将 "sea" 变为 "ea" ，第二步将 "eat "变为 "ea"
//
// 示例 2:
//
// 输入：word1 = "leetcode", word2 = "etco"
// 输出：4
//
// 提示：
//
// - 1 <= word1.length, word2.length <= 500
//
// - word1 和 word2 只包含小写英文字母
//
// 【算法思路】
// 设 f[i][j] 表示使 word1 前 i 个字符与 word2 前 j 个字符相同所需的最少删除步数。
// 边界为空串与长度为 k 的前缀匹配需删 k 次；若 word1[i-1] == word2[j-1] 则无需删除直接继承 f[i-1][j-1]，
// 否则从删去 word1[i-1] 或删去 word2[j-1] 两种决策中取最小值加 1。
//
// 【图示推演】
//   word1 = 「sea」, word2 = 「eat」
//       ''  e  a  t
//   ''   0  1  2  3
//   s    1  2  3  4
//   e    2 [1] 2  3   (e==e -> f[1][1]=0+1? f[2][1]=f[1][0]=1)
//   a    3  2 [1][2]  (a==a -> f[3][2]=1, 最后 f[3][3]=min(2,1)+1=2)
//
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为 word1 和 word2 的长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int minDistance(string word1, string word2) {
        int m = word1.length(), n = word2.length();
        vector<vector<int>> f(m + 1, vector<int>(n + 1));
        // 初始化边界：空串匹配长度为 i 或 j 的前缀需删除全部字符
        for (int i = 0; i <= m; ++i) {
            f[i][0] = i;
        }
        for (int j = 0; j <= n; ++j) {
            f[0][j] = j;
        }
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                char a = word1[i - 1];
                char b = word2[j - 1];
                // 当前字符相等时无需删除，直接继承左上角状态
                if (a == b) {
                    f[i][j] = f[i - 1][j - 1];
                } else {
                    // 字符不等时择优删除 word1[i-1] 或 word2[j-1]
                    f[i][j] = min(f[i - 1][j], f[i][j - 1]) + 1;
                }
            }
        }
        return f[m][n];
    }
};
