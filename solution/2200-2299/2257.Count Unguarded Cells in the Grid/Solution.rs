// ============================================================================
// 2257. 统计网格图中没有被保卫的格子数 - 方法一：四方向模拟
// 【算法思路】
// 创建 m x n 网格数组 g：0 表示未被保卫的空格，1 表示已被保卫，2 表示警卫或墙壁（阻挡视线）。
// 先将所有警卫和墙的位置标记为 2；再从每个警卫出发沿上、下、左、右四个方向延伸，遇到边界或值为 2 的格子即停止，沿途空格标记为 1。
// 由于同一行或列相邻两个警卫之间互不穿透，每个格子在水平与竖直方向至多各被扫描常数次；最后统计仍为 0 的格子数即可。
// 【图示推演】
// 网格状态编码：0 = 未保卫空格，1 = 已保卫空格，2 = 警卫/墙壁
//   从每个警卫 (i, j) 向四方向推进：
//     while 坐标合法 && g[nx][ny] < 2: g[nx][ny] = 1
//   扫描完毕后，统计所有 g[i][j] == 0 的格子总数。
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子在四个方向上最多被访问常数次。
// 空间复杂度：O(mn)，用于存储 m x n 的状态网格 g。
// ============================================================================

impl Solution {
    pub fn count_unguarded(m: i32, n: i32, guards: Vec<Vec<i32>>, walls: Vec<Vec<i32>>) -> i32 {
        let m = m as usize;
        let n = n as usize;
        let mut g = vec![vec![0; n]; m];
        for e in &guards {
            // 将所有警卫与墙的位置标记为 2（视线阻挡）
            g[e[0] as usize][e[1] as usize] = 2;
        }
        for e in &walls {
            g[e[0] as usize][e[1] as usize] = 2;
        }
        let dirs = [-1, 0, 1, 0, -1];
        for e in &guards {
            let (x0, y0) = (e[0] as i32, e[1] as i32);
            for k in 0..4 {
                let (mut x, mut y) = (x0, y0);
                let (a, b) = (dirs[k], dirs[k + 1]);
                // 沿当前方向延伸标记被保卫格子，遇边界或 2 停止
                while x + a >= 0
                    && x + a < m as i32
                    && y + b >= 0
                    && y + b < n as i32
                    && g[(x + a) as usize][(y + b) as usize] < 2
                {
                    x += a;
                    y += b;
                    g[x as usize][y as usize] = 1;
                }
            }
        }
        let mut ans = 0;
        for row in g {
            for v in row {
                // 统计最终仍为 0 的未保卫空格数量
                if v == 0 {
                    ans += 1;
                }
            }
        }
        ans
    }
}
