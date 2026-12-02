// ============================================================================
// 1101. 彼此熟识的最早时间 - 方法二：排序 + 按秩（大小）合并并查集
// 【算法思路】
// 与方法一相同，先将日志按时间戳升序排序，再依次合并结交的两人并维护剩余连通分量数 n。
// 本方法将并查集封装为独立的 UnionFind 类，同时结合路径压缩与按集合大小合并（小树挂到大树下），union 仅在真正发生合并时返回 true，进一步保证树高平衡。
// 【图示推演】
// 以 n=4, logs=[[1,0,1], [2,2,3], [3,0,2]] 为例：
//   t=1 unite(0,1) 返回 true -> n=3, size[root]=2
//   t=2 unite(2,3) 返回 true -> n=2, size[root]=2
//   t=3 unite(0,2) 返回 true -> n=1 -> 全体连通，返回 3
// 【复杂度分析】
// 时间复杂度：O(m log m + m * α(n))，m 为日志条数；空间复杂度：O(n)，存储父节点与集合大小数组。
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
            // 路径压缩查找所属集合代表元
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
        // 按集合大小合并，小集合挂入大集合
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

function earliestAcq(logs: number[][], n: number): number {
    logs.sort((a, b) => a[0] - b[0]);
    const uf = new UnionFind(n);
    for (const [t, x, y] of logs) {
        // 成功合并且连通分量降至 1 时返回当前时间戳
        if (uf.union(x, y) && --n === 1) {
            return t;
        }
    }
    return -1;
}
