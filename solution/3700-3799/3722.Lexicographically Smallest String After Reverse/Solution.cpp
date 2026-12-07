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
public:
    string lexSmallest(string s) {
        string ans = s;
        int n = s.size();
        // 枚举反转长度 k，覆盖前 k 个与后 k 个字符两种选择
        for (int k = 1; k <= n; ++k) {
            string t1 = s.substr(0, k);
            // 反转前缀 s[0..k-1] 并拼接剩余后缀构造候选串 t1
            reverse(t1.begin(), t1.end());
            t1 += s.substr(k);

            string t2 = s.substr(0, n - k);
            string suffix = s.substr(n - k);
            // 反转后缀 s[n-k..n-1] 并拼接前缀构造候选串 t2
            reverse(suffix.begin(), suffix.end());
            t2 += suffix;

            // 在当前最优解与两种反转结果中取字典序最小者
            ans = min({ans, t1, t2});
        }
        return ans;
    }
};
