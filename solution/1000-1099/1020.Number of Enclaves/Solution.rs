// ============================================================================
// 1020. 飞地的数量 - 方法一：DFS
//
// 【算法思路】
// 飞地是指无法通过移动离开网格边界的陆地单元格，其补集恰为「与网格四条边界连通的陆地单元格」。
// 因此从网格的上、下、左、右四条边界上的每一个陆地（值为 1）出发，执行深度优先搜索（DFS），将所有可达的陆地原地淹没标记为 0。
// 四条边界全部处理完毕后，网格中仍然保持为 1 的单元格均无法到达边界，统计剩余 1 的总数即为飞地数量。
//
// 【图示推演】
// 以 grid = [[0,0,0,0],[1,0,1,0],[0,1,1,0],[0,0,0,0]] 为例：
// 边界上的陆地仅有 (1, 0)：
// DFS((1,0)) 将 grid[1][0] 标为 0，其上下左右均无 1。
// 最终网格剩余的 1 位于 (1,2), (2,1), (2,2)，共 3 个。
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个单元格最多被访问并淹没一次。
// 空间复杂度：O(m * n)，最坏情况下递归调用栈深度为 m * n。
// ============================================================================

impl Solution {
    pub fn num_enclaves(mut grid: Vec<Vec<i32>>) -> i32 {
        let m = grid.len();
        let n = grid[0].len();
        let dirs = [-1, 0, 1, 0, -1];

        fn dfs(grid: &mut Vec<Vec<i32>>, i: usize, j: usize, dirs: &[i32; 5]) {
            // 将可到达边界的陆地标记为 0
            grid[i][j] = 0;
            for k in 0..4 {
                let (x, y) = (i as i32 + dirs[k], j as i32 + dirs[k + 1]);
                // 利用 get_mut 安全检查邻格是否在边界内且值为 1
                if let Some(row) = grid.get_mut(x as usize) {
                    if let Some(&mut 1) = row.get_mut(y as usize) {
                        dfs(grid, x as usize, y as usize, dirs);
                    }
                }
            }
        }

        // 沿上下边界的陆地单元格发起 DFS
        for j in 0..n {
            if grid[0][j] == 1 {
                dfs(&mut grid, 0, j, &dirs);
            }
            if grid[m - 1][j] == 1 {
                dfs(&mut grid, m - 1, j, &dirs);
            }
        }

        // 沿左右边界的陆地单元格发起 DFS
        for i in 0..m {
            if grid[i][0] == 1 {
                dfs(&mut grid, i, 0, &dirs);
            }
            if grid[i][n - 1] == 1 {
                dfs(&mut grid, i, n - 1, &dirs);
            }
        }

        // 统计网格中残留的陆地 1 的数量
        grid.into_iter().flatten().filter(|&x| x == 1).count() as i32
    }
}
