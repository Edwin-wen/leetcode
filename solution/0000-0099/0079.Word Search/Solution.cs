// ============================================================================
// 79. 单词搜索 - 方法一：DFS(回溯)
//
// 【算法思路】
// 遍历二维网格的每个单元格 (i, j) 作为路径起点，发起深度优先搜索 dfs(i, j, k)，表示当前位置需匹配 word[k]。
// 若当前字符不等于 word[k] 直接剪枝返回 false；若已到达末尾 k == word.length - 1 且匹配，则返回 true。
// 为防止同一路径重复使用单元格，在向四邻方向搜索 k + 1 前先将 board[i][j] 暂设为 '0' 占位，四向均失败后还原字符回溯。
//
// 【图示推演】
// 以 board = [['A','B'],['S','F']], word = 「ABF」 为例：
// 1. 起点 (0,0)='A'==word[0] -> 置为 '0'，搜四邻
// 2. 右邻 (0,1)='B'==word[1] -> 置为 '0'，搜四邻
// 3. 下邻 (1,1)='F'==word[2] (k==len-1) -> 匹配成功，逐层返回 true
//
// 【复杂度分析】
// 时间复杂度：O(m * n * 3^k)，每次除去来向至多扩展 3 个方向，k 为单词长度；空间复杂度：O(min(mn, k))（递归栈）。
// ============================================================================

public class Solution {
    private int m;
    private int n;
    private char[][] board;
    private string word;

    public bool Exist(char[][] board, string word) {
        m = board.Length;
        n = board[0].Length;
        this.board = board;
        this.word = word;
        for (int i = 0; i < m; ++i) {
            // 枚举网格中每个位置作为单词搜索起点
            for (int j = 0; j < n; ++j) {
                if (dfs(i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private bool dfs(int i, int j, int k) {
        // 到达单词末位字符，直接返回匹配结果
        if (k == word.Length - 1) {
            return board[i][j] == word[k];
        }
        if (board[i][j] != word[k]) {
            return false;
        }
        // 将当前格临时改成 '0' 标记已访问，避免环路重复走
        char c = board[i][j];
        board[i][j] = '0';
        int[] dirs = { -1, 0, 1, 0, -1 };
        for (int u = 0; u < 4; ++u) {
            int x = i + dirs[u];
            int y = j + dirs[u + 1];
            // 四方向越界与未访问检查通过后继续匹配 k+1
            if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] != '0' && dfs(x, y, k + 1)) {
                return true;
            }
        }
        // 四向均无解时恢复原字符（回溯）
        board[i][j] = c;
        return false;
    }
}
