// ============================================================================
// 1443. 收集树上所有苹果的最少时间 - 方法二：显式栈后序遍历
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
