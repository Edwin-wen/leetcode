// clang-format off
// ============================================================================
// 3316. 从原字符串里进行删除操作的最多次数 - 方法一：动态规划
// 【算法思路】
// 定义 f[i][j] 表示在 source 的前 i 个字符中匹配 pattern 的前 j 个字符时，最多可以执行的删除操作次数。初始 f[0][0] = 0，其余非法状态设为负无穷。
// 预处理数组/集合 s 标记下标是否在 targetIndices 中。转移时对 source[i - 1] 有两种决策：跳过（若 i - 1 可删则删除次数加 1，即 f[i - 1][j] + s[i - 1]）；或当 j > 0 且 source[i - 1] == pattern[j - 1] 时用它匹配 pattern[j - 1]（不删，转移自 f[i - 1][j - 1]）。最终答案为 f[m][n]。
// 【图示推演】
// source = 「abbaa」, pattern = 「aba」, targetIndices = [0, 1, 2] -> s = [1, 1, 1, 0, 0]
// i=1('a'): 匹配 pattern[0] -> f[1][1] = f[0][0] = 0 (跳过删去得 f[1][0]=1)
// i=2('b'): 可跳过删去 f[2][1] = 1, 或匹配 f[2][2] = 0
// i=3('b'): 跳过删去 f[3][2] = f[2][2]+1 = 1; i=4('a'): 匹配 f[4][3] = 1 => f[5][3] = 1
// 【复杂度分析】
// 时间复杂度：O(m * n)，其中 m = len(source)，n = len(pattern)。
// 空间复杂度：O(m * n)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int maxRemovals(string source, string pattern, vector<int>& targetIndices) {
        int m = source.length(), n = pattern.length();
        // f[i][j] 表示 source 前 i 字符匹配 pattern 前 j 字符的最大删除数，非法状态置极小值
        vector<vector<int>> f(m + 1, vector<int>(n + 1, INT_MIN / 2));
        f[0][0] = 0;

        vector<int> s(m);
        // 用数组 s 标记哪些下标属于 targetIndices（允许删除）
        for (int i : targetIndices) {
            s[i] = 1;
        }

        for (int i = 1; i <= m; ++i) {
            for (int j = 0; j <= n; ++j) {
                // 决策 1：跳过 source[i-1]，若在 targetIndices 中则删除次数加 1
                f[i][j] = f[i - 1][j] + s[i - 1];
                if (j > 0 && source[i - 1] == pattern[j - 1]) {
                    // 决策 2：字符相等时用于匹配 pattern[j-1]，不删除
                    f[i][j] = max(f[i][j], f[i - 1][j - 1]);
                }
            }
        }

        return f[m][n];
    }
};
