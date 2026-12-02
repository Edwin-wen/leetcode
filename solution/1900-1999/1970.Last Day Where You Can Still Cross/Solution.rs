// ============================================================================
// 1970. 你能穿过矩阵的最后一天 - 方法一：二分查找 + BFS
//
// 【算法思路】
// 1. 陆地逐日被淹没，连通性具有单调性：若第 k 天能从顶行走到低行，则任意早于 k 的天数均可到达。
// 2. 在天数范围 [1, row * col] 上二分查找满足条件的最大天数 mid。
// 3. 判定函数 check(k)：将前 k 天被淹没的格子标记为水域 1，将顶行所有仍为陆地 0 的格子入队进行多源 BFS，若能到达底行（x == row - 1）则返回 true。
//
// 【图示推演】
// 示例：row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
//   二分 mid = 2：淹没 (0,0) 和 (1,0)，右列 (0,1)->(1,1) 仍连通 -> 可行，l = 2
//   二分 mid = 3：再淹没 (0,1)，顶行全为水 -> 不可行，r = 2
//   收敛返回 l = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，其中 m、n 为矩阵行列数，二分 O(log(mn)) 次，每次 BFS 耗时 O(mn)。
// 空间复杂度：O(mn)，用于存储网格与 BFS 队列。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn latest_day_to_cross(row: i32, col: i32, cells: Vec<Vec<i32>>) -> i32 {
        let mut l: i32 = 1;
        let mut r: i32 = cells.len() as i32;
        let m = row as usize;
        let n = col as usize;

        let check = |k: i32, cells: &Vec<Vec<i32>>| -> bool {
            let mut g = vec![vec![0i32; n]; m];
            for i in 0..k as usize {
                let x = (cells[i][0] - 1) as usize;
                let y = (cells[i][1] - 1) as usize;
                // 标记前 k 天被淹没的格子为水域
                g[x][y] = 1;
            }
            let dirs = [-1, 0, 1, 0, -1];
            let mut q: VecDeque<(usize, usize)> = VecDeque::new();
            for j in 0..n {
                // 将顶行所有陆地格子作为多源 BFS 起点入队
                if g[0][j] == 0 {
                    q.push_back((0, j));
                    g[0][j] = 1;
                }
            }
            while let Some((x, y)) = q.pop_front() {
                // 成功抵达底行，说明第 k 天仍可穿过矩阵
                if x == m - 1 {
                    return true;
                }
                for i in 0..4 {
                    let nx = x as i32 + dirs[i];
                    let ny = y as i32 + dirs[i + 1];
                    if nx >= 0
                        && nx < m as i32
                        && ny >= 0
                        && ny < n as i32
                        && g[nx as usize][ny as usize] == 0
                    {
                        q.push_back((nx as usize, ny as usize));
                        g[nx as usize][ny as usize] = 1;
                    }
                }
            }
            false
        };

        while l < r {
            // 上取整二分查找最大的可行天数
            let mid = (l + r + 1) >> 1;
            if check(mid, &cells) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        l
    }
}
