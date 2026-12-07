// ============================================================================
// 3535. 单位转换 II - 方法一：DFS + 模逆元
// 【算法思路】
// 转换关系构成一棵以 0 为根的有向树。先从根节点 0 出发 DFS 累乘边权，求出 res[i] 表示 1 个单位 0 等于多少个单位 i（对 MOD = 10^9 + 7 取模）。
// 对于任意查询 (unitA, unitB)，1 个 unitA 等于 res[unitB] / res[unitA] 个 unitB。
// 由于 MOD = 10^9 + 7 是质数，根据费马小定理，res[unitA] 的乘法逆元为 res[unitA]^(MOD - 2) % MOD，用快速幂计算即可。
// 【图示推演】
// 以 conversions = [[0, 1, 2], [0, 2, 6]], queries = [[1, 2], [1, 0]] 为例：
// 1. DFS 求基准转换值：res[0] = 1, res[1] = 2, res[2] = 6
// 2. 查询 [1, 2]：res[2] * inv(res[1]) = 6 * 2^(-1) ≡ 3 (mod 10^9+7)
// 3. 查询 [1, 0]：res[0] * inv(res[1]) = 1 * 2^(-1) ≡ 500000004 (mod 10^9+7)
// 【复杂度分析】
// 时间复杂度：O(n + q log MOD)，DFS 遍历 O(n)，每次查询快速幂求逆元 O(log MOD)。
// 空间复杂度：O(n)，用于存储邻接表、res 数组与递归栈。
// ============================================================================

function queryConversions(conversions: number[][], queries: number[][]): number[] {
    const mod = BigInt(1e9 + 7);
    const n = conversions.length + 1;

    const g: { t: number; w: number }[][] = Array.from({ length: n }, () => []);
    for (const [s, t, w] of conversions) {
        g[s].push({ t, w });
    }

    const res: number[] = Array(n).fill(0);

    const dfs = (s: number, mul: number): void => {
        res[s] = mul;
        for (const { t, w } of g[s]) {
            // 使用 BigInt 防止乘法溢出，DFS 计算各单位相对 0 的倍数
            dfs(t, Number((BigInt(mul) * BigInt(w)) % mod));
        }
    };
    dfs(0, 1);

    // 基于 BigInt 的快速幂，用于求模逆元
    const qpow = (x: number, n: number): number => {
        let res = 1n;
        let a = BigInt(x);
        while (n > 0) {
            if (n & 1) {
                res = (res * a) % mod;
            }
            a = (a * a) % mod;
            n >>= 1;
        }
        return Number(res);
    };

    const ans: number[] = [];
    for (const [x, y] of queries) {
        // 计算 res[y] * inv(res[x]) % mod 得到查询结果
        ans.push(Number((BigInt(res[y]) * BigInt(qpow(res[x], 1e9 + 5))) % mod));
    }
    return ans;
}
