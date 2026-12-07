// clang-format off
// ============================================================================
// 2955. 同端子串的数量 - 方法一：前缀和 + 枚举
//
// 【算法思路】
// 若某字符 c 在查询区间 [l, r] 内出现 x 次，则任选两次出现作为首尾可构成 C(x, 2) = x * (x - 1) / 2 个长度 >= 2 的同端子串，再加上每个单字符本身构成长度 1 的同端子串。
// 预处理每个字母的前缀出现次数 cnt[c][j]，查询时 O(1) 算出区间内各字母出现次数 x = cnt[c][r + 1] - cnt[c][l]。
// 单次查询答案为区间长度 (r - l + 1) 加上所有字母的 x * (x - 1) / 2 之和。
//
// 【图示推演】
// 以 s = 「abcaab」, query = [1, 4] (子串 「bcaa」) 为例：
//   区间长度 r - l + 1 = 4（单字符同端子串：b, c, a, a）
//   各字符出现次数：a -> 2, b -> 1, c -> 1
//   长度 >= 2 的同端子串：C(2, 2) = 1（子串 「aa」）
//   总计：4 + 1 = 5
//
// 【复杂度分析】
// 时间复杂度：O((n + m) * |Sigma|)，|Sigma| = 26，预处理前缀和 O(n * |Sigma|)，回答 m 次查询 O(m * |Sigma|)。
// 空间复杂度：O(n * |Sigma|)，存储 26 个字母的前缀和数组。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> sameEndSubstringCount(string s, vector<vector<int>>& queries) {
        int n = s.size();
        int cnt[26][n + 1];
        memset(cnt, 0, sizeof(cnt));
        for (int j = 1; j <= n; ++j) {
            for (int i = 0; i < 26; ++i) {
                cnt[i][j] = cnt[i][j - 1];
            }
            // 递推构建每个字母的前缀出现次数表 cnt
            cnt[s[j - 1] - 'a'][j]++;
        }
        vector<int> ans;
        for (auto& q : queries) {
            int l = q[0], r = q[1];
            // 区间内每个单字符自身均构成一个同端子串，先计入长度 r - l + 1
            ans.push_back(r - l + 1);
            for (int i = 0; i < 26; ++i) {
                // 通过前缀和差分求出字母 i 在 [l, r] 中的出现次数 x，累加 C(x, 2)
                int x = cnt[i][r + 1] - cnt[i][l];
                ans.back() += x * (x - 1) / 2;
            }
        }
        return ans;
    }
};