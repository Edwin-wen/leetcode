// clang-format off
// ============================================================================
// 2373. 矩阵中的局部最大值 - 方法一：枚举
//
// 【算法思路】
// 目标矩阵 maxLocal 大小为 (n - 2) x (n - 2)，其中每个位置 (i, j) 对应原矩阵 grid 中以 (i, j) 为左上角的 3 x 3 子矩阵的最大值。
// 直接遍历所有 (i, j)，在内层扫描 x in [i, i+2]、y in [j, j+2] 共 9 个格子取最大值写入 ans[i][j] 即可。
//
// 【图示推演】
// 示例：grid 为 4x4 矩阵，生成 2x2 结果矩阵：
//   ans[0][0] = max(grid[0..2][0..2]) = 9
//   ans[0][1] = max(grid[0..2][1..3]) = 9
//   ans[1][0] = max(grid[1..3][0..2]) = 8，ans[1][1] = max(grid[1..3][1..3]) = 6
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，每个输出位置固定扫描 9 个元素。
// 空间复杂度：O(1)（不计返回的结果矩阵）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> largestLocal(vector<vector<int>>& grid) {
        int n = grid.size();
        vector<vector<int>> ans(n - 2, vector<int>(n - 2));
        // 枚举结果矩阵的每个位置 (i, j)
        for (int i = 0; i < n - 2; ++i) {
            for (int j = 0; j < n - 2; ++j) {
                // 遍历以 (i, j) 为左上角的 3x3 局部窗口
                for (int x = i; x <= i + 2; ++x) {
                    for (int y = j; y <= j + 2; ++y) {
                        // 维护当前 3x3 窗口内的最大值
                        ans[i][j] = max(ans[i][j], grid[x][y]);
                    }
                }
            }
        }
        return ans;
    }
};