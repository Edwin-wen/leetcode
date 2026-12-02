// ============================================================================
// 947. 移除最多的同行或同列石头 - 方法二：并查集（行列映射优化）
// 【算法思路】
// 为避免两两枚举石头带来的 O(n^2) 开销，可将行号 x 与列号 y + m（m = 10001 作为偏移量区分行列）直接作为并查集节点。
// 遍历每块石头 (x, y)，将行节点 x 与列节点 y + m 合并；同一行或同一列的石头会自动连通到同一集合。最后统计所有石头行节点的不同根节点个数（即连通分量数），用石头总数减去该值即为答案。
// 【图示推演】
// 例：stones = [[0,0], [0,1], [1,0]]，偏移量 m = 10001
// (0,0)：合并 行0 与 列10001
// (0,1)：合并 行0 与 列10002 -> {行0, 列10001, 列10002}
// (1,0)：合并 行1 与 列10001 -> 全部连通为 1 个集合，答案 = 3 - 1 = 2。
// 【复杂度分析】
// 时间复杂度：O(n * alpha(m))，其中 m = 10001。空间复杂度：O(m)。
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

function removeStones(stones: number[][]): number {
    const m = 10001;
    const uf = new UnionFind(m << 1);
    for (const [x, y] of stones) {
        // 将行号 x 与偏移后的列号 y + m 合并
        uf.union(x, y + m);
    }
    const s = new Set<number>();
    for (const [x, _] of stones) {
        // 统计不同连通分量的根节点数
        s.add(uf.find(x));
    }
    // 返回石头总数减去连通分量数
    return stones.length - s.size;
}
