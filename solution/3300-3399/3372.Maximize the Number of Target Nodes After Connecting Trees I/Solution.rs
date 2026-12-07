// ============================================================================
// 3372. 连接两棵树后最大目标节点数目 I - 方法一：枚举 + DFS
// 【算法思路】
// 为使第一棵树中节点 i 的目标节点数（距离 <= k）最大，最优策略一定是将节点 i 直接连到第二棵树的某个节点 j 上。连接后，目标节点数由两部分组成：第一棵树中距 i 不超过 k 的节点数，加上第二棵树中距 j 不超过 k - 1 的节点数。
// 第二棵树的贡献与 i 无关，因此先对第二棵树每个节点做深度限制为 k - 1 的 DFS 求全局最大值 t，再对第一棵树每个节点 i 做深度限制为 k 的 DFS 加上 t 即可。
// 【图示推演】
// k = 2 时：树 1 节点 i ──(新边, 耗1步)── 树 2 节点 j
// 1. 树 2 中从各点出发深度 <= k-1=1 的最大点数为 t（示例 1 中节点 0 覆盖 4 个点，t=4）
// 2. 树 1 中从节点 0 出发深度 <= k=2 的点数为 5
// 3. answer[0] = 5 + 4 = 9
// 【复杂度分析】
// 时间复杂度：O(n^2 + m^2)，其中 n、m 分别为两棵树的节点数。空间复杂度：O(n + m)。
// ============================================================================

impl Solution {
    pub fn max_target_nodes(edges1: Vec<Vec<i32>>, edges2: Vec<Vec<i32>>, k: i32) -> Vec<i32> {
        fn build(edges: &Vec<Vec<i32>>) -> Vec<Vec<i32>> {
            let n = edges.len() + 1;
            let mut g = vec![vec![]; n];
            for e in edges {
                let a = e[0] as usize;
                let b = e[1] as usize;
                g[a].push(b as i32);
                g[b].push(a as i32);
            }
            g
        }

        // DFS 统计距节点 a 不超过 d 步的节点总数
        fn dfs(g: &Vec<Vec<i32>>, a: usize, fa: i32, d: i32) -> i32 {
            if d < 0 {
                return 0;
            }
            let mut cnt = 1;
            for &b in &g[a] {
                if b != fa {
                    cnt += dfs(g, b as usize, a as i32, d - 1);
                }
            }
            cnt
        }

        let g2 = build(&edges2);
        let m = edges2.len() + 1;
        let mut t = 0;
        // 求第二棵树中深度 <= k-1 的最大节点数 t
        for i in 0..m {
            t = t.max(dfs(&g2, i, -1, k - 1));
        }

        let g1 = build(&edges1);
        let n = edges1.len() + 1;
        let mut ans = vec![t; n];
        // 第一棵树每个节点深度 <= k 的点数加上 t
        for i in 0..n {
            ans[i] += dfs(&g1, i, -1, k);
        }

        ans
    }
}
