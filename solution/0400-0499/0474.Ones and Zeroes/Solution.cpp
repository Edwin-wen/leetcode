// clang-format off
// ============================================================================
// 474. 一和零 - 方法一：二维费用 0-1 背包（三维 DP）
//
// 【算法思路】
// 将每个二进制字符串视为一件物品，其花费包含两个维度：0 的个数 a 与 1 的个数 b，价值均为 1。
// 定义 f[i][j][k] 表示从前 i 个字符串中选取、且使用至多 j 个 「0」 和 k 个 「1」 时能选出的最大子集长度。
// 状态转移方程：不选第 i 个串时 f[i][j][k] = f[i - 1][j][k]；当 j >= a 且 k >= b 时可选择第 i 个串，取 max(f[i][j][k], f[i - 1][j - a][k - b] + 1)。最终结果为 f[sz][m][n]。
//
// 【图示推演】
// 以 strs = [「10」, 「0」, 「1」], m = 1, n = 1 为例：
// i=1(「10」, a=1,b=1): f[1][1][1] = max(0, f[0][0][0]+1) = 1
// i=2(「0」, a=1,b=0): f[2][1][0] = 1, f[2][1][1] = max(1, f[1][0][1]+1) = 1
// i=3(「1」, a=0,b=1): f[3][1][1] = max(f[2][1][1], f[2][1][0]+1) = 2 (子集 {「0」,「1」})。
//
// 【复杂度分析】
// 时间复杂度：O(sz * m * n + L)，其中 sz 为 strs 长度，L 为所有字符串总长度。
// 空间复杂度：O(sz * m * n)，三维 DP 数组占用空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int findMaxForm(vector<string>& strs, int m, int n) {
        int sz = strs.size();
        vector<vector<vector<int>>> f(sz + 1, vector<vector<int>>(m + 1, vector<int>(n + 1)));
        for (int i = 1; i <= sz; ++i) {
            // 统计第 i 个字符串中 0 的个数 a 与 1 的个数 b
            auto [a, b] = count(strs[i - 1]);
            for (int j = 0; j <= m; ++j) {
                for (int k = 0; k <= n; ++k) {
                    // 不选当前字符串，直接继承前 i - 1 个串的最优结果
                    f[i][j][k] = f[i - 1][j][k];
                    if (j >= a && k >= b) {
                        // 若剩余 0/1 配额足够，尝试选入当前串并取最大值
                        f[i][j][k] = max(f[i][j][k], f[i - 1][j - a][k - b] + 1);
                    }
                }
            }
        }
        return f[sz][m][n];
    }

    pair<int, int> count(string& s) {
        int a = count_if(s.begin(), s.end(), [](char c) { return c == '0'; });
        return {a, s.size() - a};
    }
};