// clang-format off
// ============================================================================
// 1698. 字符串的不同子字符串个数 - 方法一：暴力枚举
// 【算法思路】
// 由于字符串长度较小，直接枚举所有非空子串 s[i..j)（0 <= i < j <= n）。
// 使用哈希集合对所有子串去重，最终集合的大小即为不同子字符串的个数。
// 【图示推演】
// 以 s = 「aba」 为例：
// i=0: 「a」, 「ab」, 「aba」
// i=1: 「b」, 「ba」
// i=2: 「a」（重复，集合忽略）
// 去重集合大小 = 5
// 【复杂度分析】
// 时间复杂度：O(n^3)；空间复杂度：O(n^2)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
public:
    int countDistinct(string s) {
        unordered_set<string_view> ss;
        int n = s.size();
        string_view t, v = s;
        for (int i = 0; i < n; ++i) {
            for (int j = i + 1; j <= n; ++j) {
                // 使用 string_view 零拷贝截取子串 s[i..j)
                t = v.substr(i, j - i);
                // 插入哈希集合自动去重
                ss.insert(t);
            }
        }
        return ss.size();
    }
};