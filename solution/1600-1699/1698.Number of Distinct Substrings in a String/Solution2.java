// clang-format off
// ============================================================================
// 1698. 字符串的不同子字符串个数 - 方法二：字符串哈希
// 【算法思路】
// 预处理进制 base = 131 的幂次数组 p 和前缀哈希数组 h，使任意子串 s[i..j] 的哈希值可在 O(1) 时间内通过 h[j] - h[i-1] * p[j-i+1] 计算。
// 枚举所有左右端点并将子串哈希值存入哈希集合去重，避免了 O(n) 的子串切片拷贝与比较。
// 【图示推演】
// 以 s = 「aba」 为例，base = 131：
// h[1] = a, h[2] = a*B + b, h[3] = a*B^2 + b*B + a
// 子串 [2, 3] (「ba」) 哈希 = h[3] - h[1] * p[2] = b*B + a
// 枚举所有 (i, j) 将哈希值插入集合，最终集合大小即为答案。
// 【复杂度分析】
// 时间复杂度：O(n^2)；空间复杂度：O(n^2)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public int countDistinct(String s) {
        int base = 131;
        int n = s.length();
        long[] p = new long[n + 10];
        long[] h = new long[n + 10];
        p[0] = 1;
        for (int i = 0; i < n; ++i) {
            // 预处理幂次数组 p 与前缀哈希数组 h
            p[i + 1] = p[i] * base;
            h[i + 1] = h[i] * base + s.charAt(i);
        }
        Set<Long> ss = new HashSet<>();
        for (int i = 1; i <= n; ++i) {
            for (int j = i; j <= n; ++j) {
                // O(1) 计算子串 [i, j] 的哈希值
                long t = h[j] - h[i - 1] * p[j - i + 1];
                // 将哈希值加入集合去重
                ss.add(t);
            }
        }
        return ss.size();
    }
}