// clang-format off
// ============================================================================
// 2131. 连接两字母单词得到的最长回文串 - 方法一：贪心 + 哈希表
// 【题目描述】
// 给你一个字符串数组 words 。words 中每个元素都是一个包含 两个 小写英文字母的单词。
//
// 请你从 words 中选择一些元素并按 任意顺序 连接它们，并得到一个 尽可能长的回文串 。每个元素 至多 只能使用一次。
//
// 请你返回你能得到的最长回文串的 长度 。如果没办法得到任何一个回文串，请你返回 0 。
//
// 回文串 指的是从前往后和从后往前读一样的字符串。
//
// 示例 1：
//
// 输入：words = ["lc","cl","gg"]
// 输出：6
// 解释：一个最长的回文串为 "lc" + "gg" + "cl" = "lcggcl" ，长度为 6 。
// "clgglc" 是另一个可以得到的最长回文串。
//
// 示例 2：
//
// 输入：words = ["ab","ty","yt","lc","cl","ab"]
// 输出：8
// 解释：最长回文串是 "ty" + "lc" + "cl" + "yt" = "tylcclyt" ，长度为 8 。
// "lcyttycl" 是另一个可以得到的最长回文串。
//
// 示例 3：
//
// 输入：words = ["cc","ll","xx"]
// 输出：2
// 解释：最长回文串是 "cc" ，长度为 2 。
// "ll" 是另一个可以得到的最长回文串。"xx" 也是。
//
// 提示：
//
// - 1 <= words.length <= 10^5
//
// - words[i].length == 2
//
// - words[i] 仅包含小写英文字母。
//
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