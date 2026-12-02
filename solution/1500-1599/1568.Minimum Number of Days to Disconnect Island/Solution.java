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
    private static final int[] DIRS = new int[] {-1, 0, 1, 0, -1};
    private int[][] grid;
    private int m;
    private int n;

    public int minDays(int[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        // 初始已处于分离状态，直接返回 0
        if (count() != 1) {
            return 0;
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    // 尝试移除单块陆地，验证是否能在 1 天内分离
                    grid[i][j] = 0;
                    if (count() != 1) {
                        return 1;
                    }
                    grid[i][j] = 1;
                }
            }
        }
        return 2;
    }

    private int count() {
        int cnt = 0;
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid[i][j] == 1) {
                    dfs(i, j);
                    ++cnt;
                }
            }
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // DFS 结束后将标记 2 还原为陆地 1
                if (grid[i][j] == 2) {
                    grid[i][j] = 1;
                }
            }
        }
        return cnt;
    }

    private void dfs(int i, int j) {
        grid[i][j] = 2;
        for (int k = 0; k < 4; ++k) {
            int x = i + DIRS[k], y = j + DIRS[k + 1];
            if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] == 1) {
                dfs(x, y);
            }
        }
    }
}