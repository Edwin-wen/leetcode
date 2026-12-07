// clang-format off
// ============================================================================
// 2514. 统计同位异构字符串数目 - 方法一：组合数学 + 乘法逆元
// 【题目描述】
// 给你一个字符串 s ，它包含一个或者多个单词。单词之间用单个空格 ' ' 隔开。
//
// 如果字符串 t 中第 i 个单词是 s 中第 i 个单词的一个 排列 ，那么我们称字符串 t 是字符串 s 的同位异构字符串。
//
// - 比方说，"acb dfe" 是 "abc def" 的同位异构字符串，但是 "def cab" 和 "adc bef" 不是。
//
// 请你返回 s 的同位异构字符串的数目，由于答案可能很大，请你将它对 10^9 + 7 取余 后返回。
//
// 示例 1：
//
// 输入：s = "too hot"
// 输出：18
// 解释：输入字符串的一些同位异构字符串为 "too hot" ，"oot hot" ，"oto toh" ，"too toh" 以及 "too oht" 。
//
// 示例 2：
//
// 输入：s = "aa"
// 输出：1
// 解释：输入字符串只有一个同位异构字符串。
//
// 提示：
//
// - 1 <= s.length <= 10^5
//
// - s 只包含小写英文字母和空格 ' ' 。
//
// - 相邻单词之间由单个空格隔开。
//
// 【算法思路】
// 字符串 s 按空格划分为若干独立单词，总方案数为各单词不同排列数的乘积（对 10^9 + 7 取模）。
// 对于长度为 L、各字符出现次数为 c_a..c_z 的单词，其不同排列数为 L! / (c_a! * c_b! * ... * c_z!)。
// 遍历每个单词的每个字符（1-based 下标 i）：将 i 累乘到分子 ans，将当前字符已出现次数 cnt[c] 累乘到分母 mul；最后利用费马小定理求 mul^(mod-2) % mod 作为模逆元，与 ans 相乘即可一次性得到结果。
// 【图示推演】
// 以 s = 「too hot」 为例：
//   单词 「too」：L=3, cnt[t]=1, cnt[o]=2 -> 分子 *= 1*2*3=6，分母 *= 1*1*2=2 -> 排列数 6/2=3
//   单词 「hot」：L=3, cnt[h]=1, cnt[o]=1, cnt[t]=1 -> 分子 *= 6，分母 *= 1 -> 排列数 6/1=6
//   总计：ans=36, mul=2 -> 36 * inv(2) % mod = 18。
// 【复杂度分析】
// 时间复杂度：O(n + log mod)，n 为字符串长度；空间复杂度：O(1)（字符计数数组固定 26）。
//
// 【语言实现说明】
// Java 实现先预处理阶乘数组 f[]，再对每个单词的字符频次阶乘使用 BigInteger.modInverse 逐项求逆元。
// ============================================================================
// clang-format on

import java.math.BigInteger;

class Solution {
    private static final int MOD = (int) 1e9 + 7;

    public int countAnagrams(String s) {
        int n = s.length();
        long[] f = new long[n + 1];
        f[0] = 1;
        for (int i = 1; i <= n; ++i) {
            // 预处理 0..n 的阶乘数组 f[i] % MOD
            f[i] = f[i - 1] * i % MOD;
        }
        long p = 1;
        for (String w : s.split(" ")) {
            int[] cnt = new int[26];
            for (int i = 0; i < w.length(); ++i) {
                ++cnt[w.charAt(i) - 'a'];
            }
            p = p * f[w.length()] % MOD;
            for (int v : cnt) {
                // 乘以当前单词长度的阶乘 f[w.length()]
                p = p * BigInteger.valueOf(f[v]).modInverse(BigInteger.valueOf(MOD)).intValue()
                    % MOD;
            // 对每个字符频次的阶乘求模逆元并累乘
            }
        }
        return (int) p;
    }
}