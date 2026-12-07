// ============================================================================
// 3600. 升级后最大生成树稳定性 - 方法一：二分查找 + 并查集
//
// 【算法思路】
// 生成树的稳定性是所有树边强度的最小值，具有单调性，因此可对答案稳定性 lim 进行二分查找。
// 先检验可行性与上界：将所有必选边加入并查集，若必选边成环则直接返回 -1，并记录必选边的最小强度 mn 作为二分上界；再加入所有边检查整图是否连通，不连通则返回 -1。
// 判定函数 check(lim) 中，先无代价合并所有强度 >= lim 的边，再最多消耗 k 次升级合并满足 2 * s >= lim 且能连通不同分量的边，最终判断连通分量数是否为 1。
//
// 【图示推演】
// 以 n = 3, edges = [[0,1,2,1], [1,2,3,0]], k = 1 为例：
// 必选边 [0,1] 强度 2 -> 上界 mn = 2，整图连通
// 二分检查 lim = 2：边 [0,1](2>=2) 与 [1,2](3>=2) 均无需升级即可连通全图 -> check(2) = true
// 最终返回最大稳定性 2
//
// 【复杂度分析】
// 时间复杂度 O((m * alpha(n) + n) * log M)，空间复杂度 O(n)，其中 n 为节点数，m 为边数，M 为边强度最大值。
// ============================================================================

class UnionFind {
    p: number[];
    size: number[];
    cnt: number;

    constructor(n: number) {
        this.p = Array.from({ length: n }, (_, i) => i);
        this.size = new Array(n).fill(1);
        this.cnt = n;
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

        this.cnt--;
        return true;
    }
}

let N: number;
let E: number[][];
let K: number;

function check(lim: number): boolean {
    const uf = new UnionFind(N);

    for (const [u, v, s] of E) {
        // 优先无代价合并所有原始强度已达到 lim 的边
        if (s >= lim) {
            uf.union(u, v);
        }
    }

    let rem = K;
    for (const [u, v, s] of E) {
        // 再利用至多 k 次升级机会，合并升级后满足 2*s >= lim 的边
        if (s * 2 >= lim && rem > 0) {
            if (uf.union(u, v)) {
                rem--;
            }
        }
    }

    return uf.cnt === 1;
}

function maxStability(n: number, edges: number[][], k: number): number {
    N = n;
    E = edges;
    K = k;

    const uf = new UnionFind(n);
    let mn = 1e6;

    for (const [u, v, s, must] of edges) {
        if (must) {
            mn = Math.min(mn, s);
            // 必选边不能成环，且其最小强度 mn 决定稳定性的上界
            if (!uf.union(u, v)) return -1;
        }
    }

    for (const [u, v] of edges) {
        uf.union(u, v);
    }

    if (uf.cnt > 1) return -1;

    let l = 1,
        r = mn;

    while (l < r) {
        // 在 [1, mn] 范围内二分查找最大可行稳定性
        const mid = (l + r + 1) >> 1;
        if (check(mid)) {
            l = mid;
        } else {
            r = mid - 1;
        }
    }

    return l;
}
