// ============================================================================
// 2812. 找出最安全路径 - 方法一：多源 BFS + 排序 + 并查集
//
// 【算法思路】
// 若起点 (0, 0) 或终点 (n - 1, n - 1) 存在小偷，安全系数直接为 0。
// 将所有小偷所在单元格作为起点执行多源 BFS，计算出每个单元格 (i, j) 到最近小偷的曼哈顿距离 dist[i][j]。
// 将所有单元格按 dist 从大到小排序，依次遍历并把当前格与四周 dist >= d 的相邻格在并查集中合并；首次使起点与终点连通时的 d 即为最大安全系数。
//
// 【图示推演】
// grid = [[0,0,1],[0,0,0],[0,0,0]]
// 多源 BFS 得到 dist 矩阵:
//   [2, 1, 0]
//   [3, 2, 1]
//   [4, 3, 2]
// 按 dist 降序合并: 4 -> 3 -> 2 时，路径 (0,0)-(1,0)-(2,0)-(2,1)-(2,2) 连通
// 起点与终点首次连通时 d = 2，返回 2
//
// 【复杂度分析】
// 时间复杂度 O(n^2 log n)，空间复杂度 O(n^2)，其中 n 为网格边长。
// ============================================================================

class UnionFind {
    private p: number[];
    private n: number;

    constructor(n: number) {
        this.n = n;
        this.p = Array(n)
            .fill(0)
            .map((_, i) => i);
    }

    find(x: number): number {
        if (this.p[x] !== x) {
            this.p[x] = this.find(this.p[x]);
        }
        return this.p[x];
    }

    union(a: number, b: number): boolean {
        const pa = this.find(a);
        const pb = this.find(b);
        if (pa !== pb) {
            this.p[pa] = pb;
            this.n--;
            return true;
        }
        return false;
    }
}

function maximumSafenessFactor(grid: number[][]): number {
    const n = grid.length;
    if (grid[0][0] === 1 || grid[n - 1][n - 1] === 1) {
        return 0;
    }
    const q: number[][] = [];
    const inf = 1 << 30;
    const dist: number[][] = Array(n)
        .fill(0)
        .map(() => Array(n).fill(inf));
    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < n; ++j) {
            if (grid[i][j] === 1) {
                dist[i][j] = 0;
                // 将所有小偷位置作为多源 BFS 起点入队
                q.push([i, j]);
            }
        }
    }
    const dirs = [-1, 0, 1, 0, -1];
    while (q.length) {
        const [i, j] = q.shift()!;
        for (let k = 0; k < 4; ++k) {
            const [x, y] = [i + dirs[k], j + dirs[k + 1]];
            if (x >= 0 && x < n && y >= 0 && y < n && dist[x][y] === inf) {
                // 松弛并记录相邻格子到最近小偷的曼哈顿距离
                dist[x][y] = dist[i][j] + 1;
                q.push([x, y]);
            }
        }
    }
    const t: number[][] = [];
    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < n; ++j) {
            t.push([dist[i][j], i, j]);
        }
    }
    t.sort((a, b) => b[0] - a[0]);
    const uf = new UnionFind(n * n);
    for (const [d, i, j] of t) {
        for (let k = 0; k < 4; ++k) {
            const [x, y] = [i + dirs[k], j + dirs[k + 1]];
            // 按距离降序激活格子，与安全距离不小于 d 的邻居合并
            if (x >= 0 && x < n && y >= 0 && y < n && dist[x][y] >= d) {
                uf.union(i * n + j, x * n + y);
            }
        }
        // 起点与终点首次连通时，当前 d 即为最大安全系数
        if (uf.find(0) == uf.find(n * n - 1)) {
            return d;
        }
    }
    return 0;
}
