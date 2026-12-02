// ============================================================================
// 1584. 连接所有点的最小费用 - 方法一：朴素 Prim 算法
//
// 【算法思路】
// 1. 任意两点间均有边（完全稠密图），先构建邻接矩阵 g[i][j] = |xi - xj| + |yi - yj|。
// 2. 维护 dist[k] 表示点 k 到当前最小生成树的最短距离，vis[k] 标记是否已加入生成树，初始 dist[0] = 0。
// 3. 进行 n 轮：每轮选取未访问且 dist 最小的点 j 加入生成树并累加 dist[j]，随后用 g[j][k] 松弛其余未访问点的 dist[k]。
//
// 【图示推演】
// points = [[0,0], [2,2], [3,10], [5,2], [7,0]]
// 选 0(dist=0) -> 更新 dist=[0, 4, 13, 7, 7]
// 选 1(dist=4) -> 更新 dist=[0, 4, 9, 3, 7]
// 选 3(dist=3) -> 更新 dist=[0, 4, 9, 3, 4]
// 选 4(dist=4) -> 选 2(dist=9) -> 总费用 = 0 + 4 + 3 + 4 + 9 = 20
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，其中 n 为点数，朴素 Prim 适合完全稠密图。
// - 空间复杂度：O(n^2)，用于存储邻接矩阵 g。
// ============================================================================

function minCostConnectPoints(points: number[][]): number {
    const n = points.length;
    const g: number[][] = Array(n)
        .fill(0)
        .map(() => Array(n).fill(0));
    const dist: number[] = Array(n).fill(1 << 30);
    const vis: boolean[] = Array(n).fill(false);
    for (let i = 0; i < n; ++i) {
        const [x1, y1] = points[i];
        for (let j = i + 1; j < n; ++j) {
            const [x2, y2] = points[j];
            // 预计算所有点对之间的曼哈顿距离邻接矩阵
            const t = Math.abs(x1 - x2) + Math.abs(y1 - y2);
            g[i][j] = t;
            g[j][i] = t;
        }
    }
    let ans = 0;
    dist[0] = 0;
    for (let i = 0; i < n; ++i) {
        let j = -1;
        for (let k = 0; k < n; ++k) {
            // 在未加入生成树的点中选取距离最近的点 j
            if (!vis[k] && (j === -1 || dist[k] < dist[j])) {
                j = k;
            }
        }
        vis[j] = true;
        ans += dist[j];
        for (let k = 0; k < n; ++k) {
            if (!vis[k]) {
                // 用新加入的点 j 松弛其余未访问点到生成树的最短距离
                dist[k] = Math.min(dist[k], g[j][k]);
            }
        }
    }
    return ans;
}
