// clang-format off
// ============================================================================
// 3148. 矩阵中的最大得分 - 方法一：动态规划
//
// 【算法思路】
// 沿路径 c_1 -> c_2 -> ... -> c_k 的总得分为 (c_2 - c_1) + ... + (c_k - c_{k-1}) = c_k - c_1，只与终点和起点的值有关，与中间经过的格子无关。
// 要使以 (i, j) 为终点的得分最大，只需找到其左上方矩形区域（不含自身）内的最小格子值 mi = min(f[i-1][j], f[i][j-1])，用 grid[i][j] - mi 更新答案，再令 f[i][j] = min(grid[i][j], mi) 维护包含自身在内的左上区域最小值。
//
// 【图示推演】
// 示例：grid = [[9, 5], [8, 9]]
//   (0,0): mi=∞ -> f[0][0] = 9
//   (0,1): mi=f[0][0]=9 -> ans=max(-∞, 5-9)=-4, f[0][1]=min(5,9)=5
//   (1,0): mi=f[0][0]=9 -> ans=max(-4, 8-9)=-1, f[1][0]=min(8,9)=8
//   (1,1): mi=min(f[0][1],f[1][0])=5 -> ans=max(-1, 9-5)=4, f[1][1]=5
//   最终最大得分 = 4（从 (0,1)=5 移动到 (1,1)=9）
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，遍历矩阵每个格子一次，m、n 为矩阵行列数。
// 空间复杂度：O(m * n)，二维 DP 数组 f 记录左上子矩阵最小值。
// ============================================================================
// clang-format on

class Solution {
    public int maxScore(List<List<Integer>> grid) {
        int m = grid.size(), n = grid.get(0).size();
        final int inf = 1 << 30;
        int ans = -inf;
        int[][] f = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 求取 (i, j) 左上方不含自身的最小起点值 mi
                int mi = inf;
                if (i > 0) {
                    mi = Math.min(mi, f[i - 1][j]);
                }
                if (j > 0) {
                    mi = Math.min(mi, f[i][j - 1]);
                }
                // 用终点值减去最小起点值更新全局最大得分
                ans = Math.max(ans, grid.get(i).get(j) - mi);
                // 将当前格子纳入左上区域最小值 f[i][j]
                f[i][j] = Math.min(grid.get(i).get(j), mi);
            }
        }
        return ans;
    }
}