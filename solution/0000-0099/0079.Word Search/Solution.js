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

function exist(board, word) {
    const [m, n] = [board.length, board[0].length];
    const dirs = [-1, 0, 1, 0, -1];
    const dfs = (i, j, k) => {
        // 匹配至单词末位字符时直接判定是否相等
        if (k === word.length - 1) {
            return board[i][j] === word[k];
        }
        // 字符不匹配直接剪枝
        if (board[i][j] !== word[k]) {
            return false;
        }
        const c = board[i][j];
        // 用 '0' 原地占格表示已访问，四方向失败后复原字符
        board[i][j] = '0';
        for (let u = 0; u < 4; ++u) {
            const [x, y] = [i + dirs[u], j + dirs[u + 1]];
            const ok = x >= 0 && x < m && y >= 0 && y < n;
            if (ok && board[x][y] !== '0' && dfs(x, y, k + 1)) {
                return true;
            }
        }
        board[i][j] = c;
        return false;
    };
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            // 从网格每个坐标尝试启动搜索
            if (dfs(i, j, 0)) {
                return true;
            }
        }
    }
    return false;
}
