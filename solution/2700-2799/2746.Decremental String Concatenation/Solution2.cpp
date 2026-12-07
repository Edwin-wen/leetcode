// clang-format off
// ============================================================================
// 2746. 字符串连接删减字母 - 方法二：动态规划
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
public:
    int minimizeConcatenatedLength(vector<string>& words) {
        int n = words.size();
        vector<vector<vector<int>>> f(n + 1, vector<vector<int>>(26, vector<int>(26)));
        // 从最后一个单词倒推至第 1 个单词
        for (int i = n - 1; i > 0; --i) {
            auto& s = words[i];
            int m = s.size();
            int c = s[0] - 'a';
            int d = s[m - 1] - 'a';
            for (int a = 0; a < 26; ++a) {
                for (int b = 0; b < 26; ++b) {
                    // 将 s 接到右侧：新尾为 d，若 c == b 则抵消 1 个字符
                    int x = f[i + 1][a][d] - (c == b);
                    // 将 s 接到左侧：新首为 c，若 d == a 则抵消 1 个字符
                    int y = f[i + 1][c][b] - (d == a);
                    // 状态转移：取两种接法较小值并加上当前单词长度
                    f[i][a][b] = m + min(x, y);
                }
            }
        }
        int a = words[0].front() - 'a';
        int b = words[0].back() - 'a';
        return words[0].size() + f[1][a][b];
    }
};
