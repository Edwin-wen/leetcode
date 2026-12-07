// clang-format off
// ============================================================================
// 3298. 统计重新排列后包含另一个字符串的子字符串数目 II - 方法一：滑动窗口
// 【题目描述】
// 给你两个字符串 word1 和 word2 。
//
// 如果一个字符串 x 重新排列后，word2 是重排字符串的 前缀 ，那么我们称字符串 x 是 合法的 。
//
// 请你返回 word1 中 合法 子字符串 的数目。
//
// 注意 ，这个问题中的内存限制比其他题目要 小 ，所以你 必须 实现一个线性复杂度的解法。
//
// 示例 1：
//
// 输入：word1 = "bcca", word2 = "abc"
//
// 输出：1
//
// 解释：
//
// 唯一合法的子字符串是 "bcca" ，可以重新排列得到 "abcc" ，"abc" 是它的前缀。
//
// 示例 2：
//
// 输入：word1 = "abcabc", word2 = "abc"
//
// 输出：10
//
// 解释：
//
// 除了长度为 1 和 2 的所有子字符串都是合法的。
//
// 示例 3：
//
// 输入：word1 = "abcabc", word2 = "aaabc"
//
// 输出：0
//
// 解释：
//
// - 1 <= word1.length <= 10^6
//
// - 1 <= word2.length <= 10^4
//
// - word1 和 word2 都只包含小写英文字母。
//
// 【算法思路】
// 本题与 3297 题意相同，但 word1 长度可达 10^6 且内存限制更紧，必须使用线性时间与 O(|Σ|) 空间的滑动窗口解法。
// 维护窗口内各字符频次 win 与未达标字符种数 need：右端扩张更新 need，当 need == 0 时尽量右移左边界 l 直至窗口不再覆盖 word2，此时 [0, l-1] 任一起点到当前右端均合法，累加 ans += l。
// 【图示推演】
// word1 = 「abcabc」, word2 = 「abc」 (need=3)
// r=2 ('c'): 覆盖 -> l 缩至 1 -> ans += 1 (「abc」)
// r=3 ('a'): 覆盖 -> l 缩至 2 -> ans += 2 (「abca」,「bca」)
// r=4 ('b'): 覆盖 -> l 缩至 3 -> ans += 3; r=5 ('c'): l 缩至 4 -> ans += 4; 总计 10
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n = len(word1)，m = len(word2)。
// 空间复杂度：O(|Σ|)，|Σ| = 26。
// ============================================================================
// clang-format on

class Solution {
    public long validSubstringCount(String word1, String word2) {
        if (word1.length() < word2.length()) {
            return 0;
        }
        int[] cnt = new int[26];
        int need = 0;
        for (int i = 0; i < word2.length(); ++i) {
            // 统计 word2 中各字符频次及种数 need
            if (++cnt[word2.charAt(i) - 'a'] == 1) {
                ++need;
            }
        }
        long ans = 0;
        int[] win = new int[26];
        for (int l = 0, r = 0; r < word1.length(); ++r) {
            int c = word1.charAt(r) - 'a';
            // 右端字符刚满足需求时 need 减一
            if (++win[c] == cnt[c]) {
                --need;
            }
            // 窗口覆盖 word2 时持续右移左边界直至不满足
            while (need == 0) {
                c = word1.charAt(l) - 'a';
                if (win[c] == cnt[c]) {
                    ++need;
                }
                --win[c];
                ++l;
            }
            // 累加当前右端点贡献的合法子串数 l
            ans += l;
        }
        return ans;
    }
}
