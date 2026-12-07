// ============================================================================
// 2699. 修改图中的边权 - 方法一：贪心 + 多次 Dijkstra 最短路
//
// 【题目描述】
// 给你一个 n 个节点的 无向带权连通 图，节点编号为 0 到 n - 1 ，再给你一个整数数组 edges ，其中 edges[i] = [a_i, b_i, w_i] 表示节点 a_i 和 b_i 之间有一条边权为 w_i 的边。
//
// 部分边的边权为 -1（w_i = -1），其他边的边权都为 正 数（w_i > 0）。
//
// 你需要将所有边权为 -1 的边都修改为范围 [1, 2 * 10^9] 中的 正整数 ，使得从节点 source 到节点 destination 的 最短距离 为整数 target 。如果有 多种 修改方案可以使 source 和 destination 之间的最短距离等于 target ，你可以返回任意一种方案。
//
// 如果存在使 source 到 destination 最短距离为 target 的方案，请你按任意顺序返回包含所有边的数组（包括未修改边权的边）。如果不存在这样的方案，请你返回一个 空数组 。
//
// 注意：你不能修改一开始边权为正数的边。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 5, edges = [[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]], source = 0, destination = 1, target = 5
// 输出：[[4,1,1],[2,0,1],[0,3,3],[4,3,1]]
// 解释：上图展示了一个满足题意的修改方案，从 0 到 1 的最短距离为 5 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1,-1],[0,2,5]], source = 0, destination = 2, target = 6
// 输出：[]
// 解释：上图是一开始的图。没有办法通过修改边权为 -1 的边，使得 0 到 2 的最短距离等于 6 ，所以返回一个空数组。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：n = 4, edges = [[1,0,4],[1,2,3],[2,3,5],[0,3,-1]], source = 0, destination = 2, target = 6
// 输出：[[1,0,4],[1,2,3],[2,3,5],[0,3,1]]
// 解释：上图展示了一个满足题意的修改方案，从 0 到 2 的最短距离为 6 。
//
// 提示：
//
// - 1 <= n <= 100
//
// - 1 <= edges.length <= n * (n - 1) / 2
//
// - edges[i].length == 3
//
// - 0 <= a_i, b_i < n
//
// - w_i = -1 或者 1 <= w_i <= 10^7
//
// - a_i != b_i
//
// - 0 <= source, destination < n
//
// - source != destination
//
// - 1 <= target <= 10^9
//
// - 输入的图是连通图，且没有自环和重边。
//
// 【算法思路】
// 先忽略所有边权为 -1 的边跑一次 Dijkstra 求最短路 d：若 d < target，说明仅靠不可修改的正权边就已经比 target 更短，无解；若 d == target，只需将所有 -1 边设为极大值 inf = 2e9 即可。
// 若 d > target，则逐条激活 -1 边（先暂设为最小正权 1）并重新跑 Dijkstra：一旦出现 d <= target，说明当前边必在新的最短路上，将其边权补足 target - d 使最短路恰好等于 target，并将剩余未处理的 -1 边全部封顶为 inf。
//
// 【图示推演】
// 示例：n = 5, edges = [[4,1,-1],[2,0,-1],[0,3,-1],[4,3,-1]], source = 0, dest = 1, target = 5
// 1. 初始忽略全部 -1 边：d = inf > 5
// 2. 依次将 [4,1], [2,0], [0,3] 设为 1：图仍不连通，d = inf > 5
// 3. 将 [4,3] 设为 1：路径 0-3-4-1 连通，d = 3 <= 5 -> 令 [4,3] 边权 += 5 - 3 = 3，ok = true
// 4. 最终最短路 0->3(1)->4(3)->1(1) = 5，返回修改后的边集
//
// 【复杂度分析】
// - 时间复杂度：O(m * n^2)，m 为边数，最多对每条 -1 边跑一次朴素 O(n^2) Dijkstra。
// - 空间复杂度：O(n^2)，用于存储邻接矩阵 g 及距离数组 dist。
// ============================================================================

function modifiedGraphEdges(
    n: number,
    edges: number[][],
    source: number,
    destination: number,
    target: number,
): number[][] {
    const inf = 2e9;
    const dijkstra = (edges: number[][]): number => {
        const g: number[][] = Array(n)
            .fill(0)
            .map(() => Array(n).fill(inf));
        const dist: number[] = Array(n).fill(inf);
        const vis: boolean[] = Array(n).fill(false);
        for (const [a, b, w] of edges) {
            if (w === -1) {
                continue;
            }
            g[a][b] = w;
            g[b][a] = w;
        }
        dist[source] = 0;
        for (let i = 0; i < n; ++i) {
            let k = -1;
            for (let j = 0; j < n; ++j) {
                if (!vis[j] && (k === -1 || dist[j] < dist[k])) {
                    k = j;
                }
            }
            vis[k] = true;
            for (let j = 0; j < n; ++j) {
                dist[j] = Math.min(dist[j], dist[k] + g[k][j]);
            }
        }
        return dist[destination];
    };
    let d = dijkstra(edges);
    // 仅靠正权边最短路已短于 target，无解返回空数组
    if (d < target) {
        return [];
    }
    let ok = d === target;
    for (const e of edges) {
        if (e[2] > 0) {
            continue;
        }
        if (ok) {
            // 已达成 target，将剩余 -1 边设为 inf 防止产生更短路径
            e[2] = inf;
            continue;
        }
        e[2] = 1;
        d = dijkstra(edges);
        if (d <= target) {
            ok = true;
            // 当前边使最短路首次 <= target，补足差值令最短路恰好等于 target
            e[2] += target - d;
        }
    }
    return ok ? edges : [];
}
