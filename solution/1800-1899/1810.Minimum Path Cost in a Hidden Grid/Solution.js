// ============================================================================
// 1810. 隐藏网格下的最小消耗路径 - 方法一：DFS 建图 + 堆优化 Dijkstra
//
// 【算法思路】
// 网格大小不超过 100 x 100，可将起点固定在 200 x 200 画布的中心 (100, 100)，保证探索不会越界。
// 第一步：使用 DFS 结合 master.canMove 和 master.move 遍历所有可达格子，记录每个格子的进入代价 g[x][y] 以及终点坐标，
// 每次递归返回前沿反方向 (k + 2) % 4 移回原位，恢复机器人现场。
// 第二步：若终点可达，则在已知非负权网格图上运行小根堆优化的 Dijkstra 算法，求起点到终点的最小消耗路径。
//
// 【图示推演】
// 起点 (100, 100), g[100][100] = 0
// DFS 探索: 尝试 U/R/D/L -> move 进入记录 g[nx][ny] -> 递归 -> 反向 move 回溯
// 建图完成后运行 Dijkstra:
//   pq 弹出当前最小代价 (w, x, y) -> 到达 target 直接返回 w
//   否则松弛四邻域并入堆。
//
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，DFS 建图 O(mn)，堆优化 Dijkstra 为 O(mn log(mn))。
// 空间复杂度：O(mn)，存储网格代价数组、距离数组及优先队列。
// ============================================================================

/**
 * // This is the GridMaster's API interface.
 * // You should not implement it, or speculate about its implementation
 * function GridMaster() {
 *
 *     @param {character} direction
 *     @return {boolean}
 *     this.canMove = function(direction) {
 *         ...
 *     };
 *     @param {character} direction
 *     @return {integer}
 *     this.move = function(direction) {
 *         ...
 *     };
 *     @return {boolean}
 *     this.isTarget = function() {
 *         ...
 *     };
 * };
 */

/**
 * @param {GridMaster} master
 * @return {integer}
 */
var findShortestPath = function (master) {
    const [m, n] = [200, 200];
    const [sx, sy] = [100, 100];
    const inf = Number.MAX_SAFE_INTEGER;
    const dirs = [-1, 0, 1, 0, -1];
    const s = ['U', 'R', 'D', 'L'];
    const g = Array.from({ length: m }, () => Array(n).fill(-1));
    let target = [-1, -1];
    const dfs = (x, y) => {
        if (master.isTarget()) {
            target = [x, y];
        }
        for (let k = 0; k < 4; ++k) {
            const dx = dirs[k],
                dy = dirs[k + 1];
            const nx = x + dx,
                ny = y + dy;
            if (
                0 <= nx &&
                nx < m &&
                0 <= ny &&
                ny < n &&
                g[nx][ny] === -1 &&
                master.canMove(s[k])
            ) {
                // 向方向 k 移动记录消耗，递归后沿反方向回溯恢复位置
                g[nx][ny] = master.move(s[k]);
                dfs(nx, ny);
                master.move(s[(k + 2) % 4]);
            }
        }
    };
    g[sx][sy] = 0;
    dfs(sx, sy);
    if (target[0] === -1 && target[1] === -1) {
        return -1;
    }
    const dist = Array.from({ length: m }, () => Array(n).fill(inf));
    dist[sx][sy] = 0;
    const pq = new MinPriorityQueue(node => node[0]);
    pq.enqueue([0, sx, sy]);
    while (!pq.isEmpty()) {
        const [w, x, y] = pq.dequeue();
        // 小根堆首次弹出终点即为最小消耗路径
        if (x === target[0] && y === target[1]) {
            return w;
        }
        if (w > dist[x][y]) {
            continue;
        }
        for (let k = 0; k < 4; ++k) {
            const nx = x + dirs[k],
                ny = y + dirs[k + 1];
            if (0 <= nx && nx < m && 0 <= ny && ny < n && g[nx][ny] !== -1) {
                const nd = w + g[nx][ny];
                // 松弛四邻域最短距离并将更优状态入堆
                if (nd < dist[nx][ny]) {
                    dist[nx][ny] = nd;
                    pq.enqueue([nd, nx, ny]);
                }
            }
        }
    }
    return -1;
};
