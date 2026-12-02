// ============================================================================
// 2316. 统计无向图中无法互相到达点对数 - 方法二：显式栈迭代 DFS
// 【算法思路】
// 当无向图退化为长链时，递归 DFS 可能导致调用栈溢出；改用显式栈迭代求每个连通分量的大小 t。
// 从每个未访问节点出发，入栈时立即标记 vis，弹栈时计数 cnt++，并将所有未访问邻居标记后压栈。
// 每求得一个连通分量大小 t，将 s * t 累加至不可达点对总数 ans，再更新前缀节点总数 s += t。
// 【图示推演】
// n = 7, 连通分量 {0,2,4,5}(t=4), {1,6}(t=2), {3}(t=1)
// 从 0 压栈 -> 弹出并扩展 2,5,4 -> 统计 t=4, ans=0, s=4
// 从 1 压栈 -> 弹出并扩展 6     -> 统计 t=2, ans=8, s=6
// 从 3 压栈 -> 弹出             -> 统计 t=1, ans=14, s=7
// 【复杂度分析】
// 时间复杂度：O(n + m)，每个节点入栈出栈各一次，每条边检查两次。
// 空间复杂度：O(n + m)，邻接表、访问数组与显式栈共占线性空间。
// ============================================================================

impl Solution {
    pub fn count_pairs(n: i32, edges: Vec<Vec<i32>>) -> i64 {
        let n = n as usize;
        let mut g = vec![vec![]; n];
        let mut vis = vec![false; n];
        for e in edges {
            let u = e[0] as usize;
            let v = e[1] as usize;
            g[u].push(v);
            g[v].push(u);
        }

        fn dfs(g: &Vec<Vec<usize>>, vis: &mut Vec<bool>, u: usize) -> i64 {
            if vis[u] {
                return 0;
            }
            vis[u] = true;
            // 使用 Vec 显式栈迭代求连通分量大小
            let mut stk = vec![u];
            let mut cnt = 0;
            while let Some(x) = stk.pop() {
                cnt += 1;
                for &v in &g[x] {
                    if !vis[v] {
                        // 压栈前标记访问，保证每个节点仅入栈一次
                        vis[v] = true;
                        stk.push(v);
                    }
                }
            }
            cnt
        }

        let mut ans = 0;
        let mut s = 0;
        for u in 0..n {
            let t = dfs(&g, &mut vis, u);
            // 累加当前连通块与之前所有块的不可达点对数
            ans += t * s;
            s += t;
        }
        ans
    }
}
