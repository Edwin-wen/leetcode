// ============================================================================
// 3373. 连接两棵树后最大目标节点数目 II - 方法一：二分图染色 (DFS)
// 【算法思路】
// 树是二分图，任意两点路径边数为偶数当且仅当它们深度奇偶性（颜色 0/1）相同。因此第一棵树中节点 i 的目标节点数等于与 i 同色的节点数 cnt1[c1[i]]。
// 添加一条跨树边会翻转奇偶性，只要将节点 i 连到第二棵树中「较少色」的任意节点，就能把第二棵树中「较多色」的所有节点变为偶距离目标节点，故第二棵树固定贡献 t = max(cnt2[0], cnt2[1])。
// 【图示推演】
// 示例 1: 树 1 染色(偶=0, 奇=1): 0(0), 1(1), 2(1), 3(0), 4(0) -> cnt1 = [3, 2]
// 树 2 染色统计: cnt2 = [4, 4] -> t = max(4, 4) = 4
// 树 1 节点 0 (色 0): cnt1[0] + t = 3 + 4 = 7? (注：树 2 实际 cnt2=[3,5] -> t=5, 3+5=8)
// 树 1 节点 1 (色 1): cnt1[1] + t = 2 + 5 = 7 -> 最终 answer = [8,7,7,8,8]
// 【复杂度分析】
// 时间复杂度：O(n + m)，两棵树各 DFS 一次。空间复杂度：O(n + m)。
// ============================================================================

impl Solution {
    pub fn max_target_nodes(edges1: Vec<Vec<i32>>, edges2: Vec<Vec<i32>>) -> Vec<i32> {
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

        fn dfs(g: &Vec<Vec<i32>>, a: usize, fa: i32, c: &mut Vec<i32>, d: i32, cnt: &mut Vec<i32>) {
            c[a] = d;
            cnt[d as usize] += 1;
            for &b in &g[a] {
                if b != fa {
                    // 递归子节点时用 d ^ 1 翻转深度奇偶性
                    dfs(g, b as usize, a as i32, c, d ^ 1, cnt);
                }
            }
        }

        let g1 = build(&edges1);
        let g2 = build(&edges2);
        let n = g1.len();
        let m = g2.len();

        let mut c1 = vec![0; n];
        let mut c2 = vec![0; m];
        let mut cnt1 = vec![0; 2];
        let mut cnt2 = vec![0; 2];

        // 分别对两棵树做二分染色并统计两色节点数
        dfs(&g2, 0, -1, &mut c2, 0, &mut cnt2);
        dfs(&g1, 0, -1, &mut c1, 0, &mut cnt1);

        let t = cnt2[0].max(cnt2[1]);
        let mut ans = vec![0; n];
        for i in 0..n {
            // 累加树 1 同色节点数与树 2 最大色节点数
            ans[i] = t + cnt1[c1[i] as usize];
        }

        ans
    }
}
