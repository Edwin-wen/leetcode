// clang-format off
// ============================================================================
// 1905. 统计子岛屿 - 方法二：显式栈迭代 DFS
//
// 【算法思路】
// 与方法一逻辑相同，但使用显式栈（vector / ArrayDeque / list）代替系统递归调用栈遍历 grid2 的连通块，避免 500 x 500 网格中出现超长蛇形岛屿导致递归栈溢出。
// 遇到 grid2[i][j] == 1 时将其置 0 并压栈，循环弹栈并用 ok &= grid1[a][b] 记录合法性，同时将四邻中未访问的陆地置 0 入栈，遍历完整个连通块后将 ok 累加到答案。
//
// 【图示推演】
// 起点 (i,j) 置 0 入栈, ok = 1
// 弹栈 (a,b) -> ok &= grid1[a][b] -> 四邻中 grid2[x][y]==1 者置 0 并压栈
// 栈空时整座岛遍历完毕 -> ans += ok
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，每个格子最多入栈和出栈各一次。
// - 空间复杂度：O(m * n)，显式栈最多存储所有陆地格子。
// ============================================================================
// clang-format on

class Solution {
    public int countSubIslands(int[][] grid1, int[][] grid2) {
        int m = grid1.length, n = grid1[0].length;
        int ans = 0;
        int[] dirs = {-1, 0, 1, 0, -1};
        Deque<int[]> stk = new ArrayDeque<>();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                if (grid2[i][j] == 1) {
                    // 使用显式栈 flood 遍历 grid2 中的每座岛屿
                    ans += flood(grid1, grid2, stk, dirs, i, j);
                }
            }
        }
        return ans;
    }

    private int flood(int[][] grid1, int[][] grid2, Deque<int[]> stk, int[] dirs, int i, int j) {
        int m = grid1.length, n = grid1[0].length;
        int ok = 1;
        grid2[i][j] = 0;
        stk.push(new int[] {i, j});
        while (!stk.isEmpty()) {
            int[] cur = stk.pop();
            i = cur[0];
            j = cur[1];
            // 按位与记录该岛屿所有格子是否均在 grid1 中
            ok &= grid1[i][j];
            for (int k = 0; k < 4; ++k) {
                int x = i + dirs[k], y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n && grid2[x][y] == 1) {
                    // 相邻陆地先置 0 再压栈，避免重复访问
                    grid2[x][y] = 0;
                    stk.push(new int[] {x, y});
                }
            }
        }
        return ok;
    }
}
