// ============================================================================
// 1559. 二维网格图中探测环 - 方法一：BFS
// 【算法思路】
// 1. 遍历网格中每个未访问的格子作为起点，对其所在的同字符连通块进行广度优先搜索（BFS）。
// 2. 队列中同时记录当前坐标 (x, y) 及其父节点坐标 (px, py)，避免立刻走回上一步的格子形成假环。
// 3. 若当前格子的同字符邻居不是父节点且已被访问过，说明连通块中存在长度 >= 4 的环，直接返回 true。
// 【图示推演】
// 以 2x2 同字符块 a-a ╱ a-a 为例：
//   起点 (0,0) 入队，父 (-1,-1)，vis[0][0]=true
//   扩展出 (0,1) 父 (0,0) 与 (1,0) 父 (0,0)，均标记已访问
//   扩展 (0,1) 得 (1,1) 父 (0,1)，标记已访问
//   扩展 (1,0) 时访问邻居 (1,1)：非父节点且已访问 -> 探测到环，返回 true
// 【复杂度分析】
// 时间复杂度：O(mn)，空间复杂度：O(mn)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================

impl Solution {
    pub fn contains_cycle(grid: Vec<Vec<char>>) -> bool {
        let m = grid.len();
        let n = grid[0].len();
        let mut vis = vec![vec![false; n]; m];
        let dirs = vec![-1, 0, 1, 0, -1];

        for i in 0..m {
            for j in 0..n {
                if !vis[i][j] {
                    // 起点入栈并记录父坐标 (-1, -1)
                    let mut q = vec![(i as isize, j as isize, -1, -1)];
                    vis[i][j] = true;

                    while !q.is_empty() {
                        let (x, y, px, py) = q.pop().unwrap();

                        for k in 0..4 {
                            let nx = x + dirs[k];
                            let ny = y + dirs[k + 1];
                            if nx >= 0 && nx < m as isize && ny >= 0 && ny < n as isize {
                                let nx = nx as usize;
                                let ny = ny as usize;
                                // 跳过字符不同或回到父节点的方向
                                if grid[nx][ny] != grid[x as usize][y as usize]
                                    || (nx == px as usize && ny == py as usize)
                                {
                                    continue;
                                }
                                // 命中已访问的非父邻居，探测到环
                                if vis[nx][ny] {
                                    return true;
                                }
                                q.push((nx as isize, ny as isize, x, y));
                                vis[nx][ny] = true;
                            }
                        }
                    }
                }
            }
        }
        false
    }
}
