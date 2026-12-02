// ============================================================================
// 399. 除法求值 - 方法一：建有向图 + BFS 搜索路径乘积
//
// 【算法思路】
// 将每个等式 a / b = v 转化为有向图 g 中的两条带权有向边：a -> b（边权 v）与 b -> a（边权 1 / v）。
// 对每个查询 [c, d]：
// 1）若 c 或 d 未在图中出现，直接保持答案 -1；
// 2）若 c === d（且存在），比值恒为 1；
// 3）否则从 c 出发执行 BFS，队列记录 (当前节点, 从 c 到当前节点的累乘比值)，
//    借助 visited 集合避免环路重复访问，一旦扩展到目标节点 d 即得结果 v * multiplier。
//
// 【图示推演】
// 示例 equations = [[「a」,「b」], [「b」,「c」]], values = [2.0, 3.0]：
//   建图：a --(2.0)--> b --(3.0)--> c，反向边 b --(0.5)--> a, c --(1/3)--> b
//   查询 [「a」,「c」]：队列初始化 [「a」, 1]
//     弹出 (「a」, 1) -> 扩展 (「b」, 2.0)
//     弹出 (「b」, 2.0) -> 遇到目标 「c」，ans = 2.0 * 3.0 = 6.0。
//
// 【复杂度分析】
// 时间复杂度：O(N + Q * (V + E))，其中 N 为等式数，Q 为查询数，V、E 分别为点数与边数；空间复杂度：O(V + E)。
// ============================================================================

function calcEquation(equations: string[][], values: number[], queries: string[][]): number[] {
    const g: Record<string, [string, number][]> = {};
    const ans = Array.from({ length: queries.length }, () => -1);

    for (let i = 0; i < equations.length; i++) {
        const [a, b] = equations[i];
        // 建立双向带权有向图：a->b 权值为 values[i]，b->a 权值为其倒数
        (g[a] ??= []).push([b, values[i]]);
        (g[b] ??= []).push([a, 1 / values[i]]);
    }

    for (let i = 0; i < queries.length; i++) {
        const [c, d] = queries[i];
        const vis = new Set<string>();
        const q: [string, number][] = [[c, 1]];

        // 未出现过的变量或 c === d 的边界情况先行处理
        if (!g[c] || !g[d]) continue;
        if (c === d) {
            ans[i] = 1;
            continue;
        }

        for (const [current, v] of q) {
            if (vis.has(current)) continue;
            vis.add(current);

            for (const [intermediate, multiplier] of g[current]) {
                if (vis.has(intermediate)) continue;

                // BFS 一旦到达目标节点 d，累乘当前边权即为 c / d 的结果
                if (intermediate === d) {
                    ans[i] = v * multiplier;
                    break;
                }

                q.push([intermediate, v * multiplier]);
            }

            if (ans[i] !== -1) break;
        }
    }

    return ans;
}
