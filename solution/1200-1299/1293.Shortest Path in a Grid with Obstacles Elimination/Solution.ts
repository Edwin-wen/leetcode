// ============================================================================
// 1293. 网格中的最短路径 - 方法一：带剩余消除次数的分层 BFS
// 【算法思路】
// 从 (0, 0) 到 (m-1, n-1) 的曼哈顿最短路径长度为 m + n - 2，途中最多经过 m + n - 3 个中间格子。若 k >= m + n - 3，直接走曼哈顿最短路径即可，立即返回 m + n - 2。
// 否则使用广度优先搜索（BFS），将状态扩展为三元组 (i, j, rem)，表示到达格子 (i, j) 时还剩余 rem 次消除障碍的机会。
// 向四邻域扩展时：遇到空地 0 保持 rem 不变，遇到障碍 1 且 rem > 0 时消耗 1 次机会变为 rem - 1；用三维数组 vis 去重，首次抵达终点时的 BFS 层数即为最短步数。
// 【图示推演】
// 示例 1：5x3 网格，k = 1（m+n-3 = 5 > k，需 BFS）
//   第 0 层：(0, 0, 1)
//   第 1~4 层：沿右侧空地推进至 (2, 2, 1)
//   第 5 层：(2, 2, 1) 向下消除 (3, 2) 处的障碍 -> 进入 (3, 2, 0)
//   第 6 层：(3, 2, 0) 向下抵达终点 (4, 2) -> 返回 6
// 【复杂度分析】
// 时间复杂度：O(m * n * min(k, m + n))，每个状态至多入队一次；空间复杂度：O(m * n * min(k, m + n))。
// ============================================================================

function shortestPath(grid: number[][], k: number): number {
    const m = grid.length;
    const n = grid[0].length;
    // k 足够大时可直接走曼哈顿最短路，提前返回 m + n - 2
    if (k >= m + n - 3) {
        return m + n - 2;
    }

    let q: Point[] = [[0, 0, k]];
    const vis = Array.from({ length: m }, () =>
        Array.from({ length: n }, () => Array.from({ length: k + 1 }, () => false)),
    );
    vis[0][0][k] = true;
    const dirs = [0, 1, 0, -1, 0];
    let ans = 0;

    while (q.length) {
        const nextQ: Point[] = [];
        ++ans;

        for (const [i, j, k] of q) {
            for (let d = 0; d < 4; ++d) {
                const [x, y] = [i + dirs[d], j + dirs[d + 1]];
                // 首次扩展到终点位置，返回当前 BFS 层数
                if (x === m - 1 && y === n - 1) {
                    return ans;
                }
                const v = grid[x]?.[y];
                if (v === 0 && !vis[x][y][k]) {
                    nextQ.push([x, y, k]);
                    vis[x][y][k] = true;
                // 遇到障碍物且剩余消除次数 k > 0，消耗一次机会入队
                } else if (v === 1 && k > 0 && !vis[x][y][k - 1]) {
                    nextQ.push([x, y, k - 1]);
                    vis[x][y][k - 1] = true;
                }
            }
        }
        q = nextQ;
    }
    return -1;
}

type Point = [number, number, number];
