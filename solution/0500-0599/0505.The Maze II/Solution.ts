// ============================================================================
// 505. 迷宫 II - 方法一：BFS 最短路松弛
//
// 【算法思路】
// 球只能停在撞墙前的位置，因此图中的边代表一次连续滚动，权重为该次滚动经过的空地步数。
// 维护 dist[i][j] 记录从起点到达停靠点 (i, j) 的最短距离（初值设为无穷大，dist[si][sj] = 0）。BFS 出队后向四个方向一直滚到撞墙，记录滚动步数 k，若 k < dist[x][y] 则松弛更新并将 (x, y) 入队。
//
// 【图示推演】
// 以起点 (0, 4) 出发：
// dist[0][4] = 0，入队 [(0,4)]
// 向左滚 1 步停在 (0,3)：k=1 < dist[0][3](inf) -> 更新 dist[0][3]=1 并入队
// 后续若从另一路径以更短累计距离 k' 再次停在某点，仍会松弛更新 dist 并重新入队
//
// 【复杂度分析】
// 时间复杂度 O(mn * max(m, n))，空间复杂度 O(mn)。
// ============================================================================

function shortestDistance(maze: number[][], start: number[], destination: number[]): number {
    const m = maze.length;
    const n = maze[0].length;
    const dist: number[][] = Array.from({ length: m }, () =>
        // 初始化各格子的最短到达距离为 Infinity
        Array.from({ length: n }, () => Infinity),
    );
    const [si, sj] = start;
    const [di, dj] = destination;
    dist[si][sj] = 0;
    const q: number[][] = [[si, sj]];
    const dirs = [-1, 0, 1, 0, -1];
    while (q.length) {
        const [i, j] = q.shift()!;
        for (let d = 0; d < 4; ++d) {
            let [x, y, k] = [i, j, dist[i][j]];
            const [a, b] = [dirs[d], dirs[d + 1]];
            // 沿指定方向持续滚动直到遇到墙或边界
            while (x + a >= 0 && x + a < m && y + b >= 0 && y + b < n && maze[x + a][y + b] === 0) {
                x += a;
                y += b;
                ++k;
            }
            // 若新距离更小则更新 dist 并把停靠点加入队列
            if (k < dist[x][y]) {
                dist[x][y] = k;
                q.push([x, y]);
            }
        }
    }
    return dist[di][dj] === Infinity ? -1 : dist[di][dj];
}
