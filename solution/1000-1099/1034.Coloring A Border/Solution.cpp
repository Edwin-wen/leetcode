// clang-format off
// ============================================================================
// 1034. 边界着色 - 方法一：DFS
//
// 【算法思路】
// 从 (row, col) 出发进行深度优先搜索，找出与起点原色 c 相同的整个四连通分量，并用 vis 数组标记已访问格子以防重复访问及原色被修改后的误判。
// 对连通分量中的每个格子检查四个相邻方向：若某方向越界，或该邻居未访问且颜色不等于原色 c，说明当前格子位于连通分量边界，将其着色为 color。
//
// 【图示推演】
// 示例：grid = [[1,1],[1,2]], row=0, col=0, color=3
// 起点 (0,0) 原色 c=1，DFS 遍历连通块 {(0,0),(0,1),(1,0)}
// (0,0) 贴上╱左边界 -> 染 3；(0,1) 贴上╱右边界 -> 染 3
// (1,0) 贴下╱左边界且右邻为异色 2 -> 染 3 => [[3,3],[3,2]]
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，其中 m、n 为网格行列数，每个单元格最多访问一次。
// - 空间复杂度：O(mn)，用于访问标记数组 vis 及递归调用栈。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<vector<int>> colorBorder(vector<vector<int>>& grid, int row, int col, int color) {
        int m = grid.size();
        int n = grid[0].size();
        bool vis[m][n];
        memset(vis, false, sizeof(vis));
        int dirs[5] = {-1, 0, 1, 0, -1};
        function<void(int, int, int)> dfs = [&](int i, int j, int c) {
            vis[i][j] = true;
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k];
                int y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    // 仅对未访问的同色邻居继续递归，避免已染色的边界格子干扰判断
                    if (!vis[x][y]) {
                        if (grid[x][y] == c) {
                            dfs(x, y, c);
                        } else {
                            // 相邻存在异色格子，当前格属于连通分量边界，染为目标色
                            grid[i][j] = color;
                        }
                    }
                } else {
                    // 相邻位置越界，说明当前格位于网格外缘，染为目标色
                    grid[i][j] = color;
                }
            }
        };
        dfs(row, col, grid[row][col]);
        return grid;
    }
};