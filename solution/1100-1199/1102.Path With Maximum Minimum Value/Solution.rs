// ============================================================================
// 1102. 得分最高的路径 - 方法二：排序 + 按大小合并的并查集
//
// 【题目描述】
// 给定一个 m x n 的整数矩阵 grid，返回从 (0,0) 开始到 (m - 1, n - 1) 在四个基本方向上移动的路径的最大 分数 。
//
// 一条路径的 分数 是该路径上的最小值。
//
// - 例如，路径 8 → 4 → 5 → 9 的得分为 4 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[5,4,5],[1,2,6],[7,4,6]]
// 输出：4
// 解释：得分最高的路径用黄色突出显示。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[2,2,1,2,2,2],[1,2,2,2,1,2]]
// 输出：2
//
// 示例 3：
//
// [图示见题面]
//
// 输入：grid = [[3,4,6,3,4],[0,2,1,1,7],[8,8,3,2,7],[3,2,4,9,8],[4,1,2,0,0],[4,6,5,4,3]]
// 输出：3
//
// 提示：
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 100
//
// - 0 <= grid[i][j] <= 10^9
//
// 【算法思路】
// 与方法一思路一致，将所有单元格按数值降序依次加入并查集，并与四方向上已加入的单元格合并，直到起点与终点属于同一集合。
// 本方法采用封装好的 UnionFind 类（带路径压缩与按大小合并），优化了合并过程中的树高，结构更清晰。
//
// 【图示推演】
// grid = [[5, 4, 5], [1, 2, 6], [7, 4, 6]], UnionFind(3*3)
//   激活 7, 6, 6, 5, 5 -> 起点 0 与终点 8 尚未连通
//   激活 4(0,1) -> uf.union 连通 0-(0,1)-(0,2)-(1,2)-8
//   检测到 uf.find(0) == uf.find(8)，停止循环返回 ans = 4。
//
// 【复杂度分析】
// 时间复杂度 O(mn * log(mn))，空间复杂度 O(mn)，其中 m、n 分别为矩阵行数和列数。
//
// 【语言实现说明】
// 文件名为 Solution.rs，实际封装了带按大小合并的 UnionFind 结构体（对应方法二）。
// ============================================================================

struct UnionFind {
    p: Vec<usize>,
    size: Vec<usize>,
}

impl UnionFind {
    fn new(n: usize) -> Self {
        let p: Vec<usize> = (0..n).collect();
        let size = vec![1; n];
        UnionFind { p, size }
    }

    fn find(&mut self, x: usize) -> usize {
        if self.p[x] != x {
            self.p[x] = self.find(self.p[x]);
        }
        self.p[x]
    }

    // 按集合规模启发式合并两个连通分量
    fn union(&mut self, a: usize, b: usize) {
        let pa = self.find(a);
        let pb = self.find(b);
        if pa != pb {
            if self.size[pa] > self.size[pb] {
                self.p[pb] = pa;
                self.size[pa] += self.size[pb];
            } else {
                self.p[pa] = pb;
                self.size[pb] += self.size[pa];
            }
        }
    }
}

impl Solution {
    pub fn maximum_minimum_path(grid: Vec<Vec<i32>>) -> i32 {
        let m = grid.len();
        let n = grid[0].len();
        let mut uf = UnionFind::new(m * n);
        let mut q: Vec<Vec<i32>> = Vec::new();

        for i in 0..m {
            for j in 0..n {
                q.push(vec![grid[i][j], i as i32, j as i32]);
            }
        }

        // 按格子数值降序排列，保证最先打通最高门槛的路径
        q.sort_by(|a, b| b[0].cmp(&a[0]));

        let mut vis: Vec<Vec<bool>> = vec![vec![false; n]; m];
        let dirs: [i32; 5] = [-1, 0, 1, 0, -1];
        let mut ans = 0;
        for k in 0..q.len() {
            // 在激活下一格前先判定起点与终点是否已连通，若连通则当前 ans 即为答案
            if uf.find(0) == uf.find(m * n - 1) {
                break;
            }
            let t = &q[k];
            let (v, i, j) = (t[0], t[1] as usize, t[2] as usize);
            ans = v;
            vis[i][j] = true;
            for d in 0..4 {
                let x = (i as i32) + dirs[d];
                let y = (j as i32) + dirs[d + 1];
                if x >= 0
                    && x < (m as i32)
                    && y >= 0
                    && y < (n as i32)
                    && vis[x as usize][y as usize]
                {
                    uf.union((x as usize) * n + (y as usize), i * n + j);
                }
            }
        }
        ans
    }
}
