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
// 本实现使用队列维护覆盖当前位置的最远回文中心，直接线性推导出每个位置的左/右最长奇回文长度。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxProduct(string s) {
        long long res = 0, l = 0, n = s.size();
        vector<int> m(n), r(n);

        for (int i = 0, l = 0, r = -1; i < n; ++i) {
            // Manacher 算法：利用对称中心复用已计算的回文半径
            int k = (i > r) ? 1 : min(m[l + r - i], r - i + 1);
            while (0 <= i - k && i + k < n && s[i - k] == s[i + k])
                k++;
            m[i] = k--;
            if (i + k > r) {
                l = i - k;
                r = i + k;
            }
        }

        queue<array<int, 2>> q, q1;

        for (int i = n - 1; i >= 0; --i) {
            // 弹出左边界无法覆盖当前位置 i 的历史回文中心
            while (!q.empty() && q.front()[0] - q.front()[1] > i - 1)
                q.pop();
            // 队列首部为最靠右的合法中心，对应以 i 为左端点的最长奇回文
            r[i] = 1 + (q.empty() ? 0 : (q.front()[0] - i) * 2);
            q.push({i, m[i]});
        }

        for (int i = 0; i < n - 1; i++) {
            while (!q1.empty() && q1.front()[0] + q1.front()[1] < i + 1)
                q1.pop();
            // 维护前缀最长奇回文长度 l，并与右侧 r[i+1] 相乘更新答案
            l = max(l, 1ll + (q1.empty() ? 0 : (i - q1.front()[0]) * 2));
            res = max(res, l * r[i + 1]);
            q1.push({i, m[i]});
        }

        return res;
    }
};
