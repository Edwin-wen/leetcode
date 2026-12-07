// clang-format off
// ============================================================================
// 2781. 最长合法子字符串的长度 - 方法一：哈希表 + 双指针
// 【题目描述】
// 给你一个字符串 word 和一个字符串数组 forbidden 。
//
// 如果一个字符串不包含 forbidden 中的任何字符串，我们称这个字符串是 合法 的。
//
// 请你返回字符串 word 的一个 最长合法子字符串 的长度。
//
// 子字符串 指的是一个字符串中一段连续的字符，它可以为空。
//
// 示例 1：
//
// 输入：word = "cbaaaabc", forbidden = ["aaa","cb"]
// 输出：4
// 解释：总共有 11 个合法子字符串："c", "b", "a", "ba", "aa", "bc", "baa", "aab", "ab", "abc" 和 "aabc"。最长合法子字符串的长度为 4 。
// 其他子字符串都要么包含 "aaa" ，要么包含 "cb" 。
//
// 示例 2：
//
// 输入：word = "leetcode", forbidden = ["de","le","e"]
// 输出：4
// 解释：总共有 11 个合法子字符串："l" ，"t" ，"c" ，"o" ，"d" ，"tc" ，"co" ，"od" ，"tco" ，"cod" 和 "tcod" 。最长合法子字符串的长度为 4 。
// 所有其他子字符串都至少包含 "de" ，"le" 和 "e" 之一。
//
// 提示：
//
// - 1 <= word.length <= 10^5
//
// - word 只包含小写英文字母。
//
// - 1 <= forbidden.length <= 10^5
//
// - 1 <= forbidden[i].length <= 10
//
// - forbidden[i] 只包含小写英文字母。
//
// 【算法思路】
// 1. 将所有禁用串存入哈希集合 s；由于题目限制 forbidden[i].length <= 10，以右端点 j 结尾的潜在禁用后缀至多只需检查长度 1..10。
// 2. 维护滑动窗口 [i, j]：每当右移 j 时，倒序枚举 k 从 j 到 max(j - 10, i - 1) + 1，若 word[k..j] 在 s 中，则将左边界收缩至 i = k + 1 并立即跳出。
// 3. 每次更新最大合法窗口长度 ans = max(ans, j - i + 1)。
// 【图示推演】
// 例: word = 「cbaaaabc」, forbidden = [「aaa」, 「cb」]
// j=1 ('b'): 子串 「cb」 命中禁用 -> 左边界 i 收缩至 1
// j=4 ('a'): 子串 「aaa」 (k=2..4) 命中禁用 -> i 收缩至 3
// j=5 ('a'): 子串 「aaa」 (k=3..5) 命中禁用 -> i 收缩至 4
// j=7 ('c'): 窗口 [4..7] = 「aabc」 合法 -> 最大长度 ans = 4
// 【复杂度分析】
// 时间复杂度：O(n * L^2 + M)，L <= 10 为禁用串最大长度，M 为 forbidden 总长度；空间复杂度：O(M)。
// ============================================================================
// clang-format on

class Solution {
public:
    int longestValidSubstring(string word, vector<string>& forbidden) {
        unordered_set<string> s(forbidden.begin(), forbidden.end());
        int ans = 0, n = word.size();
        for (int i = 0, j = 0; j < n; ++j) {
            // 禁用串长度不超过 10，只需倒序检查以 j 结尾、长度至多 10 的后缀
            for (int k = j; k > max(j - 10, i - 1); --k) {
                // 一旦命中禁用子串，将左边界收缩至 k + 1 以排除该禁用串
                if (s.count(word.substr(k, j - k + 1))) {
                    i = k + 1;
                    break;
                }
            }
            // 更新当前合法窗口的最大长度
            ans = max(ans, j - i + 1);
        }
        return ans;
    }
};