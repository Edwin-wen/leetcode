// clang-format off
// ============================================================================
// 1392. 最长快乐前缀 - 方法一：字符串哈希
// 【算法思路】
// 使用多项式滚动哈希（进制 base = 131，利用 64 位无符号整数自然溢出等价于对 2^64 取模）预处理前缀哈希数组 h 与幂次数组 p，从而在 O(1) 时间内求得任意子串的哈希值。
// 从最大真前缀长度 l = n - 1 递减枚举到 1，比较前缀 s[0..l-1] 与后缀 s[n-l..n-1] 的哈希值；首次相等时即为最长快乐前缀。
// 【图示推演】
// 以 s = 「ababab」（n = 6）为例：
// 预处理前缀哈希 h[0..6] 与幂次 p[0..6]
// l = 5：prefix=h(「ababa」) != suffix=h(「babab」)
// l = 4：prefix=h(「abab」)  == suffix=h(「abab」) -> 返回 「abab」
// 【复杂度分析】
// 时间复杂度：O(n)，预处理与枚举均线性完成；空间复杂度：O(n)。
// ============================================================================
// clang-format on

typedef unsigned long long ULL;

class Solution {
public:
    string longestPrefix(string s) {
        int base = 131;
        int n = s.size();
        ULL p[n + 10];
        ULL h[n + 10];
        p[0] = 1;
        h[0] = 0;
        for (int i = 0; i < n; ++i) {
            // 预处理 base 的各次幂（自然溢出取模 2^64）
            p[i + 1] = p[i] * base;
            // 递推计算前缀哈希值 h[i+1]
            h[i + 1] = h[i] * base + s[i];
        }
        for (int l = n - 1; l > 0; --l) {
            ULL prefix = h[l];
            // O(1) 计算长度为 l 的后缀哈希值
            ULL suffix = h[n] - h[n - l] * p[l];
            // 从长到短首次匹配即返回最长快乐前缀
            if (prefix == suffix) return s.substr(0, l);
        }
        return "";
    }
};