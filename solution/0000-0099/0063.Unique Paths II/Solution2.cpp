// clang-format off
// ============================================================================
// 63. 不同路径 II - 方法二：动态规划
//
// 【算法思路】
// 定义 f[i][j] 表示从左上角 (0, 0) 走到 (i, j) 的路径数。
// 第一列和第一行各自只能沿单一方向到达，一旦遇到障碍物，该格及其后续边界格均不可达（保持为 0）。
// 对于内部格子，若 obstacleGrid[i][j] == 0，则 f[i][j] = f[i - 1][j] + f[i][j - 1]；否则路径数为 0。
//
// 【图示推演】
// 以 obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]] 为例：
// 1. 边界初始化：        2. 填内部表（遇到 1 保持 0）：
//    1  1  1                1  1  1
//    1  0  .       ==>      1  0  1
//    1  .  .                1  1  2  => 返回 f[2][2] = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn)；空间复杂度：O(mn)。
// ============================================================================
// clang-format on

class Solution {
public:
    int uniquePathsWithObstacles(vector<vector<int>>& obstacleGrid) {
        int m = obstacleGrid.size(), n = obstacleGrid[0].size();
        vector<vector<int>> f(m, vector<int>(n));
        // 初始化第一列：遇到障碍前均可唯一向下到达，遇障后停止
        for (int i = 0; i < m && obstacleGrid[i][0] == 0; ++i) {
            f[i][0] = 1;
        }
        // 初始化第一行：遇到障碍前均可唯一向右到达，遇障后停止
        for (int j = 0; j < n && obstacleGrid[0][j] == 0; ++j) {
            f[0][j] = 1;
        }
        for (int i = 1; i < m; ++i) {
            for (int j = 1; j < n; ++j) {
                // 仅当当前格无障碍时，才从上方和左方转移路径数
                if (obstacleGrid[i][j] == 0) {
                    f[i][j] = f[i - 1][j] + f[i][j - 1];
                }
            }
        }
        return f[m - 1][n - 1];
    }
};