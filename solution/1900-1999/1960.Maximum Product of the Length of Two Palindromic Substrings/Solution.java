// clang-format off
// ============================================================================
// 1960. 两个回文子字符串长度的最大乘积 - 方法一：Manacher 算法 + 前后缀最大值
//
// 【算法思路】
// 1. 题目要求找两个不重叠的奇数长度回文子串使其长度乘积最大，可枚举分割点 i，求 s[0..i-1] 中最长奇回文与 s[i..n-1] 中最长奇回文的乘积最大值。
// 2. 使用 Manacher 算法在 O(n) 时间内求出以每个位置 i 为中心的最长奇回文半径 hlen[i]（对应长度 2*hlen[i] + 1）。
// 3. 利用回文端点更新 prefix[i + hlen[i]] 和 suffix[i - hlen[i]]，再通过向内收缩（每次长度减 2）补全以每个位置为右/左端点的最长回文长度。
// 4. 最后分别做前缀最大值与后缀最大值，枚举分割点 i 计算 prefix[i-1] * suffix[i] 取最大。
//
// 【图示推演】
// 示例：s = 「ababbb」
//   Manacher 半径 hlen: [0, 1, 1, 0, 1, 0] -> 长度: [1, 3, 3, 1, 3, 1]
//   prefix (前 i 位最长奇回文): [1, 1, 3, 3, 3, 3]
//   suffix (后 i 位最长奇回文): [3, 3, 3, 3, 1, 1]
//   在分割点 i=3 处：prefix[2] * suffix[3] = 3 * 3 = 9
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为字符串 s 的长度，Manacher 算法与前后缀递推均为线性时间。
// 空间复杂度：O(n)，用于存储回文半径及前后缀最大值数组。
//
// 【语言实现说明】
// 本实现在 Manacher 求出每个中心的最长奇回文长度后，利用单调性以 O(n) 滑动窗口直接递推 left 与 right 数组。
// ============================================================================
// clang-format on

class Solution {
    public long maxProduct(String s) {
        int n = s.length();
        if (n == 2) return 1;
        int[] len = manachers(s);
        long[] left = new long[n];
        int max = 1;
        left[0] = max;
        for (int i = 1; i <= n - 1; i++) {
            // 检查以 (i - max - 1 + i)/2 为中心的回文长度是否能使前缀最大值增 2
            if (len[(i - max - 1 + i) / 2] > max) max += 2;
            left[i] = max;
        }
        max = 1;
        long[] right = new long[n];
        right[n - 1] = max;
        for (int i = n - 2; i >= 0; i--) {
            // 对称地检查后缀最长奇回文长度是否能增 2
            if (len[(i + max + 1 + i) / 2] > max) max += 2;
            right[i] = max;
        }
        long res = 1;
        for (int i = 1; i < n; i++) {
            // 枚举分割点，更新左右不重叠奇回文长度的最大乘积
            res = Math.max(res, left[i - 1] * right[i]);
        }
        return res;
    }
    private int[] manachers(String s) {
        int len = s.length();
        int[] P = new int[len];
        int c = 0;
        int r = 0;
        for (int i = 0; i < len; i++) {
            int mirror = (2 * c) - i;
            if (i < r) {
                // Manacher 算法：利用镜像中心初始化当前半径 P[i]
                P[i] = Math.min(r - i, P[mirror]);
            }
            int a = i + (1 + P[i]);
            int b = i - (1 + P[i]);
            while (a < len && b >= 0 && s.charAt(a) == s.charAt(b)) {
                P[i]++;
                a++;
                b--;
            }
            if (i + P[i] > r) {
                c = i;
                r = i + P[i];
            }
        }
        for (int i = 0; i < len; i++) {
            P[i] = 1 + 2 * P[i];
        }
        return P;
    }
}
