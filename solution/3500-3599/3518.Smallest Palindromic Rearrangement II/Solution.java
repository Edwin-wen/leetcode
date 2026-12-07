// clang-format off
// ============================================================================
// 3518. 最小回文排列 II - 方法一：组合计数 + 逐位试填
// 【题目描述】
// 给你一个 回文 字符串 s 和一个整数 k。
//
// 返回 s 的按字典序排列的 第 k 小 回文排列。如果不存在 k 个不同的回文排列，则返回空字符串。
//
// 注意： 产生相同回文字符串的不同重排视为相同，仅计为一次。
//
// 如果一个字符串从前往后和从后往前读都相同，那么这个字符串是一个 回文 字符串。
//
// 排列 是字符串中所有字符的重排。
//
// 如果字符串 a 按字典序小于字符串 b，则表示在第一个不同的位置，a 中的字符比 b 中的对应字符在字母表中更靠前。
//
// 如果在前 min(a.length, b.length) 个字符中没有区别，则较短的字符串按字典序更小。
//
// 示例 1：
//
// 输入： s = "abba", k = 2
//
// 输出： "baab"
//
// 解释：
//
// - "abba" 的两个不同的回文排列是 "abba" 和 "baab"。
//
// - 按字典序，"abba" 位于 "baab" 之前。由于 k = 2，输出为 "baab"。
//
// 示例 2：
//
// 输入： s = "aa", k = 2
//
// 输出： ""
//
// 解释：
//
// - 仅有一个回文排列："aa"。
//
// - 由于 k = 2 超过了可能的排列数，输出为空字符串。
//
// 示例 3：
//
// 输入： s = "bacab", k = 1
//
// 输出： "abcba"
//
// 解释：
//
// - "bacab" 的两个不同的回文排列是 "abcba" 和 "bacab"。
//
// - 按字典序，"abcba" 位于 "bacab" 之前。由于 k = 1，输出为 "abcba"。
//
// 提示：
//
// - 1 <= s.length <= 10^4
//
// - s 由小写英文字母组成。
//
// - 保证 s 是回文字符串。
//
// - 1 <= k <= 10^6
//
// 【算法思路】
// 回文串由前半部分多重集唯一决定，因此求第 k 小不同回文排列等价于求前半部分字符多重集的第 k 小不同排列。
// 统计各字符频次并取半得到 half，若奇数频次字符超过 1 个或总排列数小于 k 则无解返回空串。
// 从左到右逐位试填 'a'..'z'：假设当前位选字母 i，计算剩余字符的多重集排列数 suffix（超过 k 上限 10^6+1 时截断防溢出）；若 suffix >= rank 则确定选 i，否则令 rank -= suffix 并尝试下一个字母。最后补上中心字符并镜像右半部分。
// 【图示推演】
// 以 s = 「abba」, k = 2 为例：half = {'a':1, 'b':1}，halfLen = 2，rank = 2：
// 1. 第 0 位试填 'a'：剩余 {'b':1}，suffix = 1 < rank(2) -> 跳过 'a'，rank = 2 - 1 = 1
// 2. 第 0 位试填 'b'：剩余 {'a':1}，suffix = 1 >= rank(1) -> 确定第 0 位为 'b'
// 3. 第 1 位试填 'a'：剩余空集，suffix = 1 >= rank(1) -> 确定第 1 位为 'a'
// 4. 镜像右半部分：「ba」 -> 「baab」
// 【复杂度分析】
// 时间复杂度：O(n * |Σ|^2)，其中 n 为字符串长度，|Σ| = 26，由于组合数在达到 k 上限时立即截断，单次计数极快。
// 空间复杂度：O(n + |Σ|)，用于存储结果串与频次数组。
// ============================================================================
// clang-format on

class Solution {
    private static final int LIMIT = 1_000_001;

    public String smallestPalindrome(String s, int k) {
        int[] freq = new int[26];
        int n = s.length();
        for (int i = 0; i < n; ++i) {
            ++freq[s.charAt(i) - 'a'];
        }
        int odd = 0;
        int mid = 26;
        for (int i = 0; i < 26; ++i) {
            if ((freq[i] & 1) == 1) {
                ++odd;
                mid = i;
            }
        }
        if (odd > 1) {
            return "";
        }
        int[] half = new int[26];
        int halfLen = 0;
        for (int i = 0; i < 26; ++i) {
            half[i] = freq[i] / 2;
            halfLen += half[i];
        }
        // 若所有不同回文排列总数小于 k，直接返回空字符串
        if (k > countPermutations(half)) {
            return "";
        }
        char[] pal = new char[n];
        int rank = k;
        int pos = 0;
        for (int t = 0; t < halfLen; ++t) {
            for (int i = 0; i < 26; ++i) {
                if (half[i] == 0) {
                    continue;
                }
                --half[i];
                // 试填字符 i 后计算剩余字符的后缀排列数
                int suffix = countPermutations(half);
                // 后缀排列数覆盖当前名次 rank，选定该字符进入下一位
                if (suffix >= rank) {
                    pal[pos++] = (char) ('a' + i);
                    break;
                }
                // 否则扣除该分支排列数并回溯，尝试下一个更大字母
                rank -= suffix;
                ++half[i];
            }
        }
        if (mid < 26) {
            pal[halfLen] = (char) ('a' + mid);
        }
        for (int i = 0; i < halfLen; ++i) {
            pal[n - 1 - i] = pal[i];
        }
        return new String(pal);
    }

    // 通过组合数累乘计算多重集排列数，超过 LIMIT 提前截断
    private int countPermutations(int[] counts) {
        int remaining = 0;
        for (int c : counts) {
            remaining += c;
        }
        long perms = 1;
        for (int count : counts) {
            if (count == 0) {
                continue;
            }
            int selected = Math.min(count, remaining - count);
            long combos = 1;
            for (int step = 1; step <= selected; ++step) {
                combos = combos * (remaining - step + 1) / step;
                if (combos >= LIMIT) {
                    combos = LIMIT;
                    break;
                }
            }
            perms *= combos;
            if (perms >= LIMIT) {
                return LIMIT;
            }
            remaining -= count;
        }
        return (int) perms;
    }
}
