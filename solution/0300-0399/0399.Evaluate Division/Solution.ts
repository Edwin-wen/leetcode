// ============================================================================
// 399. 除法求值 - 方法一：建有向图 + BFS 搜索路径乘积
//
// 【题目描述】
// 给你一个变量对数组 equations 和一个实数值数组 values 作为已知条件，其中 equations[i] = [A_i, B_i] 和 values[i] 共同表示等式 A_i / B_i = values[i] 。每个 A_i 或 B_i 是一个表示单个变量的字符串。
//
// 另有一些以数组 queries 表示的问题，其中 queries[j] = [C_j, D_j] 表示第 j 个问题，请你根据已知条件找出 C_j / D_j = ? 的结果作为答案。
//
// 返回 所有问题的答案 。如果存在某个无法确定的答案，则用 -1.0 替代这个答案。如果问题中出现了给定的已知条件中没有出现的字符串，也需要用 -1.0 替代这个答案。
//
// 注意：输入总是有效的。你可以假设除法运算中不会出现除数为 0 的情况，且不存在任何矛盾的结果。
//
// 注意：未在等式列表中出现的变量是未定义的，因此无法确定它们的答案。
//
// 示例 1：
//
// 输入：equations = [["a","b"],["b","c"]], values = [2.0,3.0], queries = [["a","c"],["b","a"],["a","e"],["a","a"],["x","x"]]
// 输出：[6.00000,0.50000,-1.00000,1.00000,-1.00000]
// 解释：
// 条件：a / b = 2.0, b / c = 3.0
// 问题：a / c = ?, b / a = ?, a / e = ?, a / a = ?, x / x = ?
// 结果：[6.0, 0.5, -1.0, 1.0, -1.0 ]
// 注意：x 是未定义的 => -1.0
//
// 示例 2：
//
// 输入：equations = [["a","b"],["b","c"],["bc","cd"]], values = [1.5,2.5,5.0], queries = [["a","c"],["c","b"],["bc","cd"],["cd","bc"]]
// 输出：[3.75000,0.40000,5.00000,0.20000]
//
// 示例 3：
//
// 输入：equations = [["a","b"]], values = [0.5], queries = [["a","b"],["b","a"],["a","c"],["x","y"]]
// 输出：[0.50000,2.00000,-1.00000,-1.00000]
//
// 提示：
//
// - 1 <= equations.length <= 20
//
// - equations[i].length == 2
//
// - 1 <= A_i.length, B_i.length <= 5
//
// - values.length == equations.length
//
// - 0.0 < values[i] <= 20.0
//
// - 1 <= queries.length <= 20
//
// - queries[i].length == 2
//
// - 1 <= C_j.length, D_j.length <= 5
//
// - A_i, B_i, C_j, D_j 由小写英文字母与数字组成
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
