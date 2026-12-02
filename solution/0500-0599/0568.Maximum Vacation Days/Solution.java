// clang-format off
// ============================================================================
// 568. 最大休假天数 - 方法一：动态规划
//
// 【算法思路】
// 设 f[k][j] 表示前 k 周结束且第 k 周停留在城市 j 时能够获得的最大休假天数。
// 初始仅城市 0 可达（f[0][0] = 0，其余为 -inf）；每周 j 可由上一周留在 j 或乘航班从满足 flights[i][j]==1 的城市 i 飞入，再累加 days[j][k-1]。
//
// 【图示推演】
//   flights: 0->1, 0->2, 1->0, 1->2, 2->0, 2->1
//   第 0 周: f[0] = [0, -inf, -inf]
//   第 1 周: 可留 0 或飞入 1/2 -> f[1][j] = max(f[0][j], max_{i->j} f[0][i]) + days[j][0]
//   最终取第 K 周所有城市 max(f[K][0..n-1]) 即为全局最大休假天数。
//
// 【复杂度分析】
// 时间复杂度 O(K * n^2)，空间复杂度 O(K * n)，其中 K 为周数，n 为城市数量。
// ============================================================================
// clang-format on

class Solution {
    public int maxVacationDays(int[][] flights, int[][] days) {
        int n = flights.length;
        int K = days[0].length;
        final int inf = 1 << 30;
        int[][] f = new int[K + 1][n];
        for (var g : f) {
            // 将所有初始状态填为 -inf，仅第 0 周位于城市 0 合法
            Arrays.fill(g, -inf);
        }
        f[0][0] = 0;
        for (int k = 1; k <= K; ++k) {
            for (int j = 0; j < n; ++j) {
                // 考虑原地停留城市 j 的转移
                f[k][j] = f[k - 1][j];
                for (int i = 0; i < n; ++i) {
                    // 检查所有有航班直达 j 的城市 i 并累加本周假期 days[j][k-1]
                    if (flights[i][j] == 1) {
                        f[k][j] = Math.max(f[k][j], f[k - 1][i]);
                    }
                }
                f[k][j] += days[j][k - 1];
            }
        }
        int ans = 0;
        for (int j = 0; j < n; ++j) {
            ans = Math.max(ans, f[K][j]);
        }
        return ans;
    }
}