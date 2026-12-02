// ============================================================================
// 1091. 二进制矩阵中的最短路径 - 方法一：BFS
//
// 【算法思路】
// 矩阵中每个合法单元格之间移动代价均为 1，求从左上角 (0, 0) 到右下角 (n - 1, n - 1) 的八方向最短畅通路径，适合采用广度优先搜索（BFS）。
// 按层向外扩展搜索，首次抵达终点时的层数（经过的单元格总数）即为最短路径长度；直接原地将已访问的 0 改为 1 以省去额外 visited 数组。
//
// 【图示推演】
// grid = [[0,0,0],[1,1,0],[1,1,0]], n = 3
// 第 1 层：[(0,0)] -> 八邻域可扩展 (0,1)
// 第 2 层：[(0,1)] -> 八邻域可扩展 (0,2), (1,2)
// 第 3 层：[(0,2), (1,2)] -> 扩展至 (2,2)
// 第 4 层：弹出 (2,2) == (n-1,n-1)，返回路径长度 4
//
// 【复杂度分析】
// 时间复杂度 O(n^2)，空间复杂度 O(n^2)，其中 n 为矩阵边长。
//
// 【语言实现说明】
// 出队时再检查并标记 grid[i][j] = 1（而非入队前标记），从而自然覆盖起点 grid[0][0] == 1 的阻塞情况。
// ============================================================================

use std::collections::VecDeque;
impl Solution {
    pub fn shortest_path_binary_matrix(mut grid: Vec<Vec<i32>>) -> i32 {
        let n = grid.len();
        let mut queue = VecDeque::new();
        queue.push_back([0, 0]);
        let mut res = 0;
        // 按层开展 BFS，每进入新的一层步数 res 自增 1
        while !queue.is_empty() {
            res += 1;
            for _ in 0..queue.len() {
                let [i, j] = queue.pop_front().unwrap();
                // 出队时判重或判定起点障碍，已标记为 1 则跳过
                if grid[i][j] == 1 {
                    continue;
                }
                if i == n - 1 && j == n - 1 {
                    return res;
                }
                // 将当前出队格原地置 1 标记为已访问，再尝试扩展八邻域
                grid[i][j] = 1;
                for x in -1..=1 {
                    for y in -1..=1 {
                        let x = x + (i as i32);
                        let y = y + (j as i32);
                        if x < 0 || x == (n as i32) || y < 0 || y == (n as i32) {
                            continue;
                        }
                        queue.push_back([x as usize, y as usize]);
                    }
                }
            }
        }
        -1
    }
}
