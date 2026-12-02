// ============================================================================
// 1568. 使陆地分离的最少天数 - 方法一：脑筋急转弯
// 【算法思路】
// 1. 任意连通岛屿都存在至少一个角落陆地（相邻陆地不超过 2 块），将其周围至多 2 块陆地变为水即可使岛屿分离，因此答案只可能是 0、1 或 2。
// 2. 先用 DFS 统计当前岛屿数量 count()：若 count() != 1，说明陆地已经分离（0 座或多座岛），直接返回 0。
// 3. 否则枚举每一块陆地临时改为水并重新计数，若出现 count() != 1 则返回 1；若全部尝试后仍为 1 座岛，返回 2。
// 【图示推演】
// 以 grid = [[0,1,1,0],[0,1,1,0],[0,0,0,0]] 为例：
//   初始 count() = 1（一座 2x2 岛屿），不能 0 天分离
//   依次尝试挖掉 4 块陆地中的任意 1 块，剩余 3 块仍连通（count() == 1）
//   无法 1 天分离 -> 必然可在 2 天内分离，返回 2
// 【复杂度分析】
// 时间复杂度：O(m^2 * n^2)，空间复杂度：O(mn)，其中 m、n 分别为网格的行数和列数。
// ============================================================================

/**
 * @param {number[][]} grid
 * @return {number}
 */
var minDays = function (grid) {
    const dirs = [-1, 0, 1, 0, -1];
    const [m, n] = [grid.length, grid[0].length];

    const dfs = (i, j, visited) => {
        if (i < 0 || m <= i || j < 0 || n <= j || grid[i][j] === 0 || visited[i][j]) {
            return;
        }

        visited[i][j] = true;
        for (let d = 0; d < 4; d++) {
            const [y, x] = [i + dirs[d], j + dirs[d + 1]];
            dfs(y, x, visited);
        }
    };

    const count = () => {
        const vis = Array.from({ length: m }, () => Array(n).fill(false));
        let c = 0;
        for (let i = 0; i < m; i++) {
            for (let j = 0; j < n; j++) {
                if (grid[i][j] === 1 && !vis[i][j]) {
                    c++;
                    dfs(i, j, vis);
                }
            }
        }
        return c;
    };

    // 初始岛屿数不等于 1，直接返回 0
    if (count() !== 1) return 0;

    for (let i = 0; i < m; i++) {
        for (let j = 0; j < n; j++) {
            if (grid[i][j] === 1) {
                // 临时将当前陆地置为水，测试是否可 1 天分离
                grid[i][j] = 0;
                if (count() !== 1) return 1;
                grid[i][j] = 1;
            }
        }
    }

    // 任意岛屿至多 2 天必可分离
    return 2;
};
