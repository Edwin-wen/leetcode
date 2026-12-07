// clang-format off
// ============================================================================
// 3518. 最小回文排列 II - 方法一：组合计数 + 逐位试填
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
public:
    string smallestPalindrome(string s, int k) {
        int freq[26]{};
        int n = s.size();
        for (char c : s) {
            ++freq[c - 'a'];
        }
        int odd = 0, mid = 26;
        for (int i = 0; i < 26; ++i) {
            if (freq[i] & 1) {
                ++odd;
                mid = i;
            }
        }
        if (odd > 1) {
            return "";
        }
        int half[26]{};
        int halfLen = 0;
        for (int i = 0; i < 26; ++i) {
            half[i] = freq[i] / 2;
            halfLen += half[i];
        }
        // 若前半部分总排列数不足 k，直接返回空串
        if (k > countPermutations(half)) {
            return "";
        }
        string pal(n, 0);
        int rank = k, pos = 0;
        for (int t = 0; t < halfLen; ++t) {
            for (int i = 0; i < 26; ++i) {
                if (half[i] == 0) {
                    continue;
                }
                --half[i];
                // 试填字符 i 后，计算剩余字符可组成的不同排列数（带截断）
                int suffix = countPermutations(half);
                // 若以 i 开头的排列数足够覆盖当前名次 rank，则确定该位为 i
                if (suffix >= rank) {
                    pal[pos++] = char('a' + i);
                    break;
                }
                // 否则跳过以 i 开头的所有排列，扣减 rank 并回溯计数
                rank -= suffix;
                ++half[i];
            }
        }
        if (mid < 26) {
            pal[halfLen] = char('a' + mid);
        }
        for (int i = 0; i < halfLen; ++i) {
            pal[n - 1 - i] = pal[i];
        }
        return pal;
    }

private:
    static constexpr int LIMIT = 1000001;

    // 利用连乘组合数 C(remaining, count) 计算多重集排列数，超 LIMIT 即截断
    int countPermutations(const int counts[26]) {
        int remaining = 0;
        for (int i = 0; i < 26; ++i) {
            remaining += counts[i];
        }
        long long perms = 1;
        for (int i = 0; i < 26; ++i) {
            int count = counts[i];
            if (count == 0) {
                continue;
            }
            int selected = min(count, remaining - count);
            long long combos = 1;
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
};
