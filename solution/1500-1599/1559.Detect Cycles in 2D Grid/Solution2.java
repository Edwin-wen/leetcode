// clang-format off
// ============================================================================
// 1559. 二维网格图中探测环 - 方法二：DFS
// 【算法思路】
// 1. 遍历网格中每个未访问格子，对其同字符连通块执行深度优先搜索（DFS）。
// 2. 递归参数携带当前坐标 (x, y) 与父节点坐标 (px, py)，跳过字符不同或等于父节点的邻居。
// 3. 若合法邻居已被访问过，或从该邻居继续递归返回 true，则说明存在环。
// 【图示推演】
// 以 2x2 同字符块 a-a ╱ a-a 为例：
//   dfs(0,0,-1,-1) -> 标记 (0,0) -> 进入 dfs(0,1,0,0)
//   dfs(0,1,0,0)   -> 标记 (0,1) -> 进入 dfs(1,1,0,1)
//   dfs(1,1,0,1)   -> 标记 (1,1) -> 进入 dfs(1,0,1,1)
//   dfs(1,0,1,1)   -> 邻居 (0,0) 非父节点且 vis[0][0]=true -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(mn)，空间复杂度：O(mn)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================
// clang-format on

class Solution {
    private char[][] grid;
    private boolean[][] vis;
    private final int[] dirs = {-1, 0, 1, 0, -1};
    private int m;
    private int n;

    public boolean containsCycle(char[][] grid) {
        this.grid = grid;
        m = grid.length;
        n = grid[0].length;
        vis = new boolean[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (!vis[i][j] && dfs(i, j, -1, -1)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(int x, int y, int px, int py) {
        // 标记当前格子为已访问
        vis[x][y] = true;
        for (int k = 0; k < 4; ++k) {
            int nx = x + dirs[k], ny = y + dirs[k + 1];
            if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                // 跳过字符不同或等于父节点的邻居
                if (grid[nx][ny] != grid[x][y] || (nx == px && ny == py)) {
                    continue;
                }
                // 已访问的非父邻居或递归探测到环均返回 true
                if (vis[nx][ny] || dfs(nx, ny, x, y)) {
                    return true;
                }
            }
        }
        return false;
    }
}
