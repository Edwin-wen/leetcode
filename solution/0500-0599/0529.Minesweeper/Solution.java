// clang-format off
// ============================================================================
// 529. 扫雷游戏 - 方法一：深度优先搜索 (DFS)
//
// 【算法思路】
// 根据扫雷规则对点击位置 click = (i, j) 进行一次搜索展开：若点击到未挖出的地雷 「M」，直接将其改为 「X」 并结束游戏。
// 若点击到空方块 「E」，先统计其八连通邻域内的地雷数量 cnt；若 cnt > 0，将其改为数字字符 cnt+'0' 并停止向周围扩展。
// 若 cnt == 0，必须先将当前格标为 「B」（兼作已访问标记以防死循环），再对八邻域内仍为 「E」 的格子递归执行 DFS。
//
// 【图示推演】
// 示例：board 含一个地雷 (1,2)=「M」，点击 (3,0)=「E」
// (3,0) 八邻无雷 -> 改为「B」-> 向相邻「E」递归：(2,0),(2,1),(3,1)...
// 到达 (2,1) 时检测到相邻 (1,2)=「M」，cnt=1 -> (2,1) 标为「1」并停止该分支递归
// 同理 (1,1),(0,1),(1,3),(0,3) 均标为「1」，未相邻地雷的连通区域全部标为「B」
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，每个格子至多被访问和修改一次，m、n 分别为矩阵的行数和列数。
// - 空间复杂度：O(m * n)，最坏情况下递归调用栈深度与连通空方块总数成正比。
// ============================================================================
// clang-format on

class Solution {
    private char[][] board;
    private int m;
    private int n;

    public char[][] updateBoard(char[][] board, int[] click) {
        m = board.length;
        n = board[0].length;
        this.board = board;
        int i = click[0], j = click[1];
        // 若点击位置为地雷，直接改为 「X」；否则从该点开始 DFS
        if (board[i][j] == 'M') {
            board[i][j] = 'X';
        } else {
            dfs(i, j);
        }
        return board;
    }

    private void dfs(int i, int j) {
        // 统计 (i, j) 周围 3x3 范围内的地雷数
        int cnt = 0;
        for (int x = i - 1; x <= i + 1; ++x) {
            for (int y = j - 1; y <= j + 1; ++y) {
                if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] == 'M') {
                    ++cnt;
                }
            }
        }
        // 周围有雷则写入地雷数；无雷则先置为 「B」 再向相邻 「E」 递归
        if (cnt > 0) {
            board[i][j] = (char) (cnt + '0');
        } else {
            board[i][j] = 'B';
            for (int x = i - 1; x <= i + 1; ++x) {
                for (int y = j - 1; y <= j + 1; ++y) {
                    if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] == 'E') {
                        dfs(x, y);
                    }
                }
            }
        }
    }
}