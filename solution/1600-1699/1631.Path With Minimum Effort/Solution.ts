// ============================================================================
// 1631. 最小体力消耗路径 - 方法一：Kruskal 思想 + 并查集
// 【算法思路】
// 将每个格子视为图的顶点，相邻两格的高度差绝对值视为无向边权，问题等价于求起点 (0, 0) 到终点 (m-1, n-1) 的最小瓶颈路径。
// 收集所有向右、向下的相邻边并按边权升序排序，依次用并查集合并边的两端点；一旦起点 0 与终点 m*n-1 首次连通，当前加入的边权即为最小体力消耗值。
// 【图示推演】
// 以 heights = [[1,2,2],[3,8,2],[5,3,5]] 为例：
// 边权 0：(0,1)-(0,2), (0,2)-(1,2) 合并
// 边权 1：(0,0)-(0,1) 合并
// 边权 2：(0,0)-(1,0), (1,0)-(2,0), (2,0)-(2,1), (2,1)-(2,2) 合并 -> 起点与终点连通，返回 2
// 【复杂度分析】
// 时间复杂度：O(mn log(mn))，边数约为 2mn，排序耗时 O(mn log(mn))。
// 空间复杂度：O(mn)，存储边集与并查集数组。
// ============================================================================

class UnionFind {
    private p: number[];
    private size: number[];

    constructor(n: number) {
        this.p = Array.from({ length: n }, (_, i) => i);
        this.size = Array(n).fill(1);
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

    connected(a: number, b: number): boolean {
        return this.find(a) === this.find(b);
    }
}

function minimumEffortPath(heights: number[][]): number {
    const m = heights.length;
    const n = heights[0].length;
    const uf = new UnionFind(m * n);
    const edges: number[][] = [];
    const dirs = [1, 0, 1];

    for (let i = 0; i < m; ++i) {
        for (let j = 0; j < n; ++j) {
            for (let k = 0; k < 2; ++k) {
                const x = i + dirs[k];
                const y = j + dirs[k + 1];
                if (x >= 0 && x < m && y >= 0 && y < n) {
                    const d = Math.abs(heights[i][j] - heights[x][y]);
                    // 收集所有相邻格子的无向边及高度差
                    edges.push([d, i * n + j, x * n + y]);
                }
            }
        }
    }

    // 按边权升序排列
    edges.sort((a, b) => a[0] - b[0]);

    for (const [h, a, b] of edges) {
        uf.union(a, b);
        // 当左上角与右下角首次连通时返回当前边权
        if (uf.connected(0, m * n - 1)) {
            return h;
        }
    }

    return 0;
}
