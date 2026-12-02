// ============================================================================
// 2577. 在网格图中访问一个格子的最少时间 - 方法一：最短路 + 优先队列（小根堆）
//
// 【算法思路】
// 由于不能原地停留，若起点 (0, 0) 的两个相邻格 (0, 1) 与 (1, 0) 的最早进入时间均大于 1，则第一步无法迈出，直接返回 -1。
// 否则一定可以在已访问的相邻两格之间反复横跳来「拖延时间」，每次来回耗时 2 秒。
// 因此本题转化为带等待权重的单源最短路问题，使用 Dijkstra 算法（小根堆按到达时间 t 排序）：
// 从 (i, j) 在时刻 t 走向相邻格 (x, y) 时，直接走到的时刻为 nt = t + 1：
//   - 若 nt >= grid[x][y]，则可直接进入；
//   - 若 nt < grid[x][y]，需来回拖延至不小于 grid[x][y] 且与 nt 同奇偶的最早时刻：grid[x][y] + (grid[x][y] - nt) % 2。
// 首次弹出终点 (m - 1, n - 1) 时的时刻即为最短时间。
//
// 【图示推演】
// 以 grid = [[0,1,3,2],[5,1,2,5],[4,3,8,6]] 为例：
//   起点 (0,0) t=0 -> (0,1) t=1 -> (1,1) t=2 -> (1,2) t=3
//   从 (1,2) t=3 去 (1,3) (grid=5): nt=4 < 5, 差值 1 为奇数 -> 拖延到 5+1 = 6
//   再从 (1,3) t=6 去终点 (2,3) (grid=6): nt=7 >= 6 -> 返回 7。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，其中 m、n 为网格行列数，Dijkstra 堆操作耗时 O(mn log(mn))。
// 空间复杂度：O(mn)，距离数组 dist 与优先队列占用 O(mn) 空间。
// ============================================================================

function minimumTime(grid: number[][]): number {
    // 起点第一步无法迈出时直接返回 -1
    if (grid[0][1] > 1 && grid[1][0] > 1) return -1;

    const [m, n] = [grid.length, grid[0].length];
    const DIRS = [-1, 0, 1, 0, -1];
    const q = new PriorityQueue<number[]>((a, b) => a[0] - b[0]);
    const dist: number[][] = Array.from({ length: m }, () =>
        new Array(n).fill(Number.POSITIVE_INFINITY),
    );
    dist[0][0] = 0;
    q.enqueue([0, 0, 0]);

    while (true) {
        const [t, i, j] = q.dequeue();
        if (i === m - 1 && j === n - 1) return t;

        for (let k = 0; k < 4; k++) {
            const [x, y] = [i + DIRS[k], j + DIRS[k + 1]];
            if (x < 0 || x >= m || y < 0 || y >= n) continue;

            let nt = t + 1;
            if (nt < grid[x][y]) {
                // 到达过早则通过往返横跳补齐同奇偶等待时间
                nt = grid[x][y] + ((grid[x][y] - nt) % 2);
            }
            if (nt < dist[x][y]) {
                dist[x][y] = nt;
                // 更新最短到达时间并加入小根堆
                q.enqueue([nt, x, y]);
            }
        }
    }
}
