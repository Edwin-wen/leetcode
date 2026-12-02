// clang-format off
// ============================================================================
// 2131. 连接两字母单词得到的最长回文串 - 方法一：贪心 + 哈希表
// 【算法思路】
// 用哈希表 cnt 统计每个两字母单词的出现次数，再分类贪心计算可拼接的最长回文长度：
// 1）若单词两字母相同（如 aa）：可成对放置 (v / 2) * 2 个，每个贡献 2 字符；若 v 为奇数，则可留一个作为回文中心（全局至多放一个中心）。2）若两字母不同（如 ab）：与反串 ba 可配对 min(cnt[ab], cnt[ba]) 对，遍历到 ab 与 ba 时各累加 min * 2，总计恰好为 min * 4。
// 【图示推演】
// 以 words = [「lc」, 「cl」, 「gg」] 为例：
//   cnt = {「lc」: 1, 「cl」: 1, 「gg」: 1}
//   「lc」 与 「cl」 各累加 min(1, 1) * 2 = 2，合计 4
//   「gg」 频次为奇数，标记中心可用 x = 1 -> 最终 ans = 4 + 2 = 6
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为单词数组 words 的长度。
// ============================================================================
// clang-format on

class Solution {
    public int longestPalindrome(String[] words) {
        Map<String, Integer> cnt = new HashMap<>();
        for (var w : words) {
            // 统计每个两字母单词的出现次数
            cnt.merge(w, 1, Integer::sum);
        }
        int ans = 0, x = 0;
        for (var e : cnt.entrySet()) {
            var k = e.getKey();
            var rk = new StringBuilder(k).reverse().toString();
            int v = e.getValue();
            if (k.charAt(0) == k.charAt(1)) {
                x += v & 1;
                // 相同字母单词成对放两侧，奇数余量记录到 x 备选作中心
                ans += v / 2 * 2 * 2;
            } else {
                // 不同字母单词与反串配对，两侧各访问一次各加 min * 2
                ans += Math.min(v, cnt.getOrDefault(rk, 0)) * 2;
            }
        }
        ans += x > 0 ? 2 : 0;
        return ans;
    }
}