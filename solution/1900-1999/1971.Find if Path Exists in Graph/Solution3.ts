// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法三：并查集
//
// 【算法思路】
// 1. 本题仅需判断无向图中两点是否连通，无需输出具体路径，适合使用并查集维护连通分量。
// 2. 遍历每条边 [u, v]，调用 union(u, v) 合并两端点所在集合（配合路径压缩与按秩/按大小合并）。
// 3. 最终只需判断 find(source) == find(destination) 即可。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
//   union(0, 1) -> {0, 1}, {2}
//   union(1, 2) -> {0, 1, 2}
//   find(0) == find(2) -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m * α(n))，其中 α 为反阿克曼函数，近似线性。
// 空间复杂度：O(n)，仅需存储并查集的父节点与集合大小数组，无需建邻接表。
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

function validPath(n: number, edges: number[][], source: number, destination: number): boolean {
    const uf = new UnionFind(n);
    // 将无向边两端点合并到同一连通分量
    edges.forEach(([u, v]) => uf.union(u, v));
    // 判断起点与终点是否属于同一连通分量
    return uf.find(source) === uf.find(destination);
}
