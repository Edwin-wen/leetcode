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
    public int equalCountSubstrings(String s, int count) {
        int ans = 0;
        int[] cnt = new int[26];
        int n = s.length();
        // 枚举不同字母的种类数 i，确定固定窗口大小 k = i * count
        for (int i = 1; i < 27 && i * count <= n; ++i) {
            int k = i * count;
            Arrays.fill(cnt, 0);
            int t = 0;
            for (int j = 0; j < n; ++j) {
                int a = s.charAt(j) - 'a';
                // 右端点字符入窗并更新频次恰为 count 的字母种数 t
                ++cnt[a];
                t += cnt[a] == count ? 1 : 0;
                t -= cnt[a] == count + 1 ? 1 : 0;
                // 窗口长度超过 k 时，左端点字符出窗并调整 t
                if (j - k >= 0) {
                    int b = s.charAt(j - k) - 'a';
                    --cnt[b];
                    t += cnt[b] == count ? 1 : 0;
                    t -= cnt[b] == count - 1 ? 1 : 0;
                }
                // 若 t == i，说明窗口内所有字母均恰好出现 count 次
                ans += i == t ? 1 : 0;
            }
        }
        return ans;
    }
}