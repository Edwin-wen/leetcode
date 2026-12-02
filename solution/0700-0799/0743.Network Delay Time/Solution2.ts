// ============================================================================
// 743. 网络延迟时间 - 方法二：堆优化 Dijkstra 算法
//
// 【算法思路】
// 使用邻接表 g 存储有向带权边，并用小根堆（优先队列）维护候选二元组 (距离 d, 节点 u)。
// 每次从堆顶弹出当前距离最小的节点 (d, u)：若 d > dist[u] 说明该记录已被更短路径覆盖过，直接跳过；否则遍历 u 的邻接边 (v, w) 尝试松弛 dist[v] 并将新状态入堆。
// 所有可达节点松弛完毕后，返回 dist 中的最大值；若仍包含无穷大 inf 则返回 -1。
//
// 【图示推演】
// times = [[2,1,1],[2,3,1],[3,4,1]], n = 4, k = 2 (0-based 起点为 1)
// pq = [(0, 1)], dist = [inf, 0, inf, inf]
// 弹出 (0, 1) -> 松弛节点 0(d=1)、节点 2(d=1) 入堆: pq = [(1, 0), (1, 2)]
// 弹出 (1, 0) -> 无出边; 弹出 (1, 2) -> 松弛节点 3(d=2) 入堆: pq = [(2, 3)]
// 弹出 (2, 3) -> 结束 -> max(dist) = 2
//
// 【复杂度分析】
// 时间复杂度 O(m log m + n)，空间复杂度 O(n + m)，其中 n 为节点数，m 为边数。
// ============================================================================

function networkDelayTime(times: number[][], n: number, k: number): number {
    const g: [number, number][][] = Array.from({ length: n }, () => []);
    for (const [u, v, w] of times) {
        g[u - 1].push([v - 1, w]);
    }
    const dist: number[] = Array(n).fill(Infinity);
    dist[k - 1] = 0;
    const pq = new PriorityQueue<number[]>((a, b) => a[0] - b[0]);
    pq.enqueue([0, k - 1]);
    while (!pq.isEmpty()) {
        const [d, u] = pq.dequeue();
        // 过滤掉优先队列中的过期状态（d > dist[u]）
        if (d > dist[u]) {
            continue;
        }
        for (const [v, w] of g[u]) {
            // 松弛邻居节点 v 的最短路径并加入优先队列
            if (dist[v] > dist[u] + w) {
                dist[v] = dist[u] + w;
                pq.enqueue([dist[v], v]);
            }
        }
    }
    // 全部节点均可达时返回最大最短路径，否则返回 -1
    const ans = Math.max(...dist);
    return ans === Infinity ? -1 : ans;
}
