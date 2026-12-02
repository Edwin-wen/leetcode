// clang-format off
// ============================================================================
// 1160. 拼写单词 - 方法一：计数
// 【算法思路】
// 一个单词能由 chars 拼出，当且仅当该单词中每种字母的出现次数都不超过其在 chars 中的出现次数。
// 先统计 chars 的 26 字母频次 cnt，再逐个遍历 words 中的单词并统计其字母频次 wc，若任一字母超限则跳过，否则将单词长度累加到答案。
// 【图示推演】
// 以 words = [「cat」, 「bt」, 「hat」], chars = 「atach」为例：
//   chars 频次: a:2, c:1, h:1, t:1
//   「cat」 -> a:1≤2, c:1≤1, t:1≤1 ✓ -> ans += 3
//   「bt」  -> b:1 > 0 ✗
//   「hat」 -> h:1≤1, a:1≤2, t:1≤1 ✓ -> ans += 3，总计 6。
// 【复杂度分析】
// 时间复杂度：O(L)，L 为所有字符串总长度；空间复杂度：O(C)，字符集大小 C = 26。
// ============================================================================
// clang-format on

class Solution {
    public int countCharacters(String[] words, String chars) {
        int[] cnt = new int[26];
        for (int i = 0; i < chars.length(); ++i) {
            // 统计 chars 中各字母频次
            ++cnt[chars.charAt(i) - 'a'];
        }
        int ans = 0;
        for (String w : words) {
            int[] wc = new int[26];
            boolean ok = true;
            for (int i = 0; i < w.length(); ++i) {
                int j = w.charAt(i) - 'a';
                // 某字母用量超出库存则提前终止检查
                if (++wc[j] > cnt[j]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                // 拼写成功则累加单词长度
                ans += w.length();
            }
        }
        return ans;
    }
}