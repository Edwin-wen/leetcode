// ============================================================================
// 1627. 带阈值的图连通性 - 方法一：并查集 + 调和级数枚举倍数
// 【算法思路】
// 若两座城市存在大于 threshold 的公因数 z，则它们必然同为 z 的倍数；因此只需对每个 z ∈ (threshold, n]，将 z 与它的所有倍数 2z, 3z, ... 在并查集中合并，即可完整建立图的连通分量。
// 预处理完成后，对每个查询 [a, b]，只需在并查集中判断 find(a) == find(b) 即可在近乎 O(1) 时间内回答是否连通。
// 【图示推演】
// 以 n = 6, threshold = 2 为例：
// 枚举 z = 3：合并 (3, 6)；z = 4, 5, 6 无 <= 6 的更大倍数
// 连通块：{1}, {2}, {3, 6}, {4}, {5}
// 查询 [1,4]->false, [2,5]->false, [3,6]->true
// 【复杂度分析】
// 时间复杂度：O((n log n + q) * α(n))，枚举倍数的总次数为调和级数 O(n log n)，q 为查询数。
// 空间复杂度：O(n)，并查集父指针与秩数组占用 O(n) 空间。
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
            // 路径压缩查找根节点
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
}

function areConnected(n: number, threshold: number, queries: number[][]): boolean[] {
    const uf = new UnionFind(n + 1);
    for (let a = threshold + 1; a <= n; ++a) {
        // 枚举大于 threshold 的公因数 a 及其倍数进行合并
        for (let b = a * 2; b <= n; b += a) {
            uf.union(a, b);
        }
    }
    // 判断每组查询的两个城市是否连通
    return queries.map(([a, b]) => uf.find(a) === uf.find(b));
}
