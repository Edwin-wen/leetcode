// ============================================================================
// 289. 生命游戏 - 方法二：辅助矩阵统计八邻活细胞数
//
// 【算法思路】
// 为了避免就地修改破坏未处理格子的原始状态，额外开辟一个与原面板等大的计数矩阵 weight_vec。
// 第一遍遍历原面板，每遇到一个活细胞（board[i][j] != 0），就向其八个合法邻居在 weight_vec 中各累加 1；这样 weight_vec[i][j] 恰好记录了格子 (i, j) 周围的活细胞总数。
// 第二遍遍历结合原状态与 weight_vec[i][j] 应用康威生命游戏四条规则：活细胞周围活数 < 2 或 > 3 则死；死细胞周围活数 == 3 则复活。
//
// 【图示推演】
// 示例：board = [[1, 1], [1, 0]]
// 第一遍活细胞广播贡献：
//   (0,0)=1, (0,1)=1, (1,0)=1 分别给邻居加 1 -> weight_vec = [[2, 2], [2, 3]]
// 第二遍按规则更新：
//   (0,0),(0,1),(1,0) 原为 1 且邻数=2 -> 保持 1
//   (1,1) 原为 0 且邻数=3 -> 复活为 1 -> 结果 [[1, 1], [1, 1]]
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，遍历网格统计邻域贡献与更新状态各需 O(mn)。
// - 空间复杂度：O(mn)，使用了等大小的辅助计数二维数组 weight_vec。
// ============================================================================

const DIR: [(i32, i32); 8] = [
    (-1, 0),
    (1, 0),
    (0, -1),
    (0, 1),
    (-1, -1),
    (-1, 1),
    (1, -1),
    (1, 1),
];

impl Solution {
    #[allow(dead_code)]
    pub fn game_of_life(board: &mut Vec<Vec<i32>>) {
        let n = board.len();
        let m = board[0].len();
        let mut weight_vec: Vec<Vec<i32>> = vec![vec![0; m]; n];

        // Initialize the weight vector
        // 第一遍扫描所有活细胞，向其 8 个邻格累加活细胞计数
        for i in 0..n {
            for j in 0..m {
                if board[i][j] == 0 {
                    continue;
                }
                for (dx, dy) in DIR {
                    let x = (i as i32) + dx;
                    let y = (j as i32) + dy;
                    if Self::check_bounds(x, y, n as i32, m as i32) {
                        weight_vec[x as usize][y as usize] += 1;
                    }
                }
            }
        }

        // Update the board
        // 第二遍依据辅助矩阵 weight_vec 中的邻域活数更新面板
        for i in 0..n {
            for j in 0..m {
                // 周围活细胞少于 2 或多于 3 时死亡；死细胞邻数为 3 时复活
                if weight_vec[i][j] < 2 {
                    board[i][j] = 0;
                } else if weight_vec[i][j] <= 3 {
                    if board[i][j] == 0 && weight_vec[i][j] == 3 {
                        board[i][j] = 1;
                    }
                } else {
                    board[i][j] = 0;
                }
            }
        }
    }

    #[allow(dead_code)]
    fn check_bounds(i: i32, j: i32, n: i32, m: i32) -> bool {
        i >= 0 && i < n && j >= 0 && j < m
    }
}
