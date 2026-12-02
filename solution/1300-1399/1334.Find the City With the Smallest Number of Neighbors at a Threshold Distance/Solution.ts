// ============================================================================
// 1334. 阈值距离内邻居最少的城市 - 方法一：Dijkstra 算法
// 【算法思路】
// 构建无向带权图的邻接矩阵 g，对每个城市作为源点运行朴素 O(n^2) Dijkstra 算法，求出其到所有其他城市的最短距离并统计不超过 distanceThreshold 的城市数。
// 从编号 n-1 倒序枚举到 0，仅在可达城市数严格更小时更新答案，从而在数量并列时自然保留编号最大的城市。
// 【图示推演】
// 示例: n = 4, edges = [[0,1,3],[1,2,1],[1,3,4],[2,3,1]], threshold = 4
// 从 i=3 倒序跑 Dijkstra:
// i=3: dist=[5,2,1,0] -> 阈值内有 {1,2,3} 共 3 个(含自身) -> cnt=3, ans=3
// i=2: dist=[4,1,0,1] -> 阈值内共 4 个 -> 不更新
// i=1: dist=[3,0,1,2] -> 阈值内共 4 个 -> 不更新
// i=0: dist=[0,3,4,5] -> 阈值内共 3 个 (不严格小于 3) -> 保持 ans = 3
// 【复杂度分析】
// 时间复杂度：O(n^3)，对 n 个起点分别执行 O(n^2) 朴素 Dijkstra。
// 空间复杂度：O(n^2)，存储邻接矩阵 g。
// ============================================================================

function findTheCity(n: number, edges: number[][], distanceThreshold: number): number {
    const g: number[][] = Array.from({ length: n }, () => Array(n).fill(Infinity));
    const dist: number[] = Array(n).fill(Infinity);
    const vis: boolean[] = Array(n).fill(false);
    for (const [f, t, w] of edges) {
        g[f][t] = g[t][f] = w;
    }

    const dijkstra = (u: number): number => {
        dist.fill(Infinity);
        vis.fill(false);
        dist[u] = 0;
        for (let i = 0; i < n; ++i) {
            let k = -1;
            for (let j = 0; j < n; ++j) {
                // 寻找未访问节点中 dist 最小的点 k
                if (!vis[j] && (k === -1 || dist[j] < dist[k])) {
                    k = j;
                }
            }
            vis[k] = true;
            for (let j = 0; j < n; ++j) {
                // 以 k 为中转松弛其余节点的最短距离
                dist[j] = Math.min(dist[j], dist[k] + g[k][j]);
            }
        }
        return dist.filter(d => d <= distanceThreshold).length;
    };

    let ans = n;
    let cnt = Infinity;
    // 倒序枚举城市编号，数量相同时保留较大编号
    for (let i = n - 1; i >= 0; --i) {
        const t = dijkstra(i);
        if (t < cnt) {
            cnt = t;
            ans = i;
        }
    }

    return ans;
}
