// clang-format off
// ============================================================================
// 130. 被围绕的区域 - 方法一：DFS
//
// 【算法思路】
// 正面判断内部某个 'O' 区域是否完全被 'X' 包围较繁琐，逆向思考可知：任何未被围绕的 'O' 必然直接或间接与矩阵四条边界上的某个 'O' 连通。
// 因此先从四条边界上的所有 'O' 出发执行深度优先搜索（DFS），将所有能到达的 'O' 临时标记为占位符 '.'。
// 搜索结束后遍历整个矩阵：仍为 'O' 的格点说明与边界不连通（即被围绕），全部改为 'X'；而占位符 '.' 说明与边界连通，恢复为 'O'。
//
// 【图示推演】
// 示例：board 4x4
// X X X X      X X X X      X X X X
// X O O X  =>  X O O X  =>  X X X X
// X X O X      X X O X      X X X X
// X O X X      X . X X      X O X X
// (原矩阵)   (边界DFS标.)  (.->O, O->X)
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，每个单元格最多被 DFS 标记和最终扫描各访问一次。
// - 空间复杂度：O(m * n)，最坏情况下 DFS 递归栈深度可达 m * n。
// ============================================================================
// clang-format on

class Solution {
    private final int[] dirs = {-1, 0, 1, 0, -1};
    private char[][] board;
    private int m;
    private int n;

    public void solve(char[][] board) {
        m = board.length;
        n = board[0].length;
        this.board = board;
        // 依次从左右边界和上下边界的所有 'O' 开始 DFS
        for (int i = 0; i < m; ++i) {
            dfs(i, 0);
            dfs(i, n - 1);
        }
        for (int j = 0; j < n; ++j) {
            dfs(0, j);
            dfs(m - 1, j);
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 保护标记 '.' 还原为 'O'，内部未被标记的 'O' 捕获为 'X'
                if (board[i][j] == '.') {
                    board[i][j] = 'O';
                } else if (board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }
    }

    private void dfs(int i, int j) {
        if (i < 0 || i >= m || j < 0 || j >= n || board[i][j] != 'O') {
            return;
        }
        // 染色为 '.' 后继续递归上下左右四个方向
        board[i][j] = '.';
        for (int k = 0; k < 4; ++k) {
            dfs(i + dirs[k], j + dirs[k + 1]);
        }
    }
}