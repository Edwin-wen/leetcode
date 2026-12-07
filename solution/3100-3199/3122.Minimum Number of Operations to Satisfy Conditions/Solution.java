// clang-format off
// ============================================================================
// 3122. 使矩阵满足条件的最少操作次数 - 方法一：动态规划
// 【算法思路】
// 题目要求每列所有格子相等、且相邻两列数值不同。由于每个格子只能为 0..9（共 10 种数字），将第 i 列全部改为数字 j 的代价为 m - cnt[j]，其中 cnt[j] 是第 i 列中原本等于 j 的格子数。
// 定义 f[i][j] 表示使前 i + 1 列满足条件、且第 i 列全部改为数字 j 的最少操作次数。
// 状态转移：f[i][j] = min_{k != j} (f[i - 1][k]) + m - cnt[j]；第 0 列初始化为 f[0][j] = m - cnt[j]，最终答案为 min_j f[n - 1][j]。
// 【图示推演】
// 示例：grid = [[1,1,1],[0,0,0]]（m=2, n=3），每列 cnt[0]=1, cnt[1]=1
// i = 0: f[0][0]=1, f[0][1]=1, 其余 f[0][j]=2
// i = 1: f[1][0]=f[0][1]+1=2, f[1][1]=f[0][0]+1=2
// i = 2: f[2][0]=f[1][1]+1=3, f[2][1]=f[1][0]+1=3 -> 最小操作次数为 3。
// 【复杂度分析】
// 时间复杂度：O(n * (m + C^2))，其中 m、n 为矩阵行列数，C = 10 为数字种类数。
// 空间复杂度：O(n * C)，用于存储动态规划表 f。
// ============================================================================
// clang-format on

class Solution {
    public int minimumOperations(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] f = new int[n][10];
        final int inf = 1 << 29;
        for (var g : f) {
            Arrays.fill(g, inf);
        }
        for (int i = 0; i < n; ++i) {
            int[] cnt = new int[10];
            for (int j = 0; j < m; ++j) {
                // 统计第 i 列中各数字 0..9 的出现次数
                ++cnt[grid[j][i]];
            }
            if (i == 0) {
                for (int j = 0; j < 10; ++j) {
                    // 第 0 列直接将全部 m 个格子改为数字 j 的代价为 m - cnt[j]
                    f[i][j] = m - cnt[j];
                }
            } else {
                for (int j = 0; j < 10; ++j) {
                    for (int k = 0; k < 10; ++k) {
                        if (k != j) {
                            // 从上一列不同数字 k 转移到当前列数字 j，累加本列修改代价
                            f[i][j] = Math.min(f[i][j], f[i - 1][k] + m - cnt[j]);
                        }
                    }
                }
            }
        }
        int ans = inf;
        for (int j = 0; j < 10; ++j) {
            ans = Math.min(ans, f[n - 1][j]);
        }
        return ans;
    }
}