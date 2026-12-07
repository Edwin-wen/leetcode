// ============================================================================
// 3373. 连接两棵树后最大目标节点数目 II - 方法二：二分图染色 (显式栈)
// 【算法思路】
// 利用树的二分性，与方法一相同：分别统计两棵树中两种深度奇偶性（0/1）的节点数量，答案为 cnt1[c1[i]] + max(cnt2[0], cnt2[1])。
// 由于 n, m <= 10^5，树退化为链时递归 DFS 可能栈溢出，故使用显式栈保存 (节点 a, 父节点 fa, 颜色 d)，每次扩展子节点时将颜色翻转为 d ^ 1。
// 【图示推演】
// 显式栈染色过程（从根 0 开始）：
// 1. 初始栈: [(0, -1, 0)]
// 2. 弹出 (0, -1, 0): c[0]=0, cnt[0]++, 压入邻居 (b, 0, 1)
// 3. 弹出 (b, 0, 1): c[b]=1, cnt[1]++, 压入邻居 (c, b, 0)
// 4. 两棵树染色完成后，对树 1 每个节点 i 计算 cnt1[c1[i]] + max(cnt2[0], cnt2[1])
// 【复杂度分析】
// 时间复杂度：O(n + m)，两棵树各线性遍历一次。空间复杂度：O(n + m)。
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

        fn dfs(g: &Vec<Vec<i32>>, c: &mut Vec<i32>, cnt: &mut Vec<i32>) {
            // 显式栈存 (节点, 父节点, 颜色) 进行迭代染色
            let mut stk = vec![(0usize, -1i32, 0i32)];
            while let Some((a, fa, d)) = stk.pop() {
                c[a] = d;
                cnt[d as usize] += 1;
                for &b in &g[a] {
                    if b != fa {
                        // 子节点入栈时用 d ^ 1 翻转颜色
                        stk.push((b as usize, a as i32, d ^ 1));
                    }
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

        dfs(&g2, &mut c2, &mut cnt2);
        dfs(&g1, &mut c1, &mut cnt1);

        let t = cnt2[0].max(cnt2[1]);
        let mut ans = vec![0; n];
        for i in 0..n {
            // 节点 i 的答案为树 1 同色点数加上树 2 最大色点数
            ans[i] = t + cnt1[c1[i] as usize];
        }

        ans
    }
}
