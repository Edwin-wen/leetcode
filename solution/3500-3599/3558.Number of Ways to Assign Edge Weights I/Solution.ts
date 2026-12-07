// ============================================================================
// 3558. 给边赋权值的方案数 I - 方法一：DFS + 数学
// 【算法思路】
// 设从根节点 1 到最深叶子的路径包含 d 条边，每条边可选权值 1（奇）或 2（偶）。路径权值和为奇数，当且仅当路径上恰好有奇数条边被赋权为 1。
// 在 d 条边中选出奇数条赋权为 1 的方案数为 C(d,1) + C(d,3) + ... = 2^(d - 1)（对 10^9 + 7 取模）。
// 建无向树邻接表后从节点 1 出发 DFS 求最大深度 d，最后用快速幂计算 2^(d - 1) % (10^9 + 7)。
// 【图示推演】
// 以 edges = [[1, 2], [1, 3], [3, 4], [3, 5]] 为例：
// 树结构：1 -> 2 (深1)；1 -> 3 -> 4/5 (深2)
// 1. DFS 求得最大深度 d = 2（路径 1->3->4 含 2 条边）
// 2. 合法奇权和方案为 (1, 2) 和 (2, 1)，共 2^(2 - 1) = 2 种
// 【复杂度分析】
// 时间复杂度：O(n)，DFS 遍历树 O(n)，快速幂 O(log n)。
// 空间复杂度：O(n)，邻接表与递归栈占 O(n) 空间。
// ============================================================================

function assignEdgeWeights(edges: number[][]): number {
    const mod = 1_000_000_007;
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n + 1 }, () => []);

    for (const [u, v] of edges) {
        g[u].push(v);
        g[v].push(u);
    }

    // DFS 计算树的最大深度 d
    const dfs = (i: number, fa: number): number => {
        let res = 0;
        for (const j of g[i]) {
            if (j !== fa) {
                res = Math.max(res, dfs(j, i) + 1);
            }
        }
        return res;
    };

    // 使用 BigInt 实现快速幂防止大数乘法溢出
    const pow = (a: number, n: number, mod: number): number => {
        let res = 1n;
        let x = BigInt(a);
        const m = BigInt(mod);

        while (n > 0) {
            if (n & 1) {
                res = (res * x) % m;
            }
            x = (x * x) % m;
            n >>= 1;
        }

        return Number(res);
    };

    // 返回 2^(d-1) % mod
    return pow(2, dfs(1, 0) - 1, mod);
}
