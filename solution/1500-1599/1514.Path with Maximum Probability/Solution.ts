// ============================================================================
// 1514. 概率最大的路径 - 方法一：堆优化 Dijkstra 算法
// 【算法思路】
// 边权均为 (0, 1] 内的概率，路径越长乘积越小，满足贪心最优子结构，可用最大化版本的 Dijkstra 算法求解。
// 维护 dist[i] 表示从起点到节点 i 的最大成功概率（起点初始化为 1，其余为 0），并用大根堆按当前概率从大到小弹出节点。
// 若弹出节点的概率小于已记录的 dist[a] 则跳过；否则松弛其所有邻接边，将更新后的更优状态入堆。
// 【图示推演】
// 以 n=3, edges=[[0,1],[1,2],[0,2]], succProb=[0.5,0.5,0.2], start=0, end=2 为例：
//   初始: dist=[1, 0, 0], pq=[(1.0, 0)]
//   弹出 (1.0, 0): 松弛 0->1 得 0.5, 0->2 得 0.2; dist=[1, 0.5, 0.2], pq=[(0.5,1), (0.2,2)]
//   弹出 (0.5, 1): 松弛 1->2 得 0.5*0.5=0.25 > 0.2; dist=[1, 0.5, 0.25], pq=[(0.25,2), (0.2,2)]
//   弹出 (0.25, 2) 与过期的 (0.2, 2) 后结束，返回 dist[2]=0.25。
// 【复杂度分析】
// 时间复杂度：O(m log m)，m 为边数，每条边最多触发一次入堆与出堆操作。
// 空间复杂度：O(n + m)，用于存储邻接表、dist 数组及优先队列。
// ============================================================================

function maxProbability(
    n: number,
    edges: number[][],
    succProb: number[],
    start_node: number,
    end_node: number,
): number {
    // 按概率降序构造大根堆
    const pq = new PriorityQueue<number[]>((a, b) => b[0] - a[0]);
    const g: [number, number][][] = Array.from({ length: n }, () => []);
    for (let i = 0; i < edges.length; ++i) {
        const [a, b] = edges[i];
        g[a].push([b, succProb[i]]);
        g[b].push([a, succProb[i]]);
    }
    const dist = Array.from({ length: n }, () => 0);
    dist[start_node] = 1;
    pq.enqueue([1, start_node]);
    while (!pq.isEmpty()) {
        const [w, a] = pq.dequeue();
        // 跳过堆中已被更优路径取代的过期状态
        if (dist[a] > w) {
            continue;
        }
        for (const [b, p] of g[a]) {
            const nw = w * p;
            // 若经由 a 到达 b 的概率更大，则更新 dist[b] 并入堆
            if (nw > dist[b]) {
                dist[b] = nw;
                pq.enqueue([nw, b]);
            }
        }
    }
    return dist[end_node];
}
