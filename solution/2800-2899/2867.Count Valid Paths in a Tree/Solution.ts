// ============================================================================
// 2867. 统计树中的合法路径数目 - 方法一：预处理 + 并查集 + 枚举
//
// 【算法思路】
// 合法路径恰好包含一个质数节点，先用埃氏筛预处理 [1, mx] 内的所有质数。
// 建图时仅将两端均为非质数的边用并查集合并，得到若干不含质数的连通块。
// 枚举每个质数节点 i，遍历其相邻的非质数连通块（大小依次为 c1, c2, ...），以 i 为端点的路径数为 sum(c)，以 i 为中间点的路径数为两两乘积之和。
//
// 【图示推演】
// 示例：n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]，质数：2, 3, 5
// 非质数节点：1, 4（无边相连，各自构成大小为 1 的连通块）
// 质数 2 相邻非质数块：{1}(cnt=1), {4}(cnt=1)：
//   经过 {1}: ans += 1 + 1*0 = 1, t = 1
//   经过 {4}: ans += 1 + 1*1 = 2, t = 2  (共 3 条: 1-2, 4-2, 1-2-4)
// 质数 3 相邻非质数块：{1}(cnt=1) => ans += 1  (共 4 条)
//
// 【复杂度分析】
// - 时间复杂度 O(n * alpha(n))，埃氏筛预处理后并查集操作近似线性。
// - 空间复杂度 O(n)，用于存储邻接表、并查集与质数表。
// ============================================================================

const mx = 100010;
const prime = Array(mx).fill(true);
prime[0] = prime[1] = false;
for (let i = 2; i <= mx; ++i) {
    if (prime[i]) {
        // 埃氏筛标记合数
        for (let j = i + i; j <= mx; j += i) {
            prime[j] = false;
        }
    }
}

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

function countPaths(n: number, edges: number[][]): number {
    const uf = new UnionFind(n + 1);
    const g: number[][] = Array(n + 1)
        .fill(0)
        .map(() => []);
    for (const [u, v] of edges) {
        g[u].push(v);
        g[v].push(u);
        // 两端均非质数时合并到同一非质数连通块
        if (!prime[u] && !prime[v]) {
            uf.union(u, v);
        }
    }
    let ans = 0;
    for (let i = 1; i <= n; ++i) {
        if (prime[i]) {
            let t = 0;
            for (let j of g[i]) {
                if (!prime[j]) {
                    const cnt = uf.getSize(j);
                    // 累加端点路径 cnt 与跨块路径 t*cnt
                    ans += cnt + t * cnt;
                    // 累计已处理的相邻非质数连通块大小
                    t += cnt;
                }
            }
        }
    }
    return ans;
}
