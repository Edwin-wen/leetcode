// clang-format off
// ============================================================================
// 934. 最短的桥 - 方法一：DFS + BFS
//
// 【算法思路】
// 矩阵中恰好存在两座由 1 构成的岛屿，要使它们连通，所需翻转 0 的最少次数等价于两座岛之间的最短曼哈顿拓展步数。
// 首先遍历矩阵找到第一座岛屿的任意一个陆地格子，通过 DFS 将整座岛屿的所有格子原地标记为 2（防止重复访问），同时全部加入队列 q。
// 随后以队列中整座第一岛屿的格子作为多源 BFS 的起点，按层向外扩散：遇到水域 0 则将其标记为 2 并入队；一旦首次碰到尚未标记的 1，说明已抵达第二座岛屿，当前扩散层数 ans 即为最短桥长。
//
// 【图示推演】
// 以 grid = [[0,1,0],[0,0,0],[0,0,1]] 为例：
// 1. 找到首个 1 在 (0,1)，DFS 标记为 2 并入队：q = [(0,1)]
//    矩阵变为 [[0,2,0],[0,0,0],[0,0,1]]
// 2. BFS 第 0 层扩张 (ans=0)：(0,1) 周围的 0 入队 (0,0), (1,1), (0,2) 并标为 2；ans -> 1
// 3. BFS 第 1 层扩张 (ans=1)：(1,1) 扩散到 (1,2),(2,1) 标为 2 入队；ans -> 2
// 4. BFS 第 2 层扩张 (ans=2)：(1,2) 或 (2,1) 触及 (2,2)==1（第二座岛），立即返回 ans = 2。
//
// 【复杂度分析】
// 时间复杂度：O(n^2)，空间复杂度：O(n^2)，其中 n 为方阵边长，每个格子至多被 DFS 和 BFS 各访问一次。
// ============================================================================
// clang-format on

class Solution {
    private int[] dirs = {-1, 0, 1, 0, -1};
    private Deque<int[]> q = new ArrayDeque<>();
    private int[][] grid;
    private int n;

    public int shortestBridge(int[][] grid) {
        this.grid = grid;
        n = grid.length;
        for (int i = 0, x = 1; i < n && x == 1; ++i) {
            for (int j = 0; j < n; ++j) {
                // 找到第一座岛屿的任意起点，DFS 染色并入队后结束扫描
                if (grid[i][j] == 1) {
                    dfs(i, j);
                    x = 0;
                    break;
                }
            }
        }
        int ans = 0;
        // 多源 BFS 按层扩散，遇 0 标记为 2 入队，遇 1 直接返回当前翻转次数
        while (true) {
            for (int i = q.size(); i > 0; --i) {
                var p = q.pollFirst();
                for (int k = 0; k < 4; ++k) {
                    int x = p[0] + dirs[k], y = p[1] + dirs[k + 1];
                    if (x >= 0 && x < n && y >= 0 && y < n) {
                        if (grid[x][y] == 1) {
                            return ans;
                        }
                        if (grid[x][y] == 0) {
                            grid[x][y] = 2;
                            q.offer(new int[] {x, y});
                        }
                    }
                }
            }
            ++ans;
        }
    }

    // DFS 递归标记整座第一岛屿并收集全部边界与内部格子
    private void dfs(int i, int j) {
        grid[i][j] = 2;
        q.offer(new int[] {i, j});
        for (int k = 0; k < 4; ++k) {
            int x = i + dirs[k], y = j + dirs[k + 1];
            if (x >= 0 && x < n && y >= 0 && y < n && grid[x][y] == 1) {
                dfs(x, y);
            }
        }
    }
}