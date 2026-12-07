// clang-format off
// ============================================================================
// 3297. 统计重新排列后包含另一个字符串的子字符串数目 I - 方法一：滑动窗口
// 【算法思路】
// 子串重排后以 word2 为前缀，等价于子串中每种字符的出现次数均不少于 word2 中对应字符的出现次数。
// 使用滑动窗口维护窗口内各字符频次 win 及尚未达标的字符种数 need：右端扩张使某字符刚达标时 need 减一；当 need == 0 时不断右移左指针 l 直至窗口不再覆盖，此时所有以 [0, l-1] 为起点、当前右端为终点的共 l 个子串均合法，累加 ans += l。
// 【图示推演】
// word1 = 「bcca」, word2 = 「abc」 (cnt={a:1, b:1, c:1}, need=3)
// r=0 ('b'): win={b:1}, need=2 -> ans += 0
// r=1 ('c'): win={b:1,c:1}, need=1 -> ans += 0
// r=2 ('c'): win={b:1,c:2}, need=1 -> ans += 0
// r=3 ('a'): win={a:1,b:1,c:2}, need=0 -> 缩左端 l=0('b') 后 need=1, l=1 -> ans += 1
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n = len(word1)，m = len(word2)，左右指针各遍历 word1 一次。
// 空间复杂度：O(|Σ|)，|Σ| = 26 为小写字母表大小。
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
            // 记录 word2 各字符需求次数及字符种数 need
            if (++cnt[word2.charAt(i) - 'a'] == 1) {
                ++need;
            }
        }
        long ans = 0;
        int[] win = new int[26];
        for (int l = 0, r = 0; r < word1.length(); ++r) {
            int c = word1.charAt(r) - 'a';
            // 右端字符恰好满足需求时减少 need
            if (++win[c] == cnt[c]) {
                --need;
            }
            // 当窗口覆盖 word2 时收缩左边界直至恰好失效
            while (need == 0) {
                c = word1.charAt(l) - 'a';
                if (win[c] == cnt[c]) {
                    ++need;
                }
                --win[c];
                ++l;
            }
            // 所有左端点在 [0, l-1] 范围内的子串均合法，累加 l
            ans += l;
        }
        return ans;
    }
}
