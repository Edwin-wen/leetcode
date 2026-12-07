// ============================================================================
// 3387. 两天自由外汇交易后的最大货币数 - 方法一：双向建图 + DFS
// 【算法思路】
// 题目保证每天的汇率图无矛盾（任意环路乘积为 1，无套利机会），因此从 initialCurrency 出发做一次 DFS 即可唯一确定当天 1 单位 initialCurrency 能兑换到的每种可达货币数量 d[currency]。
// 分别对第 1 天和第 2 天建双向图（正向权 r、反向权 1/r）并 DFS 得到 d1 和 d2。第 2 天将 1 单位货币 c 换回 initialCurrency 的倍率为 1 / d2[c]，故枚举同时出现在 d1 和 d2 中的货币 c，取 d1[c] / d2[c] 的最大值即可。
// 【图示推演】
// 示例 1: init = EUR
// 第 1 天 DFS: d1 = {EUR: 1.0, USD: 2.0, JPY: 6.0}
// 第 2 天 DFS: d2 = {EUR: 1.0, CHF: 0.25, USD: 0.5, JPY: 1.0}
// 枚举中间货币 c: EUR->1/1=1, USD->2/0.5=4, JPY->6/1=6
// 取最大值 -> 返回 6.0
// 【复杂度分析】
// 时间复杂度：O(V + E)，其中 V 为货币种数，E 为汇率对数。空间复杂度：O(V + E)。
// ============================================================================

class Pair {
    constructor(
        public key: string,
        public value: number,
    ) {}
}

function maxAmount(
    initialCurrency: string,
    pairs1: string[][],
    rates1: number[],
    pairs2: string[][],
    rates2: number[],
): number {
    const d1 = build(pairs1, rates1, initialCurrency);
    const d2 = build(pairs2, rates2, initialCurrency);
    let ans = 0;
    for (const [currency, rate] of Object.entries(d2)) {
        if (currency in d1) {
            // 枚举中间货币，计算第 1 天换入再第 2 天换回的倍率
            ans = Math.max(ans, d1[currency] / rate);
        }
    }
    return ans;
}

function build(pairs: string[][], rates: number[], init: string): { [key: string]: number } {
    const g: { [key: string]: Pair[] } = {};
    const d: { [key: string]: number } = {};
    for (let i = 0; i < pairs.length; ++i) {
        const a = pairs[i][0];
        const b = pairs[i][1];
        const r = rates[i];
        if (!g[a]) g[a] = [];
        if (!g[b]) g[b] = [];
        // 建双向汇率图：正向 r、反向 1/r
        g[a].push(new Pair(b, r));
        g[b].push(new Pair(a, 1 / r));
    }
    dfs(g, d, init, 1.0);
    return d;
}

function dfs(
    g: { [key: string]: Pair[] },
    d: { [key: string]: number },
    a: string,
    v: number,
): void {
    if (a in d) {
        return;
    }

    d[a] = v;
    for (const pair of g[a] || []) {
        const b = pair.key;
        const r = pair.value;
        if (!(b in d)) {
            // DFS 累乘汇率求各货币兑换数量
            dfs(g, d, b, v * r);
        }
    }
}
