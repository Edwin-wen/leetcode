// clang-format off
// ============================================================================
// 2851. 字符串转换 - 方法一：Z 函数 + 矩阵快速幂
//
// 【题目描述】
// 给你两个长度都为 n 的字符串 s 和 t 。你可以对字符串 s 执行以下操作：
//
// - 将 s 长度为 l （0 < l < n）的 后缀字符串 删除，并将它添加在 s 的开头。
//
// 比方说，s = 'abcd' ，那么一次操作中，你可以删除后缀 'cd' ，并将它添加到 s 的开头，得到 s = 'cdab' 。
//
// 给你一个整数 k ，请你返回 恰好 k 次操作将 s 变为 t 的方案数。
//
// 由于答案可能很大，返回答案对 10^9 + 7 取余 后的结果。
//
// 示例 1：
//
// 输入：s = "abcd", t = "cdab", k = 2
// 输出：2
// 解释：
// 第一种方案：
// 第一次操作，选择 index = 3 开始的后缀，得到 s = "dabc" 。
// 第二次操作，选择 index = 3 开始的后缀，得到 s = "cdab" 。
//
// 第二种方案：
// 第一次操作，选择 index = 1 开始的后缀，得到 s = "bcda" 。
// 第二次操作，选择 index = 1 开始的后缀，得到 s = "cdab" 。
//
// 示例 2：
//
// 输入：s = "ababab", t = "ababab", k = 1
// 输出：2
// 解释：
// 第一种方案：
// 选择 index = 2 开始的后缀，得到 s = "ababab" 。
//
// 第二种方案：
// 选择 index = 4 开始的后缀，得到 s = "ababab" 。
//
// 提示：
//
// - 2 <= s.length <= 5 * 10^5
//
// - 1 <= k <= 10^15
//
// - s.length == t.length
//
// - s 和 t 都只包含小写英文字母。
//
// 【算法思路】
// 每次将后缀移到开头等价于循环右移，每个旋转结果可由偏移量 idx ∈ [0, n-1] 表示。
// 构造 s + t + t 并计算 Z 函数：对 i ∈ [n, 2n)，若 z[i] >= n，说明旋转偏移 i - n 对应的字符串等于 t。
// 按偏移是否为 0 将状态分为两类：dp[0]（回到原串）和 dp[1]（任一特定非零旋转）。
// 转移方程：dp'[0] = (n-1)*dp[1]，dp'[1] = dp[0] + (n-2)*dp[1]，用 2×2 矩阵快速幂在 O(log k) 内求第 k 步方案数，再按匹配位置累加。
//
// 【图示推演】
// 以 s = 「abcd」, t = 「cdab」, k = 2 为例 (n = 4)：
//   转移矩阵 M = [[0, 1], [3, 2]]，M^2 = [[3, 2], [6, 7]] -> dp = [3, 2]
//   s + t + t = 「abcdcdabcdab」，在 [4, 8) 中仅 i=6 满足 z[6] >= 4 (偏移 2 != 0)
//   累加 dp[1] = 2 => 返回 2
//
// 【复杂度分析】
// 时间复杂度：O(n + log k)，Z 函数线性扫描 O(n)，2×2 矩阵快速幂 O(log k)。
// 空间复杂度：O(n)，用于存储拼接字符串与 Z 数组。
// ============================================================================
// clang-format on

class Solution {
    const int M = 1000000007;

    int add(int x, int y) {
        if ((x += y) >= M) {
            x -= M;
        }
        return x;
    }

    int mul(long long x, long long y) {
        return x * y % M;
    }

    // 计算 Z 函数数组，用于线性定位所有与 t 匹配的循环移位
    vector<int> getz(const string& s) {
        const int n = s.length();
        vector<int> z(n);
        for (int i = 1, left = 0, right = 0; i < n; ++i) {
            if (i <= right && z[i - left] <= right - i) {
                z[i] = z[i - left];
            } else {
                for (z[i] = max(0, right - i + 1); i + z[i] < n && s[i + z[i]] == s[z[i]]; ++z[i])
                    ;
            }
            if (i + z[i] - 1 > right) {
                left = i;
                right = i + z[i] - 1;
            }
        }
        return z;
    }

    vector<vector<int>> mul(const vector<vector<int>>& a, const vector<vector<int>>& b) {
        const int m = a.size(), n = a[0].size(), p = b[0].size();
        vector<vector<int>> r(m, vector<int>(p));
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                for (int k = 0; k < p; ++k) {
                    r[i][k] = add(r[i][k], mul(a[i][j], b[j][k]));
                }
            }
        }
        return r;
    }

    // 矩阵快速幂，在 O(log k) 时间内求 k 步状态转移矩阵
    vector<vector<int>> pow(const vector<vector<int>>& a, long long y) {
        const int n = a.size();
        vector<vector<int>> r(n, vector<int>(n));
        for (int i = 0; i < n; ++i) {
            r[i][i] = 1;
        }
        auto x = a;
        for (; y; y >>= 1) {
            if (y & 1) {
                r = mul(r, x);
            }
            x = mul(x, x);
        }
        return r;
    }

public:
    int numberOfWays(string s, string t, long long k) {
        const int n = s.length();
        // 计算 k 步后停留在原位(dp[0])与任一非零移位(dp[1])的方案数
        const auto dp = pow({{0, 1}, {n - 1, n - 2}}, k)[0];
        s.append(t);
        s.append(t);
        const auto z = getz(s);
        const int m = n + n;
        int r = 0;
        for (int i = n; i < m; ++i) {
            if (z[i] >= n) {
                // 若移位 i - n 匹配 t，则累加对应类型的方案数
                r = add(r, dp[!!(i - n)]);
            }
        }
        return r;
    }
};