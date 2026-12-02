// ============================================================================
// 1102. 得分最高的路径 - 方法二：排序 + 按大小合并的并查集
//
// 【算法思路】
// 与方法一思路一致，将所有单元格按数值降序依次加入并查集，并与四方向上已加入的单元格合并，直到起点与终点属于同一集合。
// 本方法采用封装好的 UnionFind 类（带路径压缩与按大小合并），优化了合并过程中的树高，结构更清晰。
//
// 【图示推演】
// grid = [[5, 4, 5], [1, 2, 6], [7, 4, 6]], UnionFind(3*3)
//   激活 7, 6, 6, 5, 5 -> 起点 0 与终点 8 尚未连通
//   激活 4(0,1) -> uf.union 连通 0-(0,1)-(0,2)-(1,2)-8
//   检测到 uf.find(0) == uf.find(8)，停止循环返回 ans = 4。
//
// 【复杂度分析】
// 时间复杂度 O(mn * log(mn))，空间复杂度 O(mn)，其中 m、n 分别为矩阵行数和列数。
// ============================================================================

class UnionFind {
    private p: number[];
    private size: number[];

    constructor(n: number) {
        this.p = Array(n)
            .fill(0)
            .map((_, i) => i);
        this.size = Array(n).fill(1);
    }

    find(x: number): number {
        if (this.p[x] !== x) {
            this.p[x] = this.find(this.p[x]);
        }
        return this.p[x];
    }

    // 按集合大小合并两个连通分支
    union(a: number, b: number): boolean {
        const pa = this.find(a);
        const pb = this.find(b);
        if (pa === pb) {
            return false;
        }
        if (this.size[pa] > this.size[pb]) {
            this.p[pb] = pa;
            this.size[pa] += this.size[pb];
        } else {
            this.p[pa] = pb;
            this.size[pb] += this.size[pa];
        }
        return true;
    }
}

function maximumMinimumPath(grid: number[][]): number {
    const m = grid.length;
    const n = grid[0].length;
    const q: number[][] = [];
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            q.push([grid[i][j], i, j]);
        }
    }
    // 将所有网格按数值从大到小排序
    q.sort((a, b) => b[0] - a[0]);
    const dirs: number[] = [-1, 0, 1, 0, -1];
    const vis: boolean[][] = Array(m)
        .fill(0)
        .map(() => Array(n).fill(false));
    let ans = 0;
    const uf = new UnionFind(m * n);
    // 逐个激活高分格子并与已激活四邻域合并，直至首尾连通
    for (let k = 0; uf.find(0) !== uf.find(m * n - 1); ++k) {
        const [t, i, j] = q[k];
        ans = t;
        vis[i][j] = true;
        for (let d = 0; d < 4; ++d) {
            const [x, y] = [i + dirs[d], j + dirs[d + 1]];
            if (x >= 0 && x < m && y >= 0 && y < n && vis[x][y]) {
                uf.union(i * n + j, x * n + y);
            }
        }
    }
    return ans;
}
