// ============================================================================
// 778. 水位上升的泳池中游泳 - 方法一：并查集
//
// 【算法思路】
// 由于矩阵高度是 [0, n^2 - 1] 的排列，随着水位 t 从 0 逐一上升到 n^2 - 1，每个时刻恰好新淹没一个平台。
// 先预处理数组 hi，记录高度 h 对应的扁平化格点编号 i * n + j；然后用并查集维护所有已淹没平台之间的连通性。
// 按时间 t = 0..n^2 - 1 从低到高依次将格子 hi[t] 加入，并将其与四邻中高度 <= t（即已被淹没）的格子合并；一旦起点 0 与终点 n^2 - 1 连通，当前的 t 即为最早可到达时刻。
//
// 【图示推演】
// 示例：grid = [[0, 2], [1, 3]]，n = 2，起点 0，终点 3
// hi = [0:(0,0), 1:(1,0), 2:(0,1), 3:(1,1)]
// t=0: 淹没 (0,0)，四邻高度均 > 0
// t=1: 淹没 (1,0)，与上方 (0,0)<=1 合并 -> {0, 2}
// t=2: 淹没 (0,1)，与左方 (0,0)<=2 合并 -> {0, 1, 2}
// t=3: 淹没 (1,1)，与邻居合并 -> find(0)==find(3) 成立 -> 返回 3
//
// 【复杂度分析】
// - 时间复杂度：O(n^2 * alpha(n^2))，其中 n 为网格边长，每个格子与至多 4 个邻居合并，并查集近似常数操作。
// - 空间复杂度：O(n^2)，用于高度映射数组 hi 与并查集数组 p。
// ============================================================================

impl Solution {
    pub fn swim_in_water(grid: Vec<Vec<i32>>) -> i32 {
        let n = grid.len();
        let m = n * n;
        let mut p: Vec<usize> = (0..m).collect();
        let mut hi = vec![0usize; m];

        // 预处理 hi[h] 存储高度 h 所在格点的一维下标
        for i in 0..n {
            for j in 0..n {
                hi[grid[i][j] as usize] = i * n + j;
            }
        }

        // 路径压缩并查集查找函数 find
        fn find(x: usize, p: &mut Vec<usize>) -> usize {
            if p[x] != x {
                p[x] = find(p[x], p);
            }
            p[x]
        }

        let dirs = [-1isize, 0, 1, 0, -1];

        // 按水位 t 由小到大遍历格点，并与四周高度 <= t 的邻居合并
        for t in 0..m {
            let id = hi[t];
            let x = id / n;
            let y = id % n;

            for k in 0..4 {
                let nx = x as isize + dirs[k];
                let ny = y as isize + dirs[k + 1];
                if nx >= 0 && nx < n as isize && ny >= 0 && ny < n as isize {
                    let nx = nx as usize;
                    let ny = ny as usize;
                    if grid[nx][ny] as usize <= t {
                        let a = find(x * n + y, &mut p);
                        let b = find(nx * n + ny, &mut p);
                        p[a] = b;
                    }
                }
            }

            // 若起点 0 和终点 m - 1 已处于同一连通块，则 t 为答案
            if find(0, &mut p) == find(m - 1, &mut p) {
                return t as i32;
            }
        }

        0
    }
}
