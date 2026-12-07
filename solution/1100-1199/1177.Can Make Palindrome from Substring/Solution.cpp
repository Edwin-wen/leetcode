// clang-format off
// ============================================================================
// 1177. 构建回文串检测 - 方法一：前缀和
// 【题目描述】
// 给你一个字符串 s，请你对 s 的子串进行检测。
//
// 每次检测，待检子串都可以表示为 queries[i] = [left, right, k]。我们可以 重新排列 子串 s[left], ..., s[right]，并从中选择 最多 k 项替换成任何小写英文字母。
//
// 如果在上述检测过程中，子串可以变成回文形式的字符串，那么检测结果为 true，否则结果为 false。
//
// 返回答案数组 answer[]，其中 answer[i] 是第 i 个待检子串 queries[i] 的检测结果。
//
// 注意：在替换时，子串中的每个字母都必须作为 独立的 项进行计数，也就是说，如果 s[left..right] = "aaa" 且 k = 2，我们只能替换其中的两个字母。（另外，任何检测都不会修改原始字符串 s，可以认为每次检测都是独立的）
//
// 示例：
//
// 输入：s = "abcda", queries = [[3,3,0],[1,2,0],[0,3,1],[0,3,2],[0,4,1]]
// 输出：[true,false,false,true,true]
// 解释：
// queries[0] : 子串 = "d"，回文。
// queries[1] : 子串 = "bc"，不是回文。
// queries[2] : 子串 = "abcd"，只替换 1 个字符是变不成回文串的。
// queries[3] : 子串 = "abcd"，可以变成回文的 "abba"。 也可以变成 "baab"，先重新排序变成 "bacd"，然后把 "cd" 替换为 "ab"。
// queries[4] : 子串 = "abcda"，可以变成回文的 "abcba"。
//
// 提示：
//
// - 1 <= s.length, queries.length <= 10^5
//
// - 0 <= queries[i][0] <= queries[i][1] < s.length
//
// - 0 <= queries[i][2] <= s.length
//
// - s 中只有小写英文字母
//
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