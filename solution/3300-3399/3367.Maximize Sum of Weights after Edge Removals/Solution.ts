// ============================================================================
// 3367. 移除边之后的权重最大和 - 方法一：树形 DP + 贪心
// 【算法思路】
// 无向树删边后要求每个节点度数不超过 k，等价于对每个子树维护两种状态：a 表示父边不保留（当前节点最多连 k 条孩子边）时的最大权和，b 表示父边已保留（当前节点最多再连 k-1 条孩子边）时的最大权和。
// 先累加所有孩子不连父边的最优值 s = sum(a)，若连上某条边 (u, v, w) 则净增量为 d = w + b - a；仅保留 d > 0 的增量并降序排序，分别取前 k 个与前 k-1 个累加即可。
// 【图示推演】
// 示例: edges = [[0,1,4],[0,2,2],[2,3,12],[2,4,6]], k = 2
// 树结构: 0 ──(4)── 1
//         └──(2)── 2 ──(12)── 3
//                  └──(6)─── 4
// 节点 2: 孩子增量 [12, 6]，k=2 -> a=18(选2条), b=12(选1条)
// 节点 0: 基准 s=0+18=18，孩子增量: 边(0,1)->4, 边(0,2)->2+12-18=-4(舍弃)
// 最终节点 0: a=18+4=22, b=18+4=22 -> 返回 max(22, 22) = 22
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个节点的正增量列表排序总计不超过 O(n log n)。空间复杂度：O(n)。
// ============================================================================

function maximizeSumOfWeights(edges: number[][], k: number): number {
    const n = edges.length + 1;
    const g: [number, number][][] = Array.from({ length: n }, () => []);
    for (const [u, v, w] of edges) {
        g[u].push([v, w]);
        g[v].push([u, w]);
    }
    // 后序 DFS 返回 [不连父边最大权和, 连父边最大权和]
    const dfs = (u: number, fa: number): [number, number] => {
        let s = 0;
        const t: number[] = [];

        for (const [v, w] of g[u]) {
            if (v === fa) continue;

            const [a, b] = dfs(v, u);
            s += a;
            // 计算保留孩子边 (u, v) 的净增量 w + b - a
            const d = w + b - a;
            if (d > 0) t.push(d);
        }

        // 降序排列正增量，贪心累加前 k-1 条与第 k 条
        t.sort((a, b) => b - a);
        for (let i = 0; i < Math.min(t.length, k - 1); i++) {
            s += t[i];
        }
        const s2 = s;
        if (t.length >= k) {
            s += t[k - 1];
        }

        return [s, s2];
    };

    const [x, y] = dfs(0, -1);
    return Math.max(x, y);
}
