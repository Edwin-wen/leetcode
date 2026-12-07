// ============================================================================
// 3965. 任务完成时间 I - 方法二：显式栈
//
// 【算法思路】
// 当树退化为长链时递归深度可达 10^5，使用显式栈模拟后序遍历可避免栈溢出。
// 栈中保存 (节点, 状态)：状态 0 表示首次访问，若是叶子直接记录 baseTime[i]，否则压入 (i, 1) 再压入所有子节点 (j, 0)；状态 1 表示子节点已全部算完，汇总 earliest 与 latest 计算 fin[i]。
//
// 【图示推演】
// 示例：0(9) -> 1(5) -> 2(3)
// 入栈/出栈模拟后序：
//   弹出 (0,0) -> 压入 (0,1), (1,0)
//   弹出 (1,0) -> 压入 (1,1), (2,0)
//   弹出 (2,0) -> 叶子, fin[2] = 3
//   弹出 (1,1) -> fin[1] = 3 + (3-3+5) = 8
//   弹出 (0,1) -> fin[0] = 8 + (8-8+9) = 17
//
// 【复杂度分析】
// - 时间复杂度：O(n)，每个节点最多入栈出栈两次。
// - 空间复杂度：O(n)，邻接表、完成时间数组及显式栈共占用 O(n) 空间。
// ============================================================================

function finishTime(n: number, edges: number[][], baseTime: number[]): number {
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        g[u].push(v);
    }
    const fin = Array(n).fill(0);
    // 显式栈记录 (节点, 状态) 实现非递归后序遍历
    const stk: number[][] = [[0, 0]];
    while (stk.length) {
        const [i, state] = stk.pop()!;
        if (state === 0) {
            if (g[i].length === 0) {
                fin[i] = baseTime[i];
            } else {
                // 非叶节点压入结算状态 1 后再将子节点入栈
                stk.push([i, 1]);
                for (const j of g[i]) {
                    stk.push([j, 0]);
                }
            }
        } else {
            let earliest = Number.MAX_SAFE_INTEGER;
            let latest = -Number.MAX_SAFE_INTEGER;
            for (const j of g[i]) {
                earliest = Math.min(earliest, fin[j]);
                latest = Math.max(latest, fin[j]);
            }
            // 根据子节点完成时间的极值计算当前节点的完成时间
            const ownDuration = latest - earliest + baseTime[i];
            fin[i] = latest + ownDuration;
        }
    }
    return fin[0];
}
