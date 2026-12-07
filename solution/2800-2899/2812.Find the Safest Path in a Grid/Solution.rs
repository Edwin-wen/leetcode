// ============================================================================
// 2812. 找出最安全路径 - 方法一：多源 BFS + 排序 + 并查集
//
// 【算法思路】
// 若起点 (0, 0) 或终点 (n - 1, n - 1) 存在小偷，安全系数直接为 0。
// 将所有小偷所在单元格作为起点执行多源 BFS，计算出每个单元格 (i, j) 到最近小偷的曼哈顿距离 dist[i][j]。
// 将所有单元格按 dist 从大到小排序，依次遍历并把当前格与四周 dist >= d 的相邻格在并查集中合并；首次使起点与终点连通时的 d 即为最大安全系数。
//
// 【图示推演】
// grid = [[0,0,1],[0,0,0],[0,0,0]]
// 多源 BFS 得到 dist 矩阵:
//   [2, 1, 0]
//   [3, 2, 1]
//   [4, 3, 2]
// 按 dist 降序合并: 4 -> 3 -> 2 时，路径 (0,0)-(1,0)-(2,0)-(2,1)-(2,2) 连通
// 起点与终点首次连通时 d = 2，返回 2
//
// 【复杂度分析】
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)，其中 n 为网格边长。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn maximum_safeness_factor(grid: Vec<Vec<i32>>) -> i32 {
        let n = grid.len();
        if grid[0][0] == 1 || grid[n - 1][n - 1] == 1 {
            return 0;
        }

        let inf: i32 = 1 << 30;
        let mut dist = vec![vec![inf; n]; n];
        let mut q = VecDeque::new();

        for i in 0..n {
            for j in 0..n {
                if grid[i][j] == 1 {
                    dist[i][j] = 0;
                    // 将所有小偷位置作为多源 BFS 起点入队
                    q.push_back((i as i32, j as i32));
                }
            }
        }

        let dirs = [-1, 0, 1, 0, -1];

        while let Some((i, j)) = q.pop_front() {
            for k in 0..4 {
                let x = i + dirs[k];
                let y = j + dirs[k + 1];
                if x >= 0 && x < n as i32 && y >= 0 && y < n as i32 {
                    let (x, y) = (x as usize, y as usize);
                    let (i, j) = (i as usize, j as usize);
                    if dist[x][y] == inf {
                        // 松弛并记录相邻格子到最近小偷的曼哈顿距离
                        dist[x][y] = dist[i][j] + 1;
                        q.push_back((x as i32, y as i32));
                    }
                }
            }
        }

        let mut t: Vec<(i32, usize, usize)> = Vec::new();
        for i in 0..n {
            for j in 0..n {
                t.push((dist[i][j], i, j));
            }
        }

        t.sort_by(|a, b| b.0.cmp(&a.0));

        let mut uf = UnionFind::new(n * n);
        let dirs = [-1, 0, 1, 0, -1];

        for (d, i, j) in t {
            for k in 0..4 {
                let x = i as i32 + dirs[k];
                let y = j as i32 + dirs[k + 1];
                if x >= 0 && x < n as i32 && y >= 0 && y < n as i32 {
                    let (x, y) = (x as usize, y as usize);
                    // 按距离降序激活格子，与安全距离不小于 d 的邻居合并
                    if dist[x][y] >= d {
                        uf.union(i * n + j, x * n + y);
                    }
                }
            }

            // 起点与终点首次连通时，当前 d 即为最大安全系数
            if uf.find(0) == uf.find(n * n - 1) {
                return d;
            }
        }

        0
    }
}

struct UnionFind {
    p: Vec<usize>,
}

impl UnionFind {
    fn new(n: usize) -> Self {
        let mut p = vec![0; n];
        for i in 0..n {
            p[i] = i;
        }
        Self { p }
    }

    fn find(&mut self, x: usize) -> usize {
        if self.p[x] != x {
            self.p[x] = self.find(self.p[x]);
        }
        self.p[x]
    }

    fn union(&mut self, a: usize, b: usize) -> bool {
        let pa = self.find(a);
        let pb = self.find(b);
        if pa == pb {
            return false;
        }
        self.p[pa] = pb;
        true
    }
}
