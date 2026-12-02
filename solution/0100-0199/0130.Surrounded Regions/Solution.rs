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

impl Solution {
    pub fn solve(board: &mut Vec<Vec<char>>) {
        let m = board.len();
        let n = board[0].len();
        let dirs = vec![-1, 0, 1, 0, -1];

        fn dfs(
            board: &mut Vec<Vec<char>>,
            i: usize,
            j: usize,
            dirs: &Vec<i32>,
            m: usize,
            n: usize,
        ) {
            if i >= 0 && i < m && j >= 0 && j < n && board[i][j] == 'O' {
                // 将与边界连通的 'O' 标记为 '.'，负数下标强转为 usize 会溢出大于 m/n 从而被条件拦截
                board[i][j] = '.';
                for k in 0..4 {
                    dfs(
                        board,
                        ((i as i32) + dirs[k]) as usize,
                        ((j as i32) + dirs[k + 1]) as usize,
                        dirs,
                        m,
                        n,
                    );
                }
            }
        }

        // 对左右列和上下行边界单元格启动 DFS
        for i in 0..m {
            dfs(board, i, 0, &dirs, m, n);
            dfs(board, i, n - 1, &dirs, m, n);
        }
        for j in 0..n {
            dfs(board, 0, j, &dirs, m, n);
            dfs(board, m - 1, j, &dirs, m, n);
        }

        for i in 0..m {
            for j in 0..n {
                // 把 '.' 还原回 'O'，其余未标记的 'O' 修改为 'X'
                if board[i][j] == '.' {
                    board[i][j] = 'O';
                } else if board[i][j] == 'O' {
                    board[i][j] = 'X';
                }
            }
        }
    }
}
