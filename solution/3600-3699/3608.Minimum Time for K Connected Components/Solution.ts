// ============================================================================
// 3608. 包含 K 个连通分量需要的最小时间 - 方法一：并查集
//
// 【算法思路】
// 正面随时间推移不断删边难以直接用并查集维护，因此将过程倒流：将所有边按移除时间升序排序，再从时间最大的边开始逆序加回图中。
// 初始时图中无边，连通分量数 cnt = n。每成功合并两个不同连通分量，cnt 减 1。
// 一旦 cnt 首次严格小于 k，说明若保留当前边（即 t 小于当前边的时间），连通分量数就不足 k，因此必须移除当前边，当前边的时间 t 即为最小时间；若全部边加完后 cnt 仍 >= k，则返回 0。
//
// 【图示推演】
// 以 n = 3, edges = [[0,1,2], [1,2,4]], k = 3 为例：
// 按时间降序加边，初始 cnt = 3
// 加入边 [1,2,4]：合并 1 与 2，cnt = 2 < 3 -> 立即返回 t = 4
// 说明在 t = 4 移除 [1,2] 及更早边后，图恰好有 3 个连通分量
//
// 【复杂度分析】
// 时间复杂度 O(m log m + m * alpha(n))，空间复杂度 O(n)，其中 n 为点数，m 为边数。
// ============================================================================

class UnionFind {
    p: number[];
    size: number[];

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
        if (pa === pb) return false;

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

function minTime(n: number, edges: number[][], k: number): number {
    // 将所有边按移除时间升序排序
    edges.sort((a, b) => a[2] - b[2]);

    const uf = new UnionFind(n);
    let cnt = n;

    // 时间倒流：从最晚被移除的边开始依次合并连通分量
    for (let i = edges.length - 1; i >= 0; i--) {
        const [u, v, t] = edges[i];

        if (uf.union(u, v)) {
            // 连通分量数首次小于 k 时，当前边的时间即为必须移除的最小时间
            if (--cnt < k) {
                return t;
            }
        }
    }

    return 0;
}
