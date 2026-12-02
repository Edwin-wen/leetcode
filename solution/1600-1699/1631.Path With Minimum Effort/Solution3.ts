// ============================================================================
// 1631. 最小体力消耗路径 - 方法三：堆优化 Dijkstra 算法
// 【算法思路】
// 将路径代价定义为沿途边权的最大值而非累加和，仍满足无负权边的最优子结构，可直接套用堆优化 Dijkstra 算法。
// 维护 dist[i][j] 表示从 (0, 0) 到 (i, j) 的最小体力消耗，初始 dist[0][0] = 0；每次从小根堆弹出当前代价最小的格子 (t, i, j)，向四邻松弛 d = max(t, |h[x][y] - h[i][j]|)，若 d < dist[x][y] 则更新并入堆。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 弹出 (0, 0,0) -> 松弛 (0,1) 得 1，(1,0) 得 2
// 弹出 (1, 0,1) -> 松弛 (0,2) 得 1 -> (1,2) 得 1 -> (2,2) 得 3
// 弹出 (2, 1,0) -> (2,0) 得 2 -> (2,1) 得 2 -> 松弛 (2,2) 由 3 降至 2 -> 最终 dist[2][2] = 2
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，堆优化 Dijkstra 处理 mn 个顶点与约 4mn 条边。
// 空间复杂度：O(mn)，存储 dist 数组与优先队列。
// ============================================================================

function minimumEffortPath(heights: number[][]): number {
    const m = heights.length;
    const n = heights[0].length;
    // 按路径瓶颈代价升序维护优先队列
    const pq = new PriorityQueue<number[]>((a, b) => a[0] - b[0]);
    pq.enqueue([0, 0, 0]);
    const dist = Array.from({ length: m }, () => Array.from({ length: n }, () => Infinity));
    dist[0][0] = 0;
    const dirs = [-1, 0, 1, 0, -1];
    while (pq.size() > 0) {
        const [t, i, j] = pq.dequeue()!;
        for (let k = 0; k < 4; ++k) {
            const [x, y] = [i + dirs[k], j + dirs[k + 1]];
            if (x >= 0 && x < m && y >= 0 && y < n) {
                // 计算经当前格走到邻格的新瓶颈消耗
                const d = Math.max(t, Math.abs(heights[x][y] - heights[i][j]));
                if (d < dist[x][y]) {
                    // 若更优则更新 dist 并入队
                    dist[x][y] = d;
                    pq.enqueue([d, x, y]);
                }
            }
        }
    }
    return dist[m - 1][n - 1];
}
