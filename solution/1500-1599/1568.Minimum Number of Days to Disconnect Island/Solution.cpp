// clang-format off
// ============================================================================
// 1568. 使陆地分离的最少天数 - 方法一：脑筋急转弯
// 【算法思路】
// 1. 任意连通岛屿都存在至少一个角落陆地（相邻陆地不超过 2 块），将其周围至多 2 块陆地变为水即可使岛屿分离，因此答案只可能是 0、1 或 2。
// 2. 先用 DFS 统计当前岛屿数量 count()：若 count() != 1，说明陆地已经分离（0 座或多座岛），直接返回 0。
// 3. 否则枚举每一块陆地临时改为水并重新计数，若出现 count() != 1 则返回 1；若全部尝试后仍为 1 座岛，返回 2。
// 【图示推演】
// 以 grid = [[0,1,1,0],[0,1,1,0],[0,0,0,0]] 为例：
//   初始 count() = 1（一座 2x2 岛屿），不能 0 天分离
//   依次尝试挖掉 4 块陆地中的任意 1 块，剩余 3 块仍连通（count() == 1）
//   无法 1 天分离 -> 必然可在 2 天内分离，返回 2
// 【复杂度分析】
// 时间复杂度：O(m^2 * n^2)，空间复杂度：O(mn)，其中 m、n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
public:
    const vector<int> dirs = {-1, 0, 1, 0, -1};
    int m, n;

    int minDays(vector<vector<int>>& grid) {
        m = grid.size(), n = grid[0].size();
        // 初始不是恰好一座岛，0 天即已分离
        if (count(grid) != 1) {
            return 0;
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    // 枚举将单块陆地临时变为水，检查是否能 1 天分离
                    grid[i][j] = 0;
                    if (count(grid) != 1) {
                        return 1;
                    }
                    grid[i][j] = 1;
                }
            }
        }
        return 2;
    }

    int count(vector<vector<int>>& grid) {
        int cnt = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    dfs(i, j, grid);
                    ++cnt;
                }
            }
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 将 DFS 临时标记的 2 还原为 1，以便下次计数
                if (grid[i][j] == 2) {
                    grid[i][j] = 1;
                }
            }
        }
        return cnt;
    }

    void dfs(int i, int j, vector<vector<int>>& grid) {
        grid[i][j] = 2;
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                dfs(x, y, grid);
            }
        }
    }
};