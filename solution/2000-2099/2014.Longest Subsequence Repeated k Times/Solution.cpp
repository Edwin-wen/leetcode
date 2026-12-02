// clang-format off
// ============================================================================
// 2014. 重复 K 次的最长子序列 - 方法一：BFS + 贪心校验
//
// 【算法思路】
// 因为 n < 8k，重复 k 次的子序列长度至多为 7，且每个组成字符在 s 中至少出现 k 次；先筛选出频次 >= k 的字符按字典序升序存入 cs。
// 从空串出发进行 BFS：每次从队首取出合法前缀 cur，依次按升序尝试在末尾追加 cs 中的字符得到 nxt，并用双指针 check(nxt, k) 判断 nxt*k 是否为 s 的子序列。
// 由于 BFS 按长度从小到大、同长度按字典序从小到大扩展，最后一个通过校验的 nxt 必然是最长且字典序最大的答案。
//
// 【图示推演】
// 以 s = 「letsleetcode」, k = 2 为例，频次 >= 2 的字符 cs = ['e', 'l', 't']：
//   长度 1 合法：e, l, t
//   长度 2 合法：et, le, lt, te
//   长度 3 合法：ete, let（最后入队，字典序更大） ==> 返回 「let」
//
// 【复杂度分析】
// 时间复杂度：O(n * Σ 合法候选串数)，其中长度不超过 7 且候选字符数不超过 7，合法状态数极少。
// 空间复杂度：O(合法候选串数)。
// ============================================================================
// clang-format on

class Solution {
public:
    string longestSubsequenceRepeatedK(string s, int k) {
        // 双指针校验 t 重复 k 次后是否为 s 的子序列
        auto check = [&](const string& t, int k) -> bool {
            int i = 0;
            for (char c : s) {
                if (c == t[i]) {
                    i++;
                    if (i == t.size()) {
                        if (--k == 0) {
                            return true;
                        }
                        i = 0;
                    }
                }
            }
            return false;
        };
        int cnt[26] = {};
        for (char c : s) {
            cnt[c - 'a']++;
        }

        vector<char> cs;
        for (char c = 'a'; c <= 'z'; ++c) {
            if (cnt[c - 'a'] >= k) {
                // 仅保留出现次数 >= k 的字符，按字典序升序排列
                cs.push_back(c);
            }
        }

        queue<string> q;
        q.push("");
        string ans;
        while (!q.empty()) {
            string cur = q.front();
            q.pop();
            for (char c : cs) {
                string nxt = cur + c;
                // BFS 按长度与字典序递增扩展，最后合法的 nxt 即为最优解
                if (check(nxt, k)) {
                    ans = nxt;
                    q.push(nxt);
                }
            }
        }
        return ans;
    }
};
