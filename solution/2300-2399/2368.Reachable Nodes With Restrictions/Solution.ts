// ============================================================================
// 2368. 受限条件下可到达节点的数目 - 方法一：DFS
//
// 【算法思路】
// 根据无向边 edges 构建邻接表 g，并将所有受限节点预先标记在访问数组/集合 vis 中，使其在遍历时自动被跳过。
// 从节点 0 启动深度优先搜索 dfs(i)：标记 i 已访问，递归累加所有未访问邻居 j 的子树可达节点数，最终返回 dfs(0)。
//
// 【图示推演】
// 示例：n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
//   初始 vis = {4, 5}
//   dfs(0): 邻居 1(未访), 4(受限), 5(受限) -> 递归 dfs(1)
//   dfs(1): 邻居 2(未访), 3(未访) -> 各自返回 1 -> dfs(1)=3 -> dfs(0)=4
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图与 DFS 访问每个可达节点和边至多一次。
// 空间复杂度：O(n)，用于邻接表、访问标记及递归调用栈。
// ============================================================================

function reachableNodes(n: number, edges: number[][], restricted: number[]): number {
    const vis: boolean[] = Array(n).fill(false);
    const g: number[][] = Array.from({ length: n }, () => []);
    for (const [a, b] of edges) {
        g[a].push(b);
        g[b].push(a);
    }
    for (const i of restricted) {
        // 预先标记受限节点为已访问
        vis[i] = true;
    }
    const dfs = (i: number): number => {
        vis[i] = true;
        let ans = 1;
        for (const j of g[i]) {
            // 递归访问未标记的相邻节点并累加数量
            if (!vis[j]) {
                ans += dfs(j);
            }
        }
        return ans;
    };
    // 从节点 0 出发执行 DFS
    return dfs(0);
}
