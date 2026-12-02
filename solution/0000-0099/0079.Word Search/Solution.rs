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
//
// 【语言实现说明】
// 由于入参 board 为只读引用 &Vec<Vec<char>>，Rust 版本不原地修改网格，而是额外维护布尔矩阵 vis 记录当前路径已访问的格子，空间复杂度为 O(mn)。
// ============================================================================

impl Solution {
    fn dfs(
        i: usize,
        j: usize,
        c: usize,
        word: &[u8],
        board: &Vec<Vec<char>>,
        vis: &mut Vec<Vec<bool>>,
    ) -> bool {
        // 当前位置字符不匹配则剪枝返回 false
        if (board[i][j] as u8) != word[c] {
            return false;
        }
        // 前面已确认匹配，若此时已是末位字符则搜索成功
        if c == word.len() - 1 {
            return true;
        }
        // 标记当前格已在路径中，防止重复访问
        vis[i][j] = true;
        let dirs = [[-1, 0], [0, -1], [1, 0], [0, 1]];
        for [x, y] in dirs.into_iter() {
            let i = x + (i as i32);
            let j = y + (j as i32);
            if i < 0 || i == (board.len() as i32) || j < 0 || j == (board[0].len() as i32) {
                continue;
            }
            let (i, j) = (i as usize, j as usize);
            // 坐标合法且未访问时向下一字符递归
            if !vis[i][j] && Self::dfs(i, j, c + 1, word, board, vis) {
                return true;
            }
        }
        // 四向搜索均失败后清除访问标记（回溯）
        vis[i][j] = false;
        false
    }

    pub fn exist(board: Vec<Vec<char>>, word: String) -> bool {
        let m = board.len();
        let n = board[0].len();
        let word = word.as_bytes();
        let mut vis = vec![vec![false; n]; m];
        for i in 0..m {
            for j in 0..n {
                if Self::dfs(i, j, 0, word, &board, &mut vis) {
                    return true;
                }
            }
        }
        false
    }
}
