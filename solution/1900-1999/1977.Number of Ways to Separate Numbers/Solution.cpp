// clang-format off
// ============================================================================
// 1977. 划分数字的方案数 - 方法一：动态规划 + LCP 预处理 + 前缀和
//
// 【算法思路】
// 1. 预处理最长公共前缀 lcp[i][j]，表示后缀 num[i..] 与 num[j..] 的最长公共前缀长度，借此可在 O(1) 时间内比较任意两个等长数字串的大小。
// 2. 定义 dp[i][j] 表示前 i 个字符划分后、最后一个数字长度不超过 j 的方案数前缀和，初始化 dp[0][0] = 1。
// 3. 枚举当前最后一段长度 j（起点为 i - j），若 num[i - j] != '0'（无前导零）：
//    - 前一段长度小于 j 时必然更小，全部合法，贡献为 dp[i - j][min(j - 1, i - j)]；
//    - 若前一段等长（i - 2j >= 0）且当前段 >= 前一段（通过 cmp 判断），则连同长度 j 一并计入，贡献为 dp[i - j][j]。
// 4. 维护前缀和 dp[i][j] = (dp[i][j - 1] + v) % mod，最终答案为 dp[n][n]。
//
// 【图示推演】
// 示例：num = 「327」
//   i=1: 「3」 -> dp[1][1] = 1
//   i=2: 「3,2」(2<3 不合法), 「32」 -> dp[2][2] = 1
//   i=3: 「3,27」(j=2, 27>3 合法, v=dp[1][1]=1), 「327」(j=3, v=dp[0][0]=1)
//   dp[3][3] = 2（对应 3,27 与 327）
//
// 【复杂度分析】
// 时间复杂度：O(n²)，其中 n 为字符串长度，LCP 预处理与前缀和 DP 均为 O(n²)。
// 空间复杂度：O(n²)，用于存储 lcp 与 dp 二维数组。
// ============================================================================
// clang-format on

class Solution {
public:
    int numberOfCombinations(string num) {
        const int mod = 1e9 + 7;
        int n = num.size();
        vector<vector<int>> lcp(n + 1, vector<int>(n + 1));
        for (int i = n - 1; i >= 0; --i) {
            for (int j = n - 1; j >= 0; --j) {
                if (num[i] == num[j]) {
                    lcp[i][j] = 1 + lcp[i + 1][j + 1];
                }
            // 倒序预处理任意两个后缀的最长公共前缀 lcp[i][j]
            }
        }
        auto cmp = [&](int i, int j, int k) {
            int x = lcp[i][j];
            // 利用 lcp 在 O(1) 时间内判断 num[i..i+k-1] >= num[j..j+k-1]
            return x >= k || num[i + x] >= num[j + x];
        };
        vector<vector<int>> dp(n + 1, vector<int>(n + 1));
        dp[0][0] = 1;
        for (int i = 1; i <= n; ++i) {
            for (int j = 1; j <= i; ++j) {
                int v = 0;
                if (num[i - j] != '0') {
                    if (i - j - j >= 0 && cmp(i - j, i - j - j, j)) {
                        v = dp[i - j][j];
                    // 前一段等长且不大于当前段，直接取前缀和 dp[i-j][j]
                    } else {
                        v = dp[i - j][min(j - 1, i - j)];
                    }
                }
                dp[i][j] = (dp[i][j - 1] + v) % mod;
            }
        // 维护关于最后一段长度 j 的前缀和
        }
        return dp[n][n];
    }
};
