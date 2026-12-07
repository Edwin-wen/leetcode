// ============================================================================
// 3112. 访问消失节点的最少时间 - 方法一：堆优化的 Dijkstra
// 【算法思路】
// 无向图边权非负，求从起点 0 到其余各点的最短时间，适合使用堆优化的 Dijkstra 算法。
// 由于节点 v 会在 disappear[v] 时刻消失，松弛边 (u, v, w) 时不仅要求 dist[u] + w < dist[v]，还必须满足 dist[u] + w < disappear[v]，否则该路径无法在消失前到达 v。
// 算法结束后，若 dist[i] < disappear[i] 则记录 dist[i]，否则说明无法在消失前到达，记录为 -1。
// 【图示推演】
// 示例：n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,1,5]
// 初始：dist = [0, INF, INF]，小根堆 pq = [(0, 0)]
// 弹出 (0, 0)：松弛 (0,1,2) -> 0+2 >= disappear[1]=1 不可达；松弛 (0,2,4) -> 0+4 < 5，dist[2]=4，入堆 (4,2)
// 弹出 (4, 2)：松弛 (2,1,1) -> 4+1 >= 1 不可达；堆空结束
// 结果：dist = [0, INF, 4] -> answer = [0, -1, 4]
// 【复杂度分析】
// 时间复杂度：O(m log m)，其中 m 为边数，每条边至多触发一次入堆操作。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组与优先队列。
// ============================================================================

function minimumTime(n: number, edges: number[][], disappear: number[]): number[] {
    const g: [number, number][][] = Array.from({ length: n }, () => []);
    for (const [u, v, w] of edges) {
        // 构建无向图邻接表
        g[u].push([v, w]);
        g[v].push([u, w]);
    }
    const dist = Array.from({ length: n }, () => Infinity);
    dist[0] = 0;
    const pq = new PriorityQueue({
        compare: (a, b) => (a[0] === b[0] ? a[1] - b[1] : a[0] - b[0]),
    });
    pq.enqueue([0, 0]);
    while (pq.size() > 0) {
        const [du, u] = pq.dequeue()!;
        // 跳过优先队列中已过时的较长距离记录
        if (du > dist[u]) {
            continue;
        }
        for (const [v, w] of g[u]) {
            // 仅当新路径更短且严格早于节点 v 消失时刻时才松弛
            if (dist[v] > dist[u] + w && dist[u] + w < disappear[v]) {
                dist[v] = dist[u] + w;
                pq.enqueue([dist[v], v]);
            }
        }
    }
    // 过滤未能在消失前到达的节点，记为 -1
    return dist.map((a, i) => (a < disappear[i] ? a : -1));
}
