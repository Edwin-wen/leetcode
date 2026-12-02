// ============================================================================
// 947. 移除最多的同行或同列石头 - 方法一：并查集
// 【算法思路】
// 同行或同列的石头可以相互连通，同一个连通块内最终只需保留 1 块石头，其余石头均可按生成树叶子顺序依次移除，因此最大移除数等于总石头数减去连通分量数。
// 枚举所有石头对 (i, j)，若同行或同列则在并查集中执行按秩合并；每成功合并一次，连通分量数减少 1，可移除石头数增加 1，累加成功合并次数即为答案。
// 【图示推演】
// 例：stones = [[0,0], [0,1], [1,0], [2,2]]（共 4 块石头）
// 石0(0,0) 与 石1(0,1) 同行 -> 合并，ans=1
// 石0(0,0) 与 石2(1,0) 同列 -> 合并，ans=2
// 石3(2,2) 与其余均不同行同列 -> 独立连通块，最终 ans=2（4 - 2 = 2）。
// 【复杂度分析】
// 时间复杂度：O(n^2 * alpha(n))，枚举石头对并查集合并。空间复杂度：O(n)。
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
            // 路径压缩优化 find 操作
            this.p[x] = this.find(this.p[x]);
        }
        return this.p[x];
    }

    union(a: number, b: number): boolean {
        const [pa, pb] = [this.find(a), this.find(b)];
        if (pa === pb) {
            return false;
        }
        // 按集合大小合并两个连通块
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
    const n = stones.length;
    const uf = new UnionFind(n);
    let ans = 0;
    for (let i = 0; i < n; ++i) {
        for (let j = 0; j < i; ++j) {
            // 同行或同列时合并，成功合并一次即可多移除一块石头
            if (stones[i][0] === stones[j][0] || stones[i][1] === stones[j][1]) {
                ans += uf.union(i, j) ? 1 : 0;
            }
        }
    }
    return ans;
}
