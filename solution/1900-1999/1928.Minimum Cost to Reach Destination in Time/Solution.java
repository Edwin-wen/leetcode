// clang-format off
// ============================================================================
// 1928. 规定时间内到达终点的最小花费 - 方法一：动态规划
//
// 【算法思路】
// 定义 f[i][j] 表示恰好花费 i 分钟从城市 0 到达城市 j 的最小通行费总和，初始 f[0][0] = passingFees[0]，其余为 +∞。
// 按时间 i 从 1 到 maxTime 升序枚举，再遍历每条双向边 (x, y, t)：若 t <= i，则分别用 f[i - t][y] + passingFees[x] 更新 f[i][x]，用 f[i - t][x] + passingFees[y] 更新 f[i][y]。
// 最终答案是所有合法时间 i ∈ [0, maxTime] 中 f[i][n - 1] 的最小值，若仍为 +∞ 则返回 -1。
//
// 【图示推演】
// 以示例 1（maxTime = 30, passingFees = [5,1,2,20,20,3]）为例：
//   i = 0:  f[0][0] = 5
//   i = 10: 经边 (0,1,10) → f[10][1] = 5 + 1 = 6
//   i = 20: 经边 (1,2,10) → f[20][2] = 6 + 2 = 8
//   i = 30: 经边 (2,5,10) → f[30][5] = 8 + 3 = 11，为最优花费。
//
// 【复杂度分析】
// 时间复杂度：O(maxTime * (m + n))，其中 m 为边数、n 为城市数。
// 空间复杂度：O(maxTime * n)，用于存储二维 DP 状态表。
// ============================================================================
// clang-format on

class Solution {
    public int minCost(int maxTime, int[][] edges, int[] passingFees) {
        int m = maxTime, n = passingFees.length;
        int[][] f = new int[m + 1][n];
        final int inf = 1 << 30;
        for (var g : f) {
            Arrays.fill(g, inf);
        }
        // 起点城市 0 在时刻 0 的初始花费为 passingFees[0]
        f[0][0] = passingFees[0];
        for (int i = 1; i <= m; ++i) {
            for (var e : edges) {
                int x = e[0], y = e[1], t = e[2];
                if (t <= i) {
                    // 沿双向边从时刻 i - t 向时刻 i 进行状态转移
                    f[i][x] = Math.min(f[i][x], f[i - t][y] + passingFees[x]);
                    f[i][y] = Math.min(f[i][y], f[i - t][x] + passingFees[y]);
                }
            }
        }
        int ans = inf;
        for (int i = 0; i <= m; ++i) {
            // 在 [0, maxTime] 内取到达终点 n - 1 的最小花费
            ans = Math.min(ans, f[i][n - 1]);
        }
        return ans == inf ? -1 : ans;
    }
}
