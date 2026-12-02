// clang-format off
// ============================================================================
// 1177. 构建回文串检测 - 方法一：前缀和
// 【算法思路】
// 子串可任意重排，因此能否在至多 k 次替换后变为回文串，只取决于子串中出现奇数次的字母种数 x：每次替换可将两个奇数频次字母配对消去，故最少需要 ⌊x / 2⌋ 次替换。
// 预处理 26 维前缀和数组 ss，其中 ss[i][j] 表示前 i 个字符中字母 j 的出现次数；对每次查询 [l, r, k]，统计区间内奇数频次字母个数 x，判断 ⌊x / 2⌋ ≤ k。
// 【图示推演】
// 以 s = 「abcda」, query = [0, 3, 1]（子串 「abcd」）为例：
//   各字母频次: a:1, b:1, c:1, d:1 -> 奇数频次字母数 x = 4
//   最少替换次数 = 4 // 2 = 2 > k(1) -> false
//   若 query = [0, 4, 1]（子串 「abcda」）：a:2, b:1, c:1, d:1 -> x = 3, 3 // 2 = 1 ≤ 1 -> true。
// 【复杂度分析】
// 时间复杂度：O((n + m) * C)，n 为串长，m 为查询数，C = 26；空间复杂度：O(n * C)。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<bool> canMakePaliQueries(string s, vector<vector<int>>& queries) {
        int n = s.size();
        int ss[n + 1][26];
        memset(ss, 0, sizeof(ss));
        for (int i = 1; i <= n; ++i) {
            for (int j = 0; j < 26; ++j) {
                ss[i][j] = ss[i - 1][j];
            }
            // 累加当前字符频次，构建 26 维前缀和数组
            ss[i][s[i - 1] - 'a']++;
        }
        vector<bool> ans;
        for (auto& q : queries) {
            int l = q[0], r = q[1], k = q[2];
            int x = 0;
            for (int j = 0; j < 26; ++j) {
                // 通过前缀和差分并按位与 1，统计区间内奇数频次字母数
                x += (ss[r + 1][j] - ss[l][j]) & 1;
            }
            // 每次替换可消除两个奇数频次字母，判断 x / 2 <= k
            ans.emplace_back(x / 2 <= k);
        }
        return ans;
    }
};