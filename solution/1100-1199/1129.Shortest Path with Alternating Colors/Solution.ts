// ============================================================================
// 1129. 颜色交替的最短路径 - 方法一：分层 BFS（最短路）
//
// 【算法思路】
// 有向图中存在红(0)、蓝(1)两种颜色的边，且可能含自环与平行边，路径要求相邻边颜色交替。
// 由于到达同一节点 u 的最后一条边颜色不同会影响后续可选边，需将状态扩展为二元组 (节点 i, 上一条边颜色 c)。
// 先按颜色分别建立邻接表 g[0] 与 g[1]，然后从起点 (0, 0) 和 (0, 1) 同时出发进行分层 BFS；首次访问节点 i 时的层数 d 即为从 0 到 i 的交替最短路长度。
//
// 【图示推演】
// 示例：n = 3, redEdges = [[0,1],[1,2]], blueEdges = []
// 邻接表：g[0][0]=[1], g[0][1]=[2], g[1]=空
// d=0: 队列=[(0,0),(0,1)] -> ans[0]=0; 翻转颜色扩展:
//      (0,0) 下一边蓝(1): 无边; (0,1) 下一边红(0): (1,0) 入队
// d=1: 队列=[(1,0)] -> ans[1]=1; 翻转颜色为蓝(1), g[1][1] 无边
// 队列为空，未达节点 2 保持 -1 -> 返回 [0, 1, -1]
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，其中 n 为节点数，m 为红蓝边总数，每个状态 (i, c) 至多入队扩展一次。
// - 空间复杂度：O(n + m)，用于存储双色邻接表、vis 状态表与 BFS 队列。
//
// 【语言实现说明】
// 采用基于层数组 qNext 的轮换 BFS，并在入队前立即置 vis[j][color] = true 以避免同一状态重复入队。
// ============================================================================

function shortestAlternatingPaths(
    n: number,
    redEdges: number[][],
    blueEdges: number[][],
): number[] {
    // g[0] 与 g[1] 分别以对象映射记录红边与蓝边邻接表
    const g: [Graph, Graph] = [{}, {}];
    const ans = Array(n).fill(-1);
    const vis = Array.from({ length: n }, () => Array.from({ length: 2 }, () => false));
    // 初始化第 0 层队列及起点访问标记，防止重复入队
    let q: Vertex[] = [
        [0, 0],
        [0, 1],
    ];
    vis[0][0] = vis[0][1] = true;
    let d = 0;
    for (const [i, j] of redEdges) {
        (g[0][i] ??= []).push(j);
    }
    for (const [i, j] of blueEdges) {
        (g[1][i] ??= []).push(j);
    }
    while (q.length) {
        const qNext: Vertex[] = [];
        for (let [i, color] of q) {
            // 首次到达节点 i 时记录当前最短距离 d
            if (ans[i] === -1) {
                ans[i] = d;
            }
            // 颜色异或翻转后扩展下一层未访问的 (j, color) 状态
            color ^= 1;
            for (const j of g[color][i] ?? []) {
                if (!vis[j][color]) {
                    vis[j][color] = true;
                    qNext.push([j, color as Color]);
                }
            }
        }
        q = qNext;
        d++;
    }
    return ans;
}

type Graph = Record<number, number[]>;
type Color = 0 | 1;
type Vertex = [number, Color];
