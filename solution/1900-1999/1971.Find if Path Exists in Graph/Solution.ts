// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法一：深度优先搜索（DFS）
//
// 【算法思路】
// 1. 根据无向边列表 edges 构建邻接表 g，并用访问标记 vis 避免在环路中重复遍历。
// 2. 从起点 source 出发递归进行 DFS：若当前节点等于 destination 则返回 true；否则标记当前节点已访问并递归探索所有未访问邻接点。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
//   邻接表：0:[1,2], 1:[0,2], 2:[1,0]
//   dfs(0) -> 标记 0 -> dfs(1) -> 标记 1 -> dfs(2) == destination -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为顶点数，m 为边数，每个点与每条边最多访问一次。
// 空间复杂度：O(n + m)，用于存储邻接表、访问标记及递归调用栈。
// ============================================================================

function validPath(n: number, edges: number[][], source: number, destination: number): boolean {
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [u, v] of edges) {
        // 构建无向图邻接表
        g[u].push(v);
        g[v].push(u);
    }
    const vis = new Set<number>();
    const dfs = (i: number) => {
        // 递归抵达终点，返回 true
        if (i === destination) {
            return true;
        }
        if (vis.has(i)) {
            return false;
        }
        vis.add(i);
        // 遍历邻接节点，只要任一分支可达终点即返回 true
        return g[i].some(dfs);
    };
    return dfs(source);
}
