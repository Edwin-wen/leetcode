// ============================================================================
// 2608. 图中的最短环 - 方法二：枚举点 + BFS
// 【算法思路】
// 构建无向图邻接表 g 后，枚举每个顶点作为源点执行 BFS，队列中同时记录当前节点 u 及其父节点 fa。
// BFS 扩展邻居 v 时，若 v 未访问过则更新 dist[v] = dist[u] + 1 并入队；
// 若 v 已访问过且 v != fa，说明从源点出发存在两条不同路径到达 (u, v)，闭合出一个环，长度为 dist[u] + dist[v] + 1，更新全局最小值。
// 【图示推演】
// 从源点 0 出发 BFS (环 0-1-2-0)：
//   出队 (0, fa=-1): 扩展 1(dist=1, fa=0), 2(dist=1, fa=0)
//   出队 (1, fa=0): 邻居 2 已访问且 2 != 0 -> 环长 = dist[1] + dist[2] + 1 = 3
//   枚举所有源点取最小环长，若仍为无穷大则返回 -1
// 【复杂度分析】
// 时间复杂度：O(n * (n + m))，其中 n 为顶点数，m 为边数。
// 空间复杂度：O(n + m)。
// ============================================================================

function findShortestCycle(n: number, edges: number[][]): number {
    const g: number[][] = new Array(n).fill(0).map(() => []);
    for (const [u, v] of edges) {
        g[u].push(v);
        g[v].push(u);
    }
    const inf = 1 << 30;
    let ans = inf;
    const bfs = (u: number) => {
        const dist: number[] = new Array(n).fill(-1);
        dist[u] = 0;
        // 队列存储 [当前节点, 父节点]
        const q: number[][] = [[u, -1]];
        let ans = inf;
        while (q.length) {
            const p = q.shift()!;
            u = p[0];
            const fa = p[1];
            for (const v of g[u]) {
                if (dist[v] < 0) {
                    dist[v] = dist[u] + 1;
                    q.push([v, u]);
                // 遇到非父节点的已访问邻居即构成环，更新最小环长
                } else if (v !== fa) {
                    ans = Math.min(ans, dist[u] + dist[v] + 1);
                }
            }
        }
        return ans;
    };
    // 以每个顶点为起点做 BFS
    for (let i = 0; i < n; ++i) {
        ans = Math.min(ans, bfs(i));
    }
    return ans < inf ? ans : -1;
}
