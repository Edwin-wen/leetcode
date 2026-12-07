// ============================================================================
// 3310. 移除可疑的方法 - 方法二：两次显式栈
// 【算法思路】
// 当调用链长度达到 n = 10^5 时，递归 DFS 可能导致调用栈溢出，因此改用显式栈实现两次图遍历。
// 第一次用显式栈从 k 沿有向图 g 标记可疑集合 suspicious；第二次从所有非可疑节点出发，用显式栈沿无向图 f 将可达节点撤销可疑标记，最后收集所有非可疑节点。
// 【图示推演】
// n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
// 显式栈 1 (有向图 g, 起点 0): 标记 suspicious = {0, 1, 2}
// 显式栈 2 (无向图 f, 非可疑起点 3): 仅访问 {3, 4}，未触及 {0, 1, 2}
// 最终移除 {0, 1, 2}，返回 [3, 4]
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为方法数，m 为调用关系数。
// 空间复杂度：O(n + m)，用于邻接表与显式栈。
// ============================================================================

function remainingMethods(n: number, k: number, invocations: number[][]): number[] {
    const suspicious: boolean[] = Array(n).fill(false);
    const vis: boolean[] = Array(n).fill(false);
    const f: number[][] = Array.from({ length: n }, () => []);
    const g: number[][] = Array.from({ length: n }, () => []);

    for (const [a, b] of invocations) {
        f[a].push(b);
        f[b].push(a);
        g[a].push(b);
    }

    suspicious[k] = true;
    let stk: number[] = [k];
    // 第一次显式栈遍历：沿有向图 g 标记从 k 可达的可疑方法
    while (stk.length) {
        const i = stk.pop()!;
        for (const j of g[i]) {
            if (!suspicious[j]) {
                suspicious[j] = true;
                stk.push(j);
            }
        }
    }

    for (let i = 0; i < n; i++) {
        if (suspicious[i] || vis[i]) {
            continue;
        }
        vis[i] = true;
        stk = [i];
        // 第二次显式栈遍历：从非可疑节点沿无向图 f 撤销可疑标记
        while (stk.length) {
            const u = stk.pop()!;
            for (const j of f[u]) {
                if (!vis[j]) {
                    suspicious[j] = false;
                    vis[j] = true;
                    stk.push(j);
                }
            }
        }
    }

    // 过滤返回所有非可疑方法
    return Array.from({ length: n }, (_, i) => i).filter(i => !suspicious[i]);
}
