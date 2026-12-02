// ============================================================================
// 1724. 检查边长度限制的路径是否存在 II - 方法一：可持久化并查集（按秩合并 + 时间戳）
//
// 【算法思路】
// 本题需要支持在线多次查询：仅使用边权严格小于 limit 的边时，两点 p 与 q 是否连通。
// 1. 构造阶段：将所有边按边权升序排列，依次加入并查集。合并时仅使用按秩合并（不做路径压缩，以保留历史树形结构），并将被挂载根节点指向父节点的边权记录到 version 数组中作为合并时刻。
// 2. 查询阶段：调用 find(x, limit)，仅沿着 version[x] < limit 的父指针向上跳跃；若 find(p, limit) == find(q, limit)，则说明在加入所有边权 < limit 的边后两点已连通。
//
// 【图示推演】
// 例：边按权升序加入：(2,3,1), (0,3,2), (1,2,3)
//   加 (2,3,1)：parent[2]=3, version[2]=1
//   加 (0,3,2)：parent[0]=3, version[0]=2
//   加 (1,2,3)：find(2)=3, parent[1]=3, version[1]=3
//   查询 query(2, 0, limit=3)：find(2,3)=3（1<3），find(0,3)=3（2<3）-> 相同，返回 true
//   查询 query(1, 3, limit=3)：find(1,3)=1（version[1]=3 不小于 3，停止上升）!= 3 -> 返回 false
//
// 【复杂度分析】
// - 时间复杂度：构造 O(E log E + E log V)，单次查询 O(log V)，其中 V 为节点数，E 为边数（按秩合并保证树高不超过 O(log V)）。
// - 空间复杂度：O(V)，用于存储 rank、parent、version 三个数组。
// ============================================================================

class PersistentUnionFind {
    private rank: number[];
    private parent: number[];
    private version: number[];

    constructor(n: number) {
        this.rank = Array(n).fill(0);
        this.parent = Array.from({ length: n }, (_, i) => i);
        this.version = Array(n).fill(Infinity);
    }

    find(x: number, t: number): number {
        // 仅沿合并时刻严格小于 t 的父边向上跳
        if (this.parent[x] === x || this.version[x] >= t) {
            return x;
        }
        return this.find(this.parent[x], t);
    }

    union(a: number, b: number, t: number): boolean {
        const pa = this.find(a, Infinity);
        const pb = this.find(b, Infinity);

        if (pa === pb) {
            return false;
        }

        // 按秩合并，记录被挂载根节点的合并边权 t
        if (this.rank[pa] > this.rank[pb]) {
            this.version[pb] = t;
            this.parent[pb] = pa;
        } else {
            this.version[pa] = t;
            this.parent[pa] = pb;
            if (this.rank[pa] === this.rank[pb]) {
                this.rank[pb]++;
            }
        }

        return true;
    }
}

class DistanceLimitedPathsExist {
    private puf: PersistentUnionFind;

    constructor(n: number, edgeList: number[][]) {
        this.puf = new PersistentUnionFind(n);
        // 按边权升序排序后依次合并建树
        edgeList.sort((a, b) => a[2] - b[2]);
        for (const [u, v, dis] of edgeList) {
            this.puf.union(u, v, dis);
        }
    }

    query(p: number, q: number, limit: number): boolean {
        // 查询在边权上限 limit 下两点是否连通
        return this.puf.find(p, limit) === this.puf.find(q, limit);
    }
}

/**
 * Your DistanceLimitedPathsExist object will be instantiated and called as such:
 * var obj = new DistanceLimitedPathsExist(n, edgeList)
 * var param_1 = obj.query(p,q,limit)
 */
