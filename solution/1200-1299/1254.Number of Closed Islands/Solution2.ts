// ============================================================================
// 1254. 统计封闭岛屿的数目 - 方法二：并查集
//
// 【算法思路】
// 使用大小为 m * n + 1 的并查集维护陆地连通块，额外引入编号为 m * n 的虚拟节点代表「网格边界」。
// 第一遍遍历网格：若格子 (i, j) 位于边界，将其与虚拟节点 m * n 合并；若 (i, j) 为陆地，将其与下方、右方相邻的陆地合并。
// 第二遍遍历网格：对于每个陆地格子，若其所在集合的根节点恰好是它自身（说明既未与虚拟边界节点合并，又仅对每个内部连通块计数一次），则封闭岛屿数加 1。
//
// 【图示推演】
// 边界格子 -> 全部 union 到虚拟节点 m*n
// 内部陆地连通块 -> 仅内部互相 union，根为其内部某一陆地格
// 统计满足 grid[i][j]==0 且 find(i*n+j)==i*n+j 的格子数即为封闭岛屿数
//
// 【复杂度分析】
// 时间复杂度：O(m * n * alpha(m * n))，其中 alpha 为阿克曼反函数。
// 空间复杂度：O(m * n)，用于存储并查集父节点与集合大小数组。
// ============================================================================

function closedIsland(grid: number[][]): number {
    const m = grid.length;
    const n = grid[0].length;
    const uf = new UnionFind(m * n + 1);
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            if (i === 0 || i === m - 1 || j === 0 || j === n - 1) {
                // 边界格子统一与虚拟节点 m * n 合并
                uf.union(i * n + j, m * n);
            }
            if (grid[i][j] === 0) {
                if (i + 1 < m && grid[i + 1][j] === 0) {
                    // 合并相邻陆地格子形成连通块
                    uf.union(i * n + j, (i + 1) * n + j);
                }
                if (j + 1 < n && grid[i][j + 1] === 0) {
                    uf.union(i * n + j, i * n + j + 1);
                }
            }
        }
    }
    let ans = 0;
    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; j++) {
            // 根节点为自身的陆地格数量即为封闭岛屿数量
            if (grid[i][j] === 0 && uf.find(i * n + j) === i * n + j) {
                ++ans;
            }
        }
    }
    return ans;
}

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

    union(a: number, b: number): void {
        const [pa, pb] = [this.find(a), this.find(b)];
        if (pa === pb) {
            return;
        }
        if (this.size[pa] > this.size[pb]) {
            this.p[pb] = pa;
            this.size[pa] += this.size[pb];
        } else {
            this.p[pa] = pb;
            this.size[pb] += this.size[pa];
        }
    }
}
