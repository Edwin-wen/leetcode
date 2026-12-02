// ============================================================================
// 1931. 用三种不同颜色为网格涂色 - 方法一：状态压缩 + 动态规划
//
// 【算法思路】
// 网格行数 m <= 5，每一列的涂色方案可用 m 位三进制数（0..3^m - 1）表示。
// 先筛选出列内相邻行颜色均不同的合法状态集合 valid，再预处理合法相邻列状态转移表 d（两列对应行颜色均不同）。
// 设 f[i] 为当前列处于状态 i 的涂色方案数，初始首列所有合法状态为 1，按列滚动转移 n - 1 轮，最终求和取模。
//
// 【图示推演】
// 以 m = 1, n = 2 为例（3^1 = 3 种状态：0=红, 1=绿, 2=蓝）：
//   合法单列状态 valid = {0, 1, 2}，转移表 d[0]={1,2}, d[1]={0,2}, d[2]={0,1}
//   第 1 列：f = [1, 1, 1]
//   第 2 列：g[0]=f[1]+f[2]=2, g[1]=2, g[2]=2 → 总方案数 = 2 + 2 + 2 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n * S^2 + m * 3^m)，其中 S <= 3 * 2^(m-1) 为合法单列状态数（m=5 时 S=48）。
// 空间复杂度：O(S^2 + 3^m)，用于存储转移表 d 与滚动 DP 数组。
// ============================================================================

function colorTheGrid(m: number, n: number): number {
    const f1 = (x: number): boolean => {
        let last = -1;
        for (let i = 0; i < m; ++i) {
            // 检验单列三进制编码中相邻行是否同色
            if (x % 3 === last) {
                return false;
            }
            last = x % 3;
            x = Math.floor(x / 3);
        }
        return true;
    };
    const f2 = (x: number, y: number): boolean => {
        for (let i = 0; i < m; ++i) {
            // 检验相邻两列编码在对应行上是否同色
            if (x % 3 === y % 3) {
                return false;
            }
            x = Math.floor(x / 3);
            y = Math.floor(y / 3);
        }
        return true;
    };
    const mx = 3 ** m;
    const valid = new Set<number>();
    const f: number[] = Array(mx).fill(0);
    for (let i = 0; i < mx; ++i) {
        if (f1(i)) {
            valid.add(i);
            f[i] = 1;
        }
    }
    const d: Map<number, number[]> = new Map();
    for (const i of valid) {
        for (const j of valid) {
            if (f2(i, j)) {
                d.set(i, (d.get(i) || []).concat(j));
            }
        }
    }
    const mod = 10 ** 9 + 7;
    for (let k = 1; k < n; ++k) {
        const g: number[] = Array(mx).fill(0);
        for (const i of valid) {
            for (const j of d.get(i) || []) {
                // 按列滚动累加所有兼容前驱状态的方案数
                g[i] = (g[i] + f[j]) % mod;
            }
        }
        f.splice(0, f.length, ...g);
    }
    let ans = 0;
    for (const x of f) {
        ans = (ans + x) % mod;
    }
    return ans;
}
