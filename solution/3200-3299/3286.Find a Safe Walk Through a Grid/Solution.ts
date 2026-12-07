// ============================================================================
// 3286. 穿越网格图的安全路径 - 方法一：BFS 最短路
// 【算法思路】
// 经过值为 1 的格子消耗 1 点健康值，经过值为 0 的格子不消耗。要以正健康值到达终点，等价于起点 (0, 0) 到终点 (m - 1, n - 1) 的最小健康值消耗严格小于 health。
// 定义 dist[i][j] 表示到达 (i, j) 的最小消耗，初始 dist[0][0] = grid[0][0]，使用队列 BFS（SPFA 松弛）：每当从 (x, y) 走到相邻格 (nx, ny) 能得到更小的消耗时，更新 dist[nx][ny] 并入队，最终判断 dist[m - 1][n - 1] < health。
// 【图示推演】
// 示例: grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5
// 起点 (0,0) 消耗 1 -> 经 (0,1)(耗2) -> (1,1)(耗2) -> (1,2)(耗3) -> (2,2)(耗4)
// 最小消耗 dist[2][2] = 4 < health(5) -> 返回 true
// 【复杂度分析】
// 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 为网格行数和列数。
// ============================================================================

function findSafeWalk(grid: number[][], health: number): boolean {
    const m = grid.length;
    const n = grid[0].length;
    // dist[i][j] 记录到达 (i, j) 的最小健康值消耗
    const dist: number[][] = Array.from({ length: m }, () => Array(n).fill(Infinity));
    dist[0][0] = grid[0][0];
    const q: [number, number][] = [[0, 0]];
    const dirs = [-1, 0, 1, 0, -1];
    while (q.length > 0) {
        const [x, y] = q.shift()!;
        for (let i = 0; i < 4; i++) {
            const nx = x + dirs[i];
            const ny = y + dirs[i + 1];
            if (
                nx >= 0 &&
                nx < m &&
                ny >= 0 &&
                ny < n &&
                // 发现更小消耗路径时更新 dist 并入队
                dist[nx][ny] > dist[x][y] + grid[nx][ny]
            ) {
                dist[nx][ny] = dist[x][y] + grid[nx][ny];
                q.push([nx, ny]);
            }
        }
    }
    // 终点最小消耗严格小于 health 时返回 true
    return dist[m - 1][n - 1] < health;
}
