// ============================================================================
// 3367. 移除边之后的权重最大和 - 方法二：树形 DP + 显式栈
// 【题目描述】
// 存在一棵具有 n 个节点的无向树，节点编号为 0 到 n - 1。给你一个长度为 n - 1 的二维整数数组 edges，其中 edges[i] = [u_i, v_i, w_i] 表示在树中节点 u_i 和 v_i 之间有一条权重为 w_i 的边。
//
// 你的任务是移除零条或多条边，使得：
//
// - 每个节点与至多 k 个其他节点有边直接相连，其中 k 是给定的输入。
//
// - 剩余边的权重之和 最大化 。
//
// 返回在进行必要的移除后，剩余边的权重的 最大 可能和。
//
// 示例 1：
//
// 输入： edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
//
// 输出： 22
//
// 解释：
//
// [图示见题面]
//
// - 节点 2 与其他 3 个节点相连。我们移除边 [0, 2, 2]，确保没有节点与超过 k = 2 个节点相连。
//
// - 权重之和为 22，无法获得更大的和。因此，答案是 22。
//
// 示例 2：
//
// 输入： edges = [[0,1,5],[1,2,10],[0,3,15],[3,4,20],[3,5,5],[0,6,10]], k = 3
//
// 输出： 65
//
// 解释：
//
// - 由于没有节点与超过 k = 3 个节点相连，我们不移除任何边。
//
// - 权重之和为 65。因此，答案是 65。
//
// 提示：
//
// - 2 <= n <= 10^5
//
// - 1 <= k <= n - 1
//
// - edges.length == n - 1
//
// - edges[i].length == 3
//
// - 0 <= edges[i][0] <= n - 1
//
// - 0 <= edges[i][1] <= n - 1
//
// - 1 <= edges[i][2] <= 10^6
//
// - 输入保证 edges 形成一棵有效的树。
//
// 【算法思路】
// 当树退化为长度为 n <= 10^5 的链时，递归 DFS 可能导致调用栈溢出。改用显式栈模拟后序遍历，栈帧记录 (节点 u, 父节点 fa, 状态 state)。
// state=0 表示首次进入节点，先压回 (u, fa, 1) 再压入所有子节点；state=1 表示子树已结算完毕，收集孩子边正增量 w + reserve[v] - keep[v] 并降序贪心选取前 k-1 或 k 条，更新 reserve[u] 与 keep[u]。
// 【图示推演】
// 示例: edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
// 1. 压入 (0,-1,0) -> 弹出后压入 (0,-1,1), (1,0,0), (2,0,0)
// 2. 展开节点 2 -> 结算叶子 3, 4 后回到 (2,0,1): 增量 [12, 6] -> reserve[2]=12, keep[2]=18
// 3. 结算节点 1 -> reserve[1]=0, keep[1]=0
// 4. 回到 (0,-1,1): s=18, 增量 [4] (边(0,2)增量为 -4 忽略) -> keep[0]=22, reserve[0]=22
// 【复杂度分析】
// 时间复杂度：O(n log n)，所有节点排序增量列表的总开销为 O(n log n)。空间复杂度：O(n)。
// ============================================================================

function maximizeSumOfWeights(edges: number[][], k: number): number {
    const n = edges.length + 1;
    const g: [number, number][][] = Array.from({ length: n }, () => []);
    for (const [u, v, w] of edges) {
        g[u].push([v, w]);
        g[v].push([u, w]);
    }
    // keep/reserve 分别保存不连父边与预留父边时的最优值
    const keep = Array(n).fill(0);
    const reserve = Array(n).fill(0);
    const stk: [number, number, number][] = [[0, -1, 0]];
    while (stk.length) {
        const [u, fa, state] = stk.pop()!;
        // 首次进入压入结算标记 1，再将所有子节点压栈
        if (state === 0) {
            stk.push([u, fa, 1]);
            for (const [v] of g[u]) {
                if (v !== fa) {
                    stk.push([v, u, 0]);
                }
            }
        } else {
            let s = 0;
            const t: number[] = [];
            for (const [v, w] of g[u]) {
                if (v === fa) continue;
                const a = keep[v];
                const b = reserve[v];
                s += a;
                // 计算保留边 (u, v) 的净增量，仅保留正值
                const d = w + b - a;
                if (d > 0) t.push(d);
            }
            t.sort((a, b) => b - a);
            for (let i = 0; i < Math.min(t.length, k - 1); i++) {
                s += t[i];
            }
            // 贪心累加前 k-1 条得 reserve[u]，再尝试加第 k 条得 keep[u]
            reserve[u] = s;
            keep[u] = s + (t.length >= k ? t[k - 1] : 0);
        }
    }
    return Math.max(keep[0], reserve[0]);
}
