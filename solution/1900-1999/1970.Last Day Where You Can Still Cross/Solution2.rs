// ============================================================================
// 1970. 你能穿过矩阵的最后一天 - 方法二：倒序恢复 + 并查集
//
// 【题目描述】
// 给你一个下标从 1 开始的二进制矩阵，其中 0 表示陆地，1 表示水域。同时给你 row 和 col 分别表示矩阵中行和列的数目。
//
// 一开始在第 0 天，整个 矩阵都是 陆地 。但每一天都会有一块新陆地被 水 淹没变成水域。给你一个下标从 1 开始的二维数组 cells ，其中 cells[i] = [r_i, c_i] 表示在第 i 天，第 r_i 行 c_i 列（下标都是从 1 开始）的陆地会变成 水域 （也就是 0 变成 1 ）。
//
// 你想知道从矩阵最 上面 一行走到最 下面 一行，且只经过陆地格子的 最后一天 是哪一天。你可以从最上面一行的 任意 格子出发，到达最下面一行的 任意 格子。你只能沿着 四个 基本方向移动（也就是上下左右）。
//
// 请返回只经过陆地格子能从最 上面 一行走到最 下面 一行的 最后一天 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
// 输出：2
// 解释：上图描述了矩阵从第 0 天开始是如何变化的。
// 可以从最上面一行到最下面一行的最后一天是第 2 天。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：row = 2, col = 2, cells = [[1,1],[1,2],[2,1],[2,2]]
// 输出：1
// 解释：上图描述了矩阵从第 0 天开始是如何变化的。
// 可以从最上面一行到最下面一行的最后一天是第 1 天。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：row = 3, col = 3, cells = [[1,2],[2,1],[3,3],[2,2],[1,1],[1,3],[2,3],[3,2],[3,1]]
// 输出：3
// 解释：上图描述了矩阵从第 0 天开始是如何变化的。
// 可以从最上面一行到最下面一行的最后一天是第 3 天。
//
// 提示：
//
// - 2 <= row, col <= 2 * 10^4
//
// - 4 <= row * col <= 2 * 10^4
//
// - cells.length == row * col
//
// - 1 <= r_i <= row
//
// - 1 <= c_i <= col
//
// - cells 中的所有格子坐标都是 唯一 的。
//
// 【算法思路】
// 1. 相比二分重复建图，可逆向思考：初始假设所有格子均为水域 1，从最后一天倒序遍历 cells，逐日将格子恢复为陆地 0。
// 2. 建立包含 mn + 2 个节点的并查集，增设虚拟源点 s = mn 连接顶行陆地、虚拟汇点 t = mn + 1 连接底行陆地。
// 3. 每恢复一个陆地格子，将其与上下左右已恢复的陆地合并；一旦 s 与 t 首次连通，当前下标 i 即为最后可通行的天数。
//
// 【图示推演】
// 示例：row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
//   i=3 恢复 (1,1) 连 t；i=2 恢复 (0,1) 连 s 且与 (1,1) 合并
//   此时 find(s) == find(t) 首次成立 -> 返回 i = 2
//
// 【复杂度分析】
// 时间复杂度：O(mn * α(mn))，其中 α 为反阿克曼函数，每个格子仅恢复与合并常数次。
// 空间复杂度：O(mn)，用于存储并查集与网格状态。
// ============================================================================

struct UnionFind {
    p: Vec<usize>,
    size: Vec<usize>,
}

impl UnionFind {
    fn new(n: usize) -> Self {
        let mut p = vec![0; n];
        let mut size = vec![1; n];
        for i in 0..n {
            p[i] = i;
        }
        Self { p, size }
    }

    fn find(&mut self, x: usize) -> usize {
        if self.p[x] != x {
            let px = self.p[x];
            // 路径压缩查找根节点
            self.p[x] = self.find(px);
        }
        self.p[x]
    }

    fn union(&mut self, a: usize, b: usize) -> bool {
        let pa = self.find(a);
        let pb = self.find(b);
        if pa == pb {
            return false;
        }
        if self.size[pa] > self.size[pb] {
            self.p[pb] = pa;
            self.size[pa] += self.size[pb];
        } else {
            self.p[pa] = pb;
            self.size[pb] += self.size[pa];
        }
        true
    }
}

impl Solution {
    pub fn latest_day_to_cross(row: i32, col: i32, cells: Vec<Vec<i32>>) -> i32 {
        let mn = cells.len();
        let mut uf = UnionFind::new(mn + 2);
        let s = mn;
        let t = mn + 1;
        let row = row as usize;
        let col = col as usize;

        let mut g = vec![vec![1i32; col]; row];
        let dirs = [-1, 0, 1, 0, -1];

        let mut i = mn as i32 - 1;
        loop {
            let x = (cells[i as usize][0] - 1) as usize;
            let y = (cells[i as usize][1] - 1) as usize;
            // 倒序将第 i 天的水域恢复为陆地
            g[x][y] = 0;

            for j in 0..4 {
                let nx = x as i32 + dirs[j];
                let ny = y as i32 + dirs[j + 1];
                if nx >= 0
                    && nx < row as i32
                    && ny >= 0
                    && ny < col as i32
                    && g[nx as usize][ny as usize] == 0
                {
                    // 与四周已恢复的陆地格子合并连通块
                    uf.union(x * col + y, nx as usize * col + ny as usize);
                }
            }

            if x == 0 {
                uf.union(s, x * col + y);
            }
            if x == row - 1 {
                uf.union(t, x * col + y);
            }
            // 虚拟顶底节点首次连通，返回最后可通行天数 i
            if uf.find(s) == uf.find(t) {
                return i;
            }
            i -= 1;
        }
    }
}
