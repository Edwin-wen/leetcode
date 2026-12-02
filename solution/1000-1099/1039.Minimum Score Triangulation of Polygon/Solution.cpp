// clang-format off
// ============================================================================
// 1039. 多边形三角剖分的最低得分 - 方法一：记忆化搜索
//
// 【算法思路】
// 定义 dfs(i, j) 表示将顶点 i 到 j 组成的子凸多边形进行三角剖分的最低得分。任意剖分中，底边 (i, j) 必然与某个中间顶点 k (i < k < j) 构成一个三角形。
// 该三角形将原多边形划分为 [i, k] 和 [k, j] 两个独立子多边形，故 dfs(i, j) = min(dfs(i, k) + dfs(k, j) + values[i]*values[k]*values[j])；配合记忆化避免重复计算。
//
// 【图示推演】
// 示例：values = [3, 7, 4, 5]，求 dfs(0, 3)
// k=1: 三角形(0,1,3)=3*7*5=105 + dfs(0,1)=0 + dfs(1,3)=7*4*5=140 -> 245
// k=2: 三角形(0,2,3)=3*4*5=60  + dfs(0,2)=3*7*4=84 + dfs(2,3)=0 -> 144
// 取最小值 min(245, 144) = 144
//
// 【复杂度分析】
// - 时间复杂度：O(n^3)，共有 O(n^2) 个区间状态，每个状态枚举 O(n) 个分割点 k。
// - 空间复杂度：O(n^2)，用于存储记忆化数组与递归栈。
// ============================================================================
// clang-format on

class Solution {
public:
    int minScoreTriangulation(vector<int>& values) {
        int n = values.size();
        vector<vector<int>> f(n, vector<int>(n));
        auto dfs = [&](this auto&& dfs, int i, int j) -> int {
            // 仅剩两个相邻顶点无法构成三角形，得分为 0
            if (i + 1 == j) {
                return 0;
            }
            // 若该子区间已计算过，直接返回缓存结果
            if (f[i][j]) {
                return f[i][j];
            }
            int ans = 1 << 30;
            for (int k = i + 1; k < j; ++k) {
                // 枚举底边 (i, j) 对应的第三顶点 k，拆分左右子多边形
                ans = min(ans, dfs(i, k) + dfs(k, j) + values[i] * values[k] * values[j]);
            }
            return f[i][j] = ans;
        };
        return dfs(0, n - 1);
    }
};
