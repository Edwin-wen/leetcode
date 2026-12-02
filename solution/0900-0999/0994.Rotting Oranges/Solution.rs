// ============================================================================
// 994. 腐烂的橘子 - 方法一：BFS
// 【算法思路】
// 腐烂橘子每分钟同时向四周扩散，属于典型的多源广度优先搜索（无权图最短路）问题。
// 先扫描网格统计新鲜橘子总数 cnt，并将所有初始腐烂橘子坐标入队；随后按层进行 BFS，每层代表经过 1 分钟，将相邻新鲜橘子置为 2 并入队、递减 cnt；当 cnt 归零时直接返回当前分钟数，若队列清空仍有新鲜橘子则返回 -1。
// 【图示推演】
// 示例：grid = [[2,1,1],[1,1,0],[0,1,1]]，初始 cnt = 6，队列 = [(0,0)]
//   第 1 分钟：感染 (0,1), (1,0)，剩余 cnt = 4
//   第 2 分钟：感染 (0,2), (1,1)，剩余 cnt = 2
//   第 3 分钟：感染 (2,1)，剩余 cnt = 1
//   第 4 分钟：感染 (2,2)，cnt = 0 -> 返回 4
// 【复杂度分析】
// 时间复杂度：O(mn)，每个单元格至多入队一次。空间复杂度：O(mn)。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn oranges_rotting(mut grid: Vec<Vec<i32>>) -> i32 {
        let m = grid.len();
        let n = grid[0].len();
        let mut q = VecDeque::new();
        let mut cnt = 0;
        for i in 0..m {
            for j in 0..n {
                // 统计新鲜橘子数并将所有初始腐烂橘子入队
                if grid[i][j] == 1 {
                    cnt += 1;
                } else if grid[i][j] == 2 {
                    q.push_back((i, j));
                }
            }
        }

        let dirs = [-1, 0, 1, 0, -1];
        // 按分钟层级执行多源 BFS 扩散
        for ans in 1.. {
            if q.is_empty() || cnt == 0 {
                break;
            }
            let mut size = q.len();
            for _ in 0..size {
                let (x, y) = q.pop_front().unwrap();
                for d in 0..4 {
                    let nx = x as isize + dirs[d] as isize;
                    let ny = y as isize + dirs[d + 1] as isize;
                    if nx >= 0 && nx < m as isize && ny >= 0 && ny < n as isize {
                        let nx = nx as usize;
                        let ny = ny as usize;
                        if grid[nx][ny] == 1 {
                            grid[nx][ny] = 2;
                            q.push_back((nx, ny));
                            cnt -= 1;
                            // 新鲜橘子全部腐烂时提前返回当前分钟数
                            if cnt == 0 {
                                return ans;
                            }
                        }
                    }
                }
            }
        }
        if cnt > 0 {
            -1
        } else {
            0
        }
    }
}
