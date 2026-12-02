// ============================================================================
// 1559. 二维网格图中探测环 - 方法二：DFS
// 【算法思路】
// 1. 遍历网格中每个未访问格子，对其同字符连通块执行深度优先搜索（DFS）。
// 2. 递归参数携带当前坐标 (x, y) 与父节点坐标 (px, py)，跳过字符不同或等于父节点的邻居。
// 3. 若合法邻居已被访问过，或从该邻居继续递归返回 true，则说明存在环。
// 【图示推演】
// 以 2x2 同字符块 a-a ╱ a-a 为例：
//   dfs(0,0,-1,-1) -> 标记 (0,0) -> 进入 dfs(0,1,0,0)
//   dfs(0,1,0,0)   -> 标记 (0,1) -> 进入 dfs(1,1,0,1)
//   dfs(1,1,0,1)   -> 标记 (1,1) -> 进入 dfs(1,0,1,1)
//   dfs(1,0,1,1)   -> 邻居 (0,0) 非父节点且 vis[0][0]=true -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(mn)，空间复杂度：O(mn)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================

impl Solution {
    pub fn contains_cycle(grid: Vec<Vec<char>>) -> bool {
        let m = grid.len();
        let n = grid[0].len();
        let mut vis = vec![vec![false; n]; m];
        let dirs = vec![-1, 0, 1, 0, -1];

        fn dfs(
            x: usize,
            y: usize,
            px: isize,
            py: isize,
            grid: &Vec<Vec<char>>,
            vis: &mut Vec<Vec<bool>>,
            dirs: &Vec<isize>,
        ) -> bool {
            // 标记当前格子已访问
            vis[x][y] = true;
            for k in 0..4 {
                let nx = (x as isize + dirs[k]) as usize;
                let ny = (y as isize + dirs[k + 1]) as usize;
                if nx < grid.len() && ny < grid[0].len() {
                    // 过滤字符不同或回到父节点的邻居
                    if grid[nx][ny] != grid[x][y] || (nx as isize == px && ny as isize == py) {
                        continue;
                    }
                    // 若非父邻居已访问或递归找到环则返回 true
                    if vis[nx][ny] || dfs(nx, ny, x as isize, y as isize, grid, vis, dirs) {
                        return true;
                    }
                }
            }
            false
        }

        for i in 0..m {
            for j in 0..n {
                if !vis[i][j] && dfs(i, j, -1, -1, &grid, &mut vis, &dirs) {
                    return true;
                }
            }
        }
        false
    }
}
