// clang-format off
// ============================================================================
// 2556. 二进制矩阵中翻转最多一次使路径不连通 - 方法二：两次显式栈
//
// 【算法思路】
// 核心思想与方法一相同：通过两次优先向下的深度优先搜索判断是否存在两条内部不相交的路径。
// 为避免在 m、n 较大时递归调用栈溢出，本方法使用显式栈模拟 DFS 过程：
// 每次弹出当前格子并置 0，为保持「先向下再向右」的探索顺序，先将右邻 (i, j+1) 入栈，再将下邻 (i+1, j) 入栈。
// 第一次搜索结束后恢复起终点为 1 并再搜一次，仅当两次均到达终点时返回 false。
//
// 【图示推演】
// 以 grid = [[1,1,1],[1,0,1],[1,1,1]] 为例：
//   第一次显式栈搜索（先压右再压下，故优先弹出下方）：走下边界到达 (2,2)，a = true
//   恢复 (0,0)=1, (2,2)=1 后第二次搜索：走 (0,0)->(0,1)->(0,2)->(1,2)->(2,2)，b = true
//   存在两条不相交路径，返回 !(a && b) = false。
//
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子最多被标记访问一次。
// 空间复杂度：O(mn)，显式栈在最坏情况下存储 O(mn) 个待访问坐标。
// ============================================================================
// clang-format on

class Solution {
    public boolean isPossibleToCutPath(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean a = dfs(grid, m, n);
        grid[0][0] = 1;
        // 恢复起终点后执行第二次搜索
        grid[m - 1][n - 1] = 1;
        boolean b = dfs(grid, m, n);
        return !(a && b);
    }

    private boolean dfs(int[][] grid, int m, int n) {
        // 使用一维整型数组模拟显式栈，以 i*n+j 压缩坐标
        int[] stk = new int[m * n * 2];
        int top = 0;
        stk[top++] = 0;
        while (top > 0) {
            int cur = stk[--top];
            int i = cur / n;
            int j = cur % n;
            if (i >= m || j >= n || grid[i][j] == 0) {
                continue;
            }
            grid[i][j] = 0;
            if (i == m - 1 && j == n - 1) {
                return true;
            }
            if (j + 1 < n) {
                // 先压入右邻，再压入下邻，保证出栈顺序优先向下
                stk[top++] = i * n + j + 1;
            }
            if (i + 1 < m) {
                stk[top++] = (i + 1) * n + j;
            }
        }
        return false;
    }
}
