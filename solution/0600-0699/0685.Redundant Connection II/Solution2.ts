// ============================================================================
// 685. 冗余连接 II - 方法二：入度统计 + 并查集（按秩合并模板）
//
// 【算法思路】
// 与方法一分类讨论完全一致，将并查集封装为带「路径压缩」与「按集合大小合并」的 UnionFind 模板。
// 先统计每个节点的入度，若存在入度为 2 的节点，收集指向它的两条边索引 dup[0]、dup[1]；优先假设删除靠后的 dup[1]，用 uf.union 校验其余边是否无环，若成环则改删 dup[0]。
// 若无入度为 2 的节点，则附加边必然指向原根节点形成有向环，顺序调用 uf.union 直到首次返回 false 即为冗余边。
//
// 【图示推演】
// 示例：edges = [[1,2], [1,3], [2,3]]
// 入度统计：ind = [0, 1, 2] -> 节点 3 入度为 2，dup = [1([1,3]), 2([2,3])]
// 跳过 dup[1]=[2,3]，检验 [1,2] 与 [1,3]：uf.union 均返回 true（无环）
// 因此保留前边、删去较后出现的 dup[1] = [2,3]
//
// 【复杂度分析】
// - 时间复杂度：O(n * alpha(n))，其中 alpha 为反阿克曼函数。
// - 空间复杂度：O(n)，入度数组与并查集各占用 O(n) 空间。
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
        const [pa, pb] = [this.find(a), this.find(b)];
        // 同根则合并失败，表明存在环
        if (pa === pb) {
            return false;
        }
        // 按 size 合并两棵树以降低路径长度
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

function findRedundantDirectedConnection(edges: number[][]): number[] {
    const n = edges.length;
    const ind: number[] = Array(n).fill(0);
    // 统计各节点入度
    for (const [_, v] of edges) {
        ++ind[v - 1];
    }
    const dup: number[] = [];
    for (let i = 0; i < n; ++i) {
        // 记录入度为 2 节点对应的两条入边索引
        if (ind[edges[i][1] - 1] === 2) {
            dup.push(i);
        }
    }
    const uf = new UnionFind(n);
    if (dup.length) {
        for (let i = 0; i < n; ++i) {
            // 先跳过较晚的 dup[1] 建树，若仍成环则删较早的 dup[0]
            if (i === dup[1]) {
                continue;
            }
            if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
                return edges[dup[0]];
            }
        }
        return edges[dup[1]];
    }
    for (let i = 0; ; ++i) {
        // 不存在入度为 2 的节点时，返回首条成环边
        if (!uf.union(edges[i][0] - 1, edges[i][1] - 1)) {
            return edges[i];
        }
    }
}
