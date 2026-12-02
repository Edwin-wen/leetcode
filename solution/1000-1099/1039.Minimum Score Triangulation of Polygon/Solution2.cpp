// clang-format off
// ============================================================================
// 1039. 多边形三角剖分的最低得分 - 方法二：动态规划
//
// 【算法思路】
// 将记忆化搜索改写为自底向上的区间 DP：f[i][j] 表示顶点 i 到 j 组成的子多边形三角剖分的最低得分，相邻顶点 f[i][i+1] = 0。
// 由于 f[i][j] 依赖左侧更短区间 f[i][k]（k < j）和右侧更短区间 f[k][j]（k > i），因此外层倒序枚举左端点 i（从 n-3 到 0），内层正序枚举右端点 j（从 i+2 到 n-1）。
//
// 【图示推演】
// 状态依赖：计算 f[i][j] 需要 f[i][k]（同行左侧）和 f[k][j]（同列下方）
// 因此 i 从大到小（下->上），j 从小到大（左->右）：
// f[i][j] = min_{i<k<j} (f[i][k] + f[k][j] + values[i]*values[k]*values[j])
// 最终返回 f[0][n-1]
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，三层循环分别枚举 i、j、k。
// - 空间复杂度：O(n^2)，用于存储二维 DP 数组 f。
// ============================================================================
// clang-format on

class Solution {
public:
    int minScoreTriangulation(vector<int>& values) {
        int n = values.size();
        vector<vector<int>> f(n, vector<int>(n));
        // 倒序枚举左端点 i，确保子区间 f[k][j] 已先计算
        for (int i = n - 3; i >= 0; --i) {
            // 正序枚举右端点 j，确保子区间 f[i][k] 已先计算
            for (int j = i + 2; j < n; ++j) {
                f[i][j] = 1 << 30;
                for (int k = i + 1; k < j; ++k) {
                    // 枚举分割点 k，取三角剖分最低得分
                    f[i][j] = min(f[i][j], f[i][k] + f[k][j] + values[i] * values[k] * values[j]);
                }
            }
        }
        return f[0][n - 1];
    }
};
