// ============================================================================
// 1443. 收集树上所有苹果的最少时间 - 方法二：显式栈后序遍历
// 【题目描述】
// 给你一棵有 n 个节点的无向树，节点编号为 0 到 n-1 ，它们中有一些节点有苹果。通过树上的一条边，需要花费 1 秒钟。你从 节点 0 出发，请你返回最少需要多少秒，可以收集到所有苹果，并回到节点 0 。
//
// 无向树的边由 edges 给出，其中 edges[i] = [from_i, to_i] ，表示有一条边连接 from 和 to_i 。除此以外，还有一个布尔数组 hasApple ，其中 hasApple[i] = true 代表节点 i 有一个苹果，否则，节点 i 没有苹果。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,true,true,false]
// 输出：8
// 解释：上图展示了给定的树，其中红色节点表示有苹果。一个能收集到所有苹果的最优方案由绿色箭头表示。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,true,false,false,true,false]
// 输出：6
// 解释：上图展示了给定的树，其中红色节点表示有苹果。一个能收集到所有苹果的最优方案由绿色箭头表示。
//
// 示例 3：
//
// 输入：n = 7, edges = [[0,1],[0,2],[1,4],[1,5],[2,3],[2,6]], hasApple = [false,false,false,false,false,false,false]
// 输出：0
//
// 提示：
//
// - 1 <= n <= 10^5
//
// - edges.length == n - 1
//
// - edges[i].length == 2
//
// - 0 <= a_i < b_i <= n - 1
//
// - hasApple.length == n
//
// 【算法思路】
// 当树退化为长度为 10^5 的链时，递归 DFS 可能导致栈溢出，因此改用显式栈模拟后序遍历。
// 栈中存储三元组 (u, fa, state)：state=0 表示首次访问，先压入 (u, fa, 1) 再压入所有非父邻居；state=1 表示子树已处理完毕，汇总子节点代价 nxt，若当前节点有苹果或 nxt > 0，则 cost[u] = nxt + (u == 0 ? 0 : 2)。
// 【图示推演】
// 树：0 - 1 - 4(苹果), 0 - 2(苹果)
// 后序弹出顺序：4 -> 1 -> 2 -> 0
// cost[4] = 2 -> cost[1] = 2 + 2 = 4; cost[2] = 2 -> cost[0] = 4 + 2 = 6
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，避免递归爆栈。
// ============================================================================

function minTime(n: number, edges: number[][], hasApple: boolean[]): number {
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        g[u].push(v);
        g[v].push(u);
    }
    const cost = Array(n).fill(0);
    const stk: [number, number, number][] = [[0, -1, 0]];
    while (stk.length) {
        const [u, fa, state] = stk.pop()!;
        if (state === 0) {
            // 首次访问 u：压入后序结算标记 state=1，再压入所有子节点
            stk.push([u, fa, 1]);
            for (const v of g[u]) {
                if (v !== fa) {
                    stk.push([v, u, 0]);
                }
            }
        } else {
            let next = 0;
            for (const v of g[u]) {
                if (v !== fa) {
                    // 后序结算阶段：累加所有子节点的往返耗时
                    next += cost[v];
                }
            }
            if (hasApple[u] || next > 0) {
                // 当前节点有苹果或子树需访问时，加上进入 u 的往返代价（根为 0，其余为 2）
                cost[u] = next + (u === 0 ? 0 : 2);
            }
        }
    }
    return cost[0];
}
