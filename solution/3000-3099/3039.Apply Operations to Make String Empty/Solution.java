// clang-format off
// ============================================================================
// 3039. 进行操作使字符串为空 - 方法一：哈希表或数组
//
// 【算法思路】
// 每轮操作都会删除每种尚存字符最早出现的那一个，因此总操作轮数等于出现次数最多字符的频次 mx。
// 在最后一轮操作之前，所有出现次数小于 mx 的字符都已被删空，而出现次数恰好等于 mx 的字符
// 都只剩下它在原串中最后一次出现的那个位置。
// 因此只需统计每个字符的出现次数 cnt 与最后出现下标 last，再按原串顺序收集满足 cnt[c] == mx 且 last[c] == i 的字符。
//
// 【图示推演】
// 以 s = 「aabcbbca」 为例：
//   频次统计：a:3, b:3, c:2 -> 最大频次 mx = 3
//   最后位置：last['a'] = 7, last['b'] = 5, last['c'] = 6
//   按原串顺序筛选（cnt == 3 且下标等于 last）：
//     i=5 ('b') -> 保留；i=7 ('a') -> 保留
// 最终返回 「ba」。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串长度，两次线性遍历即可完成。
// 空间复杂度：O(|Σ|)，其中 |Σ| = 26 为小写字母表大小。
// ============================================================================
// clang-format on

class Solution {
    public String lastNonEmptyString(String s) {
        int[] cnt = new int[26];
        int[] last = new int[26];
        int n = s.length();
        int mx = 0;
        for (int i = 0; i < n; ++i) {
            int c = s.charAt(i) - 'a';
            // 统计各字符频次并更新全局最大频次 mx
            mx = Math.max(mx, ++cnt[c]);
            // 记录各字符最后一次出现的下标
            last[c] = i;
        }
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < n; ++i) {
            int c = s.charAt(i) - 'a';
            // 按原串顺序保留频次为 mx 且处于最后出现位置的字符
            if (cnt[c] == mx && last[c] == i) {
                ans.append(s.charAt(i));
            }
        }
        return ans.toString();
    }
}