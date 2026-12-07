// ============================================================================
// 3108. 带权图里旅途的最小代价 - 方法一：贪心 + 并查集
// 【算法思路】
// 按位与运算具有单调不增性质：参与运算的边越多，结果越小（或保持不变），且题目允许重复经过节点和边。
// 因此同一连通分量内任意两点之间的最小旅途代价，就是该连通分量内所有边权按位与的结果；若起点终点相同则代价为 0，若不在同一连通分量则无法到达返回 -1。
// 使用并查集先将所有边两端合并维护连通分量，再遍历所有边将边权按位与到所属连通分量根节点的 g[root] 上（初值 -1 即全 1），最后逐一回答查询。
// 【图示推演】
// 示例：n = 5, edges = [[0,1,7],[1,3,7],[1,2,1]], query = [[0,3],[3,4]]
// 1. 合并边：(0,1),(1,3),(1,2) -> 连通分量 {0,1,2,3}（设根为 0），独立点 {4}
// 2. 累加边权与值：g[0] = -1 & 7 & 7 & 1 = 1
// 3. 查询 [0,3]：find(0) == find(3) == 0 -> 返回 g[0] = 1
//    查询 [3,4]：find(3) != find(4) -> 返回 -1
// 【复杂度分析】
// 时间复杂度：O((n + m + q) * α(n))，其中 n、m、q 分别为节点数、边数和查询数，α 为反阿克曼函数。
// 空间复杂度：O(n)，用于存储并查集数组与各连通分量的按位与结果。
// ============================================================================

class UnionFind {
    p: number[];
    size: number[];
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

    union(a: number, b: number): boolean {
        const [pa, pb] = [this.find(a), this.find(b)];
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

    getSize(x: number): number {
        return this.size[this.find(x)];
    }
}

function minimumCost(n: number, edges: number[][], query: number[][]): number[] {
    const uf = new UnionFind(n);
    // 初始化各连通分量的边权按位与结果为 -1（二进制全 1）
    const g: number[] = Array(n).fill(-1);
    for (const [u, v, _] of edges) {
        // 将无向边两端节点合并到同一连通分量
        uf.union(u, v);
    }
    for (const [u, _, w] of edges) {
        const root = uf.find(u);
        // 将该边权按位与到所属连通分量根节点的最小代价中
        g[root] &= w;
    }
    const f = (u: number, v: number): number => {
        if (u === v) {
            return 0;
        }
        const [a, b] = [uf.find(u), uf.find(v)];
        // 同连通分量返回该分量全边按位与值，否则不可达返回 -1
        return a === b ? g[a] : -1;
    };
    return query.map(([u, v]) => f(u, v));
}
