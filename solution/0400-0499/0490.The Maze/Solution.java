// clang-format off
// ============================================================================
// 490. 迷宫 - 方法一：深度优先搜索（DFS）
//
// 【算法思路】
// 球一旦滚出就会沿着同一方向持续前进直到撞墙或边界停下，中间路过的格子不能作为转弯点，因此只需以「可停靠格子」作为状态节点做 DFS。
// 从起点出发，若当前停靠点已访问则剪枝返回；否则标记 vis[i][j] = true，沿四个方向一直模拟滚动到墙前得到新停靠点并递归搜索，最终判断终点是否被访问。
//
// 【图示推演】
// 球从 (i, j) 向方向 (a, b) 滚动：
// (i, j) --[持续满足 maze[x+a][y+b]==0]--> ... --> 停靠点 (x, y)（前方是墙或越界）
// 仅对停靠点 (x, y) 标记 vis 并继续向四向递归，不标记途中经过的空格
// 若某次停靠点恰好为 destination，则 vis[dest] 置 true
//
// 【复杂度分析】
// 时间复杂度 O(mn(m + n))，空间复杂度 O(mn)。
// ============================================================================
// clang-format on

class Solution {
    private boolean[][] vis;
    private int[][] maze;
    private int[] d;
    private int m;
    private int n;

    public boolean hasPath(int[][] maze, int[] start, int[] destination) {
        m = maze.length;
        n = maze[0].length;
        d = destination;
        this.maze = maze;
        vis = new boolean[m][n];
        dfs(start[0], start[1]);
        return vis[d[0]][d[1]];
    }

    private void dfs(int i, int j) {
        // 跳过已访问的停靠点，避免状态环路
        if (vis[i][j]) {
            return;
        }
        vis[i][j] = true;
        if (i == d[0] && j == d[1]) {
            return;
        }
        int[] dirs = {-1, 0, 1, 0, -1};
        for (int k = 0; k < 4; ++k) {
            int x = i, y = j;
            int a = dirs[k], b = dirs[k + 1];
            // 沿当前方向一直滚动到下一格是墙或越界为止
            while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] == 0) {
                x += a;
                y += b;
            }
            // 在停靠位置 (x, y) 继续递归搜索
            dfs(x, y);
        }
    }
}