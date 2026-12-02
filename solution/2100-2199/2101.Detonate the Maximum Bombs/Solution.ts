// ============================================================================
// 2101. 引爆最多的炸弹 - 方法一：有向图建模 + BFS
//
// 【算法思路】
// 1. 炸弹的引爆关系具有单向性（大半径可引爆小半径，反之未必）。枚举所有炸弹对 (i, j)，若欧氏距离 hypot(x1 - x2, y1 - y2) <= r1，则建立有向边 i -> j；若距离 <= r2，则建立有向边 j -> i。
// 2. 依次以每枚炸弹 k 为起点执行 BFS，统计从 k 出发可达的节点总数 cnt，更新最大值 ans；若某次 cnt == n，说明已引爆全部炸弹，直接提前返回 n。
//
// 【图示推演】
// bombs = [[2,1,3], [6,1,4]]
//   dist(0, 1) = 4
//   0 的半径 r0 = 3 < 4 (不能引爆 1)  -> g[0] = []
//   1 的半径 r1 = 4 >= 4 (可引爆 0)   -> g[1] = [0]
//   BFS(0) 可达 {0} (cnt=1); BFS(1) 可达 {1, 0} (cnt=2 == n -> 返回 2)
//
// 【复杂度分析】
// 时间复杂度：O(n^3)，建图 O(n^2)，最多 n 次 BFS，每次至多遍历 O(n^2) 条边。
// 空间复杂度：O(n^2)，有向图邻接表最多存储 O(n^2) 条边。
// ============================================================================

function maximumDetonation(bombs: number[][]): number {
    const n = bombs.length;
    const g: number[][] = Array.from({ length: n }, () => []);
    for (let i = 0; i < n - 1; ++i) {
        const [x1, y1, r1] = bombs[i];
        for (let j = i + 1; j < n; ++j) {
            const [x2, y2, r2] = bombs[j];
            // 计算欧氏距离并构建有向引爆邻接表
            const d = Math.hypot(x1 - x2, y1 - y2);
            if (d <= r1) {
                g[i].push(j);
            }
            if (d <= r2) {
                g[j].push(i);
            }
        }
    }
    let ans = 0;
    for (let k = 0; k < n; ++k) {
        const vis: Set<number> = new Set([k]);
        const q: number[] = [k];
        // 从炸弹 k 出发 BFS 统计可达节点集合大小
        for (const i of q) {
            for (const j of g[i]) {
                if (!vis.has(j)) {
                    vis.add(j);
                    q.push(j);
                }
            }
        }
        // 达到全部炸弹数 n 时提前返回
        if (vis.size === n) {
            return n;
        }
        ans = Math.max(ans, vis.size);
    }
    return ans;
}
