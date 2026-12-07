// clang-format off
// ============================================================================
// 2746. 字符串连接删减字母 - 方法一：记忆化搜索
// 【算法思路】
// 1. 每次拼接只需关心已构造字符串的首字符 a 与尾字符 b，与中间字符无关。
// 2. 定义 dfs(i, a, b) 表示从 words[i] 开始向后拼接，当前串首尾为 (a, b) 时还需增加的最小长度。
// 3. 对 words[i] 有两种接法：接在右端（若首字符等于 b 则减 1，新尾为末字符）或接在左端（若末字符等于 a 则减 1，新首为首字符），取较小值并记忆化。
// 【图示推演】
// 例: words = [「aa」, 「ab」, 「bc」]
// 初始 str0 = 「aa」(len=2, a='a', b='a')
// i=1 (「ab」): 接右 -> 「aab」(-1, 新首尾 a,b) | 接左 -> 「aba」(-1, 新首尾 a,a)
// i=2 (「bc」): 从(a,b)接右 -> 「aabc」(-1, 增1) => 总长 = 2 + 1 + 1 = 4
// 【复杂度分析】
// 时间复杂度：O(n * 26^2)；空间复杂度：O(n * 26^2)，其中 n 为单词个数。
// ============================================================================
// clang-format on

class Solution {
public:
    int minimizeConcatenatedLength(vector<string>& words) {
        int n = words.size();
        int f[n][26][26];
        memset(f, 0, sizeof(f));
        function<int(int, int, int)> dfs = [&](int i, int a, int b) {
            if (i >= n) {
                return 0;
            }
            // 记忆化命中，直接返回已计算的最小增量
            if (f[i][a][b]) {
                return f[i][a][b];
            }
            auto s = words[i];
            int m = s.size();
            // 将 words[i] 接到当前串右侧，首尾相接相同则少计 1 个字符
            int x = dfs(i + 1, a, s[m - 1] - 'a') - (s[0] - 'a' == b);
            // 将 words[i] 接到当前串左侧，尾首相接相同则少计 1 个字符
            int y = dfs(i + 1, s[0] - 'a', b) - (s[m - 1] - 'a' == a);
            // 记录并返回两种接法的最小增量
            return f[i][a][b] = m + min(x, y);
        };
        return words[0].size() + dfs(1, words[0].front() - 'a', words[0].back() - 'a');
    }
};
