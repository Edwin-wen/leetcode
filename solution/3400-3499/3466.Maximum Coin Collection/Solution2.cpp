// clang-format off
// ============================================================================
// 3466. 最大硬币收集量 - 方法二：动态规划
// 【算法思路】
// 1. 定义 f[i][j][k] 表示从第 i 英里、车道 j 出发且剩余 k 次换道机会的最大收益，边界 f[n][j][k] = 0。
// 2. 倒序枚举英里 i（n-1 到 0），正序枚举剩余换道次数 k（0 到 2），使下一英里状态 f[i+1] 与同英里更少换道次数的原地换道状态 f[i][j^1][k-1] 均已就绪。
// 【图示推演】
// 递推顺序：i 从 n-1 -> 0，k 从 0 -> 2，j 枚举 0, 1
//   同道离开或继续：max(x, f[i+1][j][k] + x)
//   当 k > 0 时追加：f[i+1][j^1][k-1] + x（先走再换）与 f[i][j^1][k-1]（原地换）
//   最终答案：max_{0 <= i < n} f[i][0][2]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为车道长度；空间复杂度：O(n)。
// ============================================================================
// clang-format on

class Solution {
public:
    long long maxCoins(vector<int>& lane1, vector<int>& lane2) {
        int n = lane1.size();
        vector<vector<vector<long long>>> f(n + 1, vector<vector<long long>>(2, vector<long long>(3)));
        // 倒序枚举英里位置，确保 f[i+1] 已计算完成
        for (int i = n - 1; i >= 0; --i) {
            // 正序枚举剩余换道次数，确保同层原地换道状态 f[i][j^1][k-1] 已就绪
            for (int k = 0; k < 3; ++k) {
                for (int j = 0; j < 2; ++j) {
                    long long x = j == 0 ? lane1[i] : lane2[i];
                    // 不换道：停在当前英里或继续同道前行
                    long long ans = max(x, f[i + 1][j][k] + x);
                    if (k > 0) {
                        // 尝试走完当前英里后换道，或在当前英里原地换道
                        ans = max(ans, f[i + 1][j ^ 1][k - 1] + x);
                        ans = max(ans, f[i][j ^ 1][k - 1]);
                    }
                    f[i][j][k] = ans;
                }
            }
        }
        long long ans = f[0][0][2];
        for (int i = 1; i < n; ++i) {
            ans = max(ans, f[i][0][2]);
        }
        return ans;
    }
};
