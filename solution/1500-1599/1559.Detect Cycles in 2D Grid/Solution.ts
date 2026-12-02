// ============================================================================
// 1559. 二维网格图中探测环 - 方法一：BFS
// 【算法思路】
// 1. 遍历网格中每个未访问的格子作为起点，对其所在的同字符连通块进行广度优先搜索（BFS）。
// 2. 队列中同时记录当前坐标 (x, y) 及其父节点坐标 (px, py)，避免立刻走回上一步的格子形成假环。
// 3. 若当前格子的同字符邻居不是父节点且已被访问过，说明连通块中存在长度 >= 4 的环，直接返回 true。
// 【图示推演】
// 以 2x2 同字符块 a-a ╱ a-a 为例：
//   起点 (0,0) 入队，父 (-1,-1)，vis[0][0]=true
//   扩展出 (0,1) 父 (0,0) 与 (1,0) 父 (0,0)，均标记已访问
//   扩展 (0,1) 得 (1,1) 父 (0,1)，标记已访问
//   扩展 (1,0) 时访问邻居 (1,1)：非父节点且已访问 -> 探测到环，返回 true
// 【复杂度分析】
// 时间复杂度：O(mn)，空间复杂度：O(mn)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================

function containsCycle(grid: string[][]): boolean {
    const [m, n] = [grid.length, grid[0].length];
    const vis: boolean[][] = Array.from({ length: m }, () => Array(n).fill(false));
    const dirs = [-1, 0, 1, 0, -1];
    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            if (!vis[i][j]) {
                // 初始化队列，元素为 [x, y, px, py]
                const q: [number, number, number, number][] = [[i, j, -1, -1]];
                vis[i][j] = true;
                for (const [x, y, px, py] of q) {
                    for (let k = 0; k < 4; k++) {
                        const [nx, ny] = [x + dirs[k], y + dirs[k + 1]];
                        if (nx >= 0 && nx < m && ny >= 0 && ny < n) {
                            // 过滤不同字符或父节点本身
                            if (grid[nx][ny] !== grid[x][y] || (nx === px && ny === py)) {
                                continue;
                            }
                            // 若同字符非父邻居已访问，则存在环
                            if (vis[nx][ny]) {
                                return true;
                            }
                            q.push([nx, ny, x, y]);
                            vis[nx][ny] = true;
                        }
                    }
                }
            }
        }
    }
    return false;
}
