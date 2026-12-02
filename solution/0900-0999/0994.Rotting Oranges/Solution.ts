// ============================================================================
// 994. 腐烂的橘子 - 方法一：BFS
// 【算法思路】
// 腐烂橘子每分钟同时向四周扩散，属于典型的多源广度优先搜索（无权图最短路）问题。
// 先扫描网格统计新鲜橘子总数 cnt，并将所有初始腐烂橘子坐标入队；随后按层进行 BFS，每层代表经过 1 分钟，将相邻新鲜橘子置为 2 并入队、递减 cnt；当 cnt 归零时直接返回当前分钟数，若队列清空仍有新鲜橘子则返回 -1。
// 【图示推演】
// 示例：grid = [[2,1,1],[1,1,0],[0,1,1]]，初始 cnt = 6，队列 = [(0,0)]
//   第 1 分钟：感染 (0,1), (1,0)，剩余 cnt = 4
//   第 2 分钟：感染 (0,2), (1,1)，剩余 cnt = 2
//   第 3 分钟：感染 (2,1)，剩余 cnt = 1
//   第 4 分钟：感染 (2,2)，cnt = 0 -> 返回 4
// 【复杂度分析】
// 时间复杂度：O(mn)，每个单元格至多入队一次。空间复杂度：O(mn)。
// ============================================================================

function orangesRotting(grid: number[][]): number {
    const m: number = grid.length;
    const n: number = grid[0].length;
    const q: number[][] = [];
    let cnt: number = 0;
    for (let i: number = 0; i < m; ++i) {
        for (let j: number = 0; j < n; ++j) {
            // 统计新鲜橘子数并初始化多源 BFS 队列
            if (grid[i][j] === 1) {
                cnt++;
            } else if (grid[i][j] === 2) {
                q.push([i, j]);
            }
        }
    }
    const dirs: number[] = [-1, 0, 1, 0, -1];
    // 逐层模拟每分钟的腐烂扩散
    for (let ans = 1; q.length && cnt; ++ans) {
        const t: number[][] = [];
        for (const [i, j] of q) {
            for (let d = 0; d < 4; ++d) {
                const [x, y] = [i + dirs[d], j + dirs[d + 1]];
                if (x >= 0 && x < m && y >= 0 && y < n && grid[x][y] === 1) {
                    grid[x][y] = 2;
                    t.push([x, y]);
                    // 新鲜橘子归零时立即返回耗时
                    if (--cnt === 0) {
                        return ans;
                    }
                }
            }
        }
        q.splice(0, q.length, ...t);
    }
    return cnt > 0 ? -1 : 0;
}
