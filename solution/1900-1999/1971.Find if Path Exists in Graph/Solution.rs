// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法一：深度优先搜索（DFS）
//
// 【题目描述】
// 有一个具有 n 个顶点的 双向 图，其中每个顶点标记从 0 到 n - 1（包含 0 和 n - 1）。图中的边用一个二维整数数组 edges 表示，其中 edges[i] = [u_i, v_i] 表示顶点 ui 和顶点 vi 之间的双向边。 每个顶点对由 最多一条 边连接，并且没有顶点存在与自身相连的边。
//
// 请你确定是否存在从顶点 source 开始，到顶点 destination 结束的 有效路径 。
//
// 给你数组 edges 和整数 n、source 和 destination，如果从 source 到 destination 存在 有效路径 ，则返回 true，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
// 输出：true
// 解释：存在由顶点 0 到顶点 2 的路径:
// - 0 → 1 → 2
// - 0 → 2
//
// 示例 2：
//
// [图示见题面]
//
// 输入：n = 6, edges = [[0,1],[0,2],[3,5],[5,4],[4,3]], source = 0, destination = 5
// 输出：false
// 解释：不存在由顶点 0 到顶点 5 的路径.
//
// 提示：
//
// - 1 <= n <= 2 * 10^5
//
// - 0 <= edges.length <= 2 * 10^5
//
// - edges[i].length == 2
//
// - 0 <= u_i, v_i <= n - 1
//
// - u_i != v_i
//
// - 0 <= source, destination <= n - 1
//
// - 不存在重复边
//
// - 不存在指向顶点自身的边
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

impl Solution {
    pub fn valid_path(n: i32, edges: Vec<Vec<i32>>, source: i32, destination: i32) -> bool {
        let n = n as usize;
        let source = source as usize;
        let destination = destination as usize;

        let mut g = vec![Vec::new(); n];
        let mut vis = vec![false; n];

        for e in edges {
            let u = e[0] as usize;
            let v = e[1] as usize;
            // 构建无向图邻接表
            g[u].push(v);
            g[v].push(u);
        }

        fn dfs(g: &Vec<Vec<usize>>, vis: &mut Vec<bool>, i: usize, destination: usize) -> bool {
            // 递归抵达终点，返回 true
            if i == destination {
                return true;
            }
            vis[i] = true;
            for &j in &g[i] {
                // 递归探索未访问的邻接节点
                if !vis[j] && dfs(g, vis, j, destination) {
                    return true;
                }
            }
            false
        }

        dfs(&g, &mut vis, source, destination)
    }
}
