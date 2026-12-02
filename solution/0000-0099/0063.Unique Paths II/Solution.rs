// ============================================================================
// 63. 不同路径 II - 方法一：记忆化搜索
//
// 【算法思路】
// 设 dfs(i, j) 表示从位置 (i, j) 走到右下角 (m - 1, n - 1) 的合法路径数。
// 若越界或当前位置为障碍物（obstacleGrid[i][j] == 1），路径数为 0；若已到达终点，返回 1。
// 否则从下方 dfs(i + 1, j) 与右方 dfs(i, j + 1) 汇总路径数，并用缓存表 f[i][j] 记录结果避免重复计算。
//
// 【图示推演】
// 以 obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]] 为例：
// dfs(0,0) -> dfs(1,0) + dfs(0,1)
//   dfs(1,0): 下(2,0)->(2,1)->(2,2)[1] + 右(1,1)[障碍:0] = 1
//   dfs(0,1): 下(1,1)[障碍:0] + 右(0,2)->(1,2)->(2,2)[1] = 1
// 汇总：dfs(0,0) = 1 + 1 = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子至多被记忆化计算一次；空间复杂度：O(mn)，用于记忆化表和递归栈。
// ============================================================================

impl Solution {
    pub fn unique_paths_with_obstacles(obstacle_grid: Vec<Vec<i32>>) -> i32 {
        let m = obstacle_grid.len();
        let n = obstacle_grid[0].len();
        // 创建 m x n 记忆化矩阵，-1 表示未计算
        let mut f = vec![vec![-1; n]; m];
        Self::dfs(0, 0, &obstacle_grid, &mut f)
    }

    fn dfs(i: usize, j: usize, obstacle_grid: &Vec<Vec<i32>>, f: &mut Vec<Vec<i32>>) -> i32 {
        let m = obstacle_grid.len();
        let n = obstacle_grid[0].len();
        // 越界或当前位置为障碍物时返回 0
        if i >= m || j >= n || obstacle_grid[i][j] == 1 {
            return 0;
        }
        // 到达右下角时返回 1（需先于此检查障碍以防终点本身有障碍）
        if i == m - 1 && j == n - 1 {
            return 1;
        }
        // 若已缓存则直接复用结果
        if f[i][j] != -1 {
            return f[i][j];
        }
        // 递归求解下方与右方，并将和存入 f[i][j]
        let down = Self::dfs(i + 1, j, obstacle_grid, f);
        let right = Self::dfs(i, j + 1, obstacle_grid, f);
        f[i][j] = down + right;
        f[i][j]
    }
}
