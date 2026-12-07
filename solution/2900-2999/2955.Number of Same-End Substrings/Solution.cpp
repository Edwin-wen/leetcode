// clang-format off
// ============================================================================
// 2955. 同端子串的数量 - 方法一：前缀和 + 枚举
//
// 【题目描述】
// 给定一个 下标从0开始 的字符串 s，以及一个二维整数数组 queries，其中 queries[i] = [l_i, r_i] 表示 s 中从索引 l_i 开始到索引 r_i 结束的子串（包括两端），即 s[l_i..r_i]。
//
// 返回一个数组 ans，其中 ans[i] 是 queries[i] 的 同端 子串的数量。
//
// 如果一个 下标从0开始 且长度为 n 的字符串 t 两端的字符相同，即 t[0] == t[n - 1]，则该字符串被称为 同端。
//
// 子串 是一个字符串中连续的非空字符序列。
//
// 示例 1：
//
// 输入：s = "abcaab", queries = [[0,0],[1,4],[2,5],[0,5]]
// 输出：[1,5,5,10]
// 解释：每个查询的同端子串如下：
// 第一个查询：s[0..0] 是 "a"，有 1 个同端子串："a"。
// 第二个查询：s[1..4] 是 "bcaa"，有 5 个同端子串："bcaa", "bcaa", "bcaa", "bcaa", "bcaa"。
// 第三个查询：s[2..5] 是 "caab"，有 5 个同端子串："caab", "caab", "caab", "caab", "caab"。
// 第四个查询：s[0..5] 是 "abcaab"，有 10 个同端子串："abcaab", "abcaab", "abcaab", "abcaab", "abcaab", "abcaab", "abcaab", "abcaab", "abcaab", "abcaab"。
//
// 示例 2：
//
// 输入：s = "abcd", queries = [[0,3]]
// 输出：[4]
// 解释：唯一的查询是 s[0..3]，它有 4 个同端子串："abcd", "abcd", "abcd", "abcd"。
//
// 提示：
//
// - 2 <= s.length <= 3 * 10^4
//
// - s 仅包含小写英文字母。
//
// - 1 <= queries.length <= 3 * 10^4
//
// - queries[i] = [l_i, r_i]
//
// - 0 <= l_i <= r_i < s.length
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