// ============================================================================
// 2316. 统计无向图中无法互相到达点对数 - 方法一：DFS
// 【算法思路】
// 无向图中两个节点无法互相到达，当且仅当它们分属不同的连通分量。
// 构建邻接表后，通过递归 DFS 遍历每个未访问节点，求出其所在连通分量的大小 t。
// 维护此前已遍历连通分量的总节点数 s，当前连通分量与之前所有节点构成的不可达点对数为 s * t，累加到 ans 后令 s += t。
// 【图示推演】
// n = 7, edges = [[0,2],[0,5],[2,4],[1,6],[5,4]]
// 连通分量大小依次为: {0,2,4,5}(t=4), {1,6}(t=2), {3}(t=1)
//   t=4: ans += 0*4 = 0,  s = 4
//   t=2: ans += 4*2 = 8,  s = 6
//   t=1: ans += 6*1 = 14, s = 7 => 答案 14
// 【复杂度分析】
// 时间复杂度：O(n + m)，n 为节点数，m 为边数，每个点与每条边各访问常数次。
// 空间复杂度：O(n + m)，邻接表、访问数组及递归栈共占用 O(n + m) 空间。
// ============================================================================

impl Solution {
    pub fn count_pairs(n: i32, edges: Vec<Vec<i32>>) -> i64 {
        let n = n as usize;
        let mut g = vec![vec![]; n];
        let mut vis = vec![false; n];
        for e in edges {
            let u = e[0] as usize;
            let v = e[1] as usize;
            // 构建无向图邻接表
            g[u].push(v);
            g[v].push(u);
        }

        fn dfs(g: &Vec<Vec<usize>>, vis: &mut Vec<bool>, u: usize) -> i64 {
            if vis[u] {
                return 0;
            }
            vis[u] = true;
            let mut cnt = 1;
            for &v in &g[u] {
                // 递归统计连通分量内所有可达节点数量
                cnt += dfs(g, vis, v);
            }
            cnt
        }

        let mut ans = 0;
        let mut s = 0;
        for u in 0..n {
            let t = dfs(&g, &mut vis, u);
            // 累加跨连通分量的不可达点对数 t * s
            ans += t * s;
            s += t;
        }
        ans
    }
}
