// clang-format off
// ============================================================================
// 3722. 反转后字典序最小的字符串 - 方法一：枚举
//
// 【算法思路】
// 题目要求必须恰好执行一次操作：选择长度 k (1 <= k <= n)，反转前 k 个字符或后 k 个字符。
// 由于 n <= 1000，直接枚举所有可能的 k，分别构造反转前缀得到的 t1 和反转后缀得到的 t2，
// 在所有候选字符串中取字典序最小者即可。
//
// 【图示推演】
// 以 s = 「dcab」(n = 4) 为例：
// k = 1: t1 = 「dcab」, t2 = 「dcab」 -> ans = 「dcab」
// k = 2: t1 = 「cdab」, t2 = 「dcba」 -> ans = 「cdab」
// k = 3: t1 = 「acdb」, t2 = 「dbac」 -> ans = 「acdb」
// k = 4: t1 = 「bacd」, t2 = 「bacd」 -> ans = 「acdb」
// 最终返回 「acdb」。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，其中 n 为字符串长度，枚举 k 共 n 次，每次构造与比较耗时 O(n)。
// 空间复杂度：O(n)，用于存储反转后的临时字符串。
// ============================================================================
// clang-format on

class Solution {
    public String lexSmallest(String s) {
        String ans = s;
        int n = s.length();
        // 枚举反转长度 k，依次构造前缀反转与后缀反转结果
        for (int k = 1; k <= n; ++k) {
            // 反转前 k 个字符并拼接后缀构造 t1
            String t1 = new StringBuilder(s.substring(0, k)).reverse().toString() + s.substring(k);
            String t2 = s.substring(0, n - k)
                // 反转后 k 个字符并拼接前缀构造 t2
                + new StringBuilder(s.substring(n - k)).reverse().toString();
            // 若 t1 字典序更小则更新答案
            if (t1.compareTo(ans) < 0) {
                ans = t1;
            }
            // 若 t2 字典序更小则更新答案
            if (t2.compareTo(ans) < 0) {
                ans = t2;
            }
        }
        return ans;
    }
}
