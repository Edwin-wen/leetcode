// ============================================================================
// 3286. 穿越网格图的安全路径 - 方法一：BFS 最短路
// 【算法思路】
// 经过值为 1 的格子消耗 1 点健康值，经过值为 0 的格子不消耗。要以正健康值到达终点，等价于起点 (0, 0) 到终点 (m - 1, n - 1) 的最小健康值消耗严格小于 health。
// 定义 dist[i][j] 表示到达 (i, j) 的最小消耗，初始 dist[0][0] = grid[0][0]，使用队列 BFS（SPFA 松弛）：每当从 (x, y) 走到相邻格 (nx, ny) 能得到更小的消耗时，更新 dist[nx][ny] 并入队，最终判断 dist[m - 1][n - 1] < health。
// 【图示推演】
// 示例: grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5
// 起点 (0,0) 消耗 1 -> 经 (0,1)(耗2) -> (1,1)(耗2) -> (1,2)(耗3) -> (2,2)(耗4)
// 最小消耗 dist[2][2] = 4 < health(5) -> 返回 true
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 为网格行数和列数。
// ============================================================================

impl Solution {
    pub fn find_safe_walk(grid: Vec<Vec<i32>>, health: i32) -> bool {
        let m = grid.len();
        let n = grid[0].len();
        let inf: i32 = i32::MAX / 2;

        // dist[i][j] 记录到达 (i, j) 的最小健康值消耗
        let mut dist = vec![vec![inf; n]; m];
        dist[0][0] = grid[0][0];

        let mut q = std::collections::VecDeque::new();
        q.push_back((0usize, 0usize));

        let dirs = [(-1i32, 0i32), (1, 0), (0, -1), (0, 1)];

        while let Some((x, y)) = q.pop_front() {
            for (dx, dy) in dirs {
                let nx = x as i32 + dx;
                let ny = y as i32 + dy;

                if nx >= 0 && nx < m as i32 && ny >= 0 && ny < n as i32 {
                    let nx = nx as usize;
                    let ny = ny as usize;

                    let new_cost = dist[x][y] + grid[nx][ny];
                    // 若新路径消耗更小，则松弛 dist 并入队
                    if new_cost < dist[nx][ny] {
                        dist[nx][ny] = new_cost;
                        q.push_back((nx, ny));
                    }
                }
            }
        }

        // 终点最小消耗严格小于 health 则安全可达
        dist[m - 1][n - 1] < health
    }
}
