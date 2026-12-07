// clang-format off
// ============================================================================
// 2781. 最长合法子字符串的长度 - 方法一：哈希表 + 双指针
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