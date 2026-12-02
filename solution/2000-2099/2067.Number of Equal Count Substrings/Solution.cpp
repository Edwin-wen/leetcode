// clang-format off
// ============================================================================
// 2067. 等计数子串的数量 - 方法一：枚举 + 滑动窗口
// 【算法思路】
// 等计数子串中每种出现的字母恰好出现 count 次，且字符集仅含 26 个小写字母。
// 因此可以枚举子串中不同字母的种类数 i ∈ [1, 26]，此时合法子串的长度固定为 k = i * count。
// 对每个固定长度 k 在字符串 s 上维护滑动窗口，并用 cnt 记录各字母频次、t 记录频次恰为 count 的字母种类数；
// 字符进出窗口时同步更新 cnt 与 t，当 i == t 时说明当前窗口内恰好有 i 种字母且每种均出现 count 次，答案加一。
// 【图示推演】
// 示例: s = 「aaabcbbcc」, count = 3, n = 9
// i = 1, k = 3: 窗口 [0..2]=「aaa」 -> cnt[a]=3, t=1 == i -> ans=1
// i = 2, k = 6: 窗口 [3..8]=「bcbbcc」 -> cnt[b]=3, cnt[c]=3, t=2 == i -> ans=2
// i = 3, k = 9: 窗口 [0..8]=「aaabcbbcc」 -> cnt[a]=cnt[b]=cnt[c]=3, t=3 == i -> ans=3
// 最终返回 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n * C)，其中 n 为字符串 s 的长度，C = 26 为字符集大小。
// 空间复杂度：O(C)，仅需大小为 26 的计数数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int equalCountSubstrings(string s, int count) {
        int ans = 0;
        int n = s.size();
        int cnt[26];
        // 枚举子串中不同字母的种类数 i，窗口长度 k = i * count 不超过 n
        for (int i = 1; i < 27 && i * count <= n; ++i) {
            int k = i * count;
            memset(cnt, 0, sizeof(cnt));
            int t = 0;
            for (int j = 0; j < n; ++j) {
                int a = s[j] - 'a';
                // 右端点字符进入窗口，频次达到 count 时 t 加一，超过 count 时 t 减一
                t += ++cnt[a] == count;
                t -= cnt[a] == count + 1;
                // 窗口长度超过 k 时，移除左端点 s[j - k] 并维护频次恰为 count 的种类数 t
                if (j >= k) {
                    int b = s[j - k] - 'a';
                    t += --cnt[b] == count;
                    t -= cnt[b] == count - 1;
                }
                // 当频次恰为 count 的字母种类数等于 i 时，当前窗口为等计数子串
                ans += i == t;
            }
        }
        return ans;
    }
};