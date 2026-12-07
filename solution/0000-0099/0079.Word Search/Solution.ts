// ============================================================================
// 79. 单词搜索 - 方法一：DFS(回溯)
//
// 【题目描述】
// 给定一个 m x n 二维字符网格 board 和一个字符串单词 word 。如果 word 存在于网格中，返回 true ；否则，返回 false 。
//
// 单词必须按照字母顺序，通过相邻的单元格内的字母构成，其中“相邻”单元格是那些水平相邻或垂直相邻的单元格。同一个单元格内的字母不允许被重复使用。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：board = [['A','B','C','E'],['S','F','C','S'],['A','D','E','E']], word = "ABCCED"
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：board = [['A','B','C','E'],['S','F','C','S'],['A','D','E','E']], word = "SEE"
// 输出：true
//
// 示例 3：
//
// [图示见题面]
//
// 输入：board = [['A','B','C','E'],['S','F','C','S'],['A','D','E','E']], word = "ABCB"
// 输出：false
//
// 提示：
//
// - m == board.length
//
// - n = board[i].length
//
// - 1 <= m, n <= 6
//
// - 1 <= word.length <= 15
//
// - board 和 word 仅由大小写英文字母组成
//
// 进阶：你可以使用搜索剪枝的技术来优化解决方案，使其在 board 更大的情况下可以更快解决问题？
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

function exist(board: string[][], word: string): boolean {
    const [m, n] = [board.length, board[0].length];
    const dirs = [-1, 0, 1, 0, -1];
    const dfs = (i: number, j: number, k: number): boolean => {
        // 到达单词最后一个字符，返回是否匹配
        if (k === word.length - 1) {
            return board[i][j] === word[k];
        }
        // 当前字符不符合 word[k]，提前结束该分支
        if (board[i][j] !== word[k]) {
            return false;
        }
        const c = board[i][j];
        // 原地标记为 '0' 避免走回头路，失败后还原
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
            // 枚举每个单元格作为起点尝试搜索
            if (dfs(i, j, 0)) {
                return true;
            }
        }
    }
    return false;
}
