// ============================================================================
// 785. 判断二分图 - 方法一：染色法判定二分图
//
// 【算法思路】
// 无向图是二分图等价于图可被二染色（不存在奇环）。用 color 数组记录每个节点的颜色：0 表示未染色，1 和 -1 表示两种对立颜色。
// 由于图可能不连通，需遍历所有节点 i：若 color[i] == 0，则从节点 i 出发启动 DFS，将其染为颜色 1。
// 在 dfs(a, c) 中将 a 染为 c，再依次检查所有邻接点 b：若 color[b] == c（与当前点同色冲突），或 color[b] == 0 且对 b 染反色 -c 的递归返回 false，则立即判定非二分图并返回 false。
//
// 【图示推演】
// 示例：graph = [[1,3], [0,2], [1,3], [0,2]]
// i=0 未染色 -> dfs(0, 1): color[0]=1
//   邻接 1 -> dfs(1, -1): color[1]=-1 -> 邻接 0(color=1!= -1), 邻接 2 -> dfs(2, 1): color[2]=1
//     邻接 3 -> dfs(3, -1): color[3]=-1 -> 邻接 0(1), 2(1) 均异色
// 所有连通块无颜色冲突 -> 返回 true
//
// 【复杂度分析】
// - 时间复杂度：O(V + E)，其中 V = n 为顶点数，E 为无向边数，每个点与每条边至多访问常数次。
// - 空间复杂度：O(V)，颜色数组及最坏情况下的 DFS 递归栈深度为 O(n)。
// ============================================================================

impl Solution {
    pub fn is_bipartite(graph: Vec<Vec<i32>>) -> bool {
        let n = graph.len();
        let mut color = vec![0; n];

        // DFS 二染色检查：给节点 a 着色 c 并检验邻边对端是否可着 -c
        fn dfs(a: usize, c: i32, graph: &Vec<Vec<i32>>, color: &mut Vec<i32>) -> bool {
            color[a] = c;
            for &b in &graph[a] {
                // 邻接点颜色冲突或子树染色失败时终止返回 false
                if color[b as usize] == c
                    || (color[b as usize] == 0 && !dfs(b as usize, -c, graph, color))
                {
                    return false;
                }
            }
            true
        }

        // 遍历所有节点以确保非连通图的每个分支均被检测
        for i in 0..n {
            if color[i] == 0 && !dfs(i, 1, &graph, &mut color) {
                return false;
            }
        }
        true
    }
}
