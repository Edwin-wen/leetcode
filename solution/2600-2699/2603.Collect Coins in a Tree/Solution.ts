// ============================================================================
// 2603. 收集树中金币 - 方法一：拓扑排序
//
// 【算法思路】
// 1. 构建无向树的邻接表 g；第一阶段做拓扑剥叶，反复删除所有不含金币（coins[i] == 0）的叶子节点，直到剩余树的每个叶子都包含金币。
// 2. 因为可以在距离金币 2 步以内直接收集，所以第二阶段再连续剥去两层当前叶子节点（共 2 轮），剩余的连通骨架即为必须到达的节点集合。
// 3. 要从任意节点出发走遍骨架并回到起点，骨架中的每条边恰好经过 2 次，统计两端仍在骨架中的边数乘以 2 即为答案。
//
// 【图示推演】
// 示例1: coins = [1, 0, 0, 0, 0, 1], 链 0-1-2-3-4-5
// 阶段1: 叶子 0 和 5 均有金币，无需删除无金币叶子
// 阶段2 第1轮: 删叶子 0, 5 -> 剩 1-2-3-4
// 阶段2 第2轮: 删叶子 1, 4 -> 剩 2-3 (1 条边) -> 往返最少经过 1 * 2 = 2 条边
//
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)。
// ============================================================================

function collectTheCoins(coins: number[], edges: number[][]): number {
    const n = coins.length;
    const g: Set<number>[] = new Array(n).fill(0).map(() => new Set<number>());
    for (const [a, b] of edges) {
        g[a].add(b);
        g[b].add(a);
    }
    let q: number[] = [];
    for (let i = 0; i < n; ++i) {
        // 将无金币的叶子节点加入队列进行拓扑剥离
        if (coins[i] === 0 && g[i].size === 1) {
            q.push(i);
        }
    }
    while (q.length) {
        const i = q.pop()!;
        for (const j of g[i]) {
            g[j].delete(i);
            if (coins[j] === 0 && g[j].size === 1) {
                q.push(j);
            }
        }
        g[i].clear();
    }
    q = [];
    // 连续剥去两层叶子节点，保留必须访问的骨架
    for (let k = 0; k < 2; ++k) {
        for (let i = 0; i < n; ++i) {
            if (g[i].size === 1) {
                q.push(i);
            }
        }
        for (const i of q) {
            for (const j of g[i]) {
                g[j].delete(i);
            }
            g[i].clear();
        }
    }
    let ans = 0;
    for (const [a, b] of edges) {
        // 统计两端仍在骨架中的边数并乘以 2
        if (g[a].size > 0 && g[b].size > 0) {
            ans += 2;
        }
    }
    return ans;
}
