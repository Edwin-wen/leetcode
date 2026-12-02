// ============================================================================
// 2581. 统计可能的树根数目 - 方法二：换根 DP + 显式栈
//
// 【算法思路】
// 换根 DP 原理与方法一完全一致，但当树退化为长度为 10^5 的链时，递归 DFS 可能导致调用栈溢出。
// 本方法用两个显式栈迭代完成两遍遍历：
//   1) 第一遍栈 stk 存放 (i, fa)，从 0 出发累加所有顺向边 gs[(i, j)] 得到以 0 为根的猜中数 cnt；
//   2) 第二遍栈 walk 存放 (i, fa, c)，直接将换根后的猜中数 c - gs[(i, j)] + gs[(j, i)] 随栈帧压入，
//      出栈时若 c >= k 则 ans++，无需回溯恢复全局变量。
//
// 【图示推演】
// 以 0 - 1 - 2 为例，guesses = [[0,1], [1,0]]：
//   第一遍栈：从 0 到 1 命中 (0,1) -> cnt = 1
//   第二遍栈：初始 (0, -1, 1) -> 压入 (1, 0, 1 - 1 + 1 = 1) -> 压入 (2, 1, 1 - 0 + 0 = 1)
//   每次弹出检查 c >= k 并累计合法树根数。
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点与每条边均只处理常数次。
// 空间复杂度：O(n + m)，邻接表、哈希表及显式栈共占 O(n + m) 空间。
// ============================================================================

function rootCount(edges: number[][], guesses: number[][], k: number): number {
    const n = edges.length + 1;
    const g: number[][] = Array.from({ length: n }, () => []);
    const gs: Map<number, number> = new Map();
    const f = (i: number, j: number) => i * n + j;
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    for (const [a, b] of guesses) {
        const x = f(a, b);
        gs.set(x, (gs.get(x) || 0) + 1);
    }
    let cnt = 0;
    // 第一遍显式栈遍历统计 0 为根时的猜中数
    const stk: number[][] = [[0, -1]];
    while (stk.length) {
        const [i, fa] = stk.pop()!;
        for (const j of g[i]) {
            if (j !== fa) {
                cnt += gs.get(f(i, j)) || 0;
                stk.push([j, i]);
            }
        }
    }
    let ans = 0;
    // 第二遍显式栈换根遍历，栈帧记录各节点为根时的猜中数
    const walk: number[][] = [[0, -1, cnt]];
    while (walk.length) {
        const [i, fa, c] = walk.pop()!;
        if (c >= k) {
            ans++;
        }
        for (const j of g[i]) {
            if (j !== fa) {
                const a = gs.get(f(i, j)) || 0;
                const b = gs.get(f(j, i)) || 0;
                // 换根至邻点 j 并压入更新后的猜中计数
                walk.push([j, i, c - a + b]);
            }
        }
    }
    return ans;
}
