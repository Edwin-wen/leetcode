// ============================================================================
// 3372. 连接两棵树后最大目标节点数目 I - 方法二：枚举 + 显式栈
// 【算法思路】
// 目标节点数拆分思路与方法一相同：先求第二棵树中深度不超过 k - 1 的最大点数 t，再对第一棵树每个节点 i 求深度不超过 k 的点数并加上 t。
// 为避免树退化为链时递归过深，统计深度预算 d 内的点数时改用显式栈保存 (当前节点 u, 父节点 p, 剩余深度 rem)，弹出时计数，若 rem > 0 则将非父邻居以 rem - 1 压栈。
// 【图示推演】
// 以树 1 节点 0、预算 d = 2 为例：
// 1. 初始栈: [(0, -1, 2)], cnt = 0
// 2. 弹出 (0,-1,2) -> cnt=1, 压入邻居 (1,0,1), (2,0,1)
// 3. 弹出 (2,0,1) -> cnt=2, 压入邻居 (3,2,0), (4,2,0)
// 4. 剩余节点 rem=0 仅计数不扩展 -> 总计 cnt = 5，再加树 2 最大值 t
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

        fn dfs(g: &Vec<Vec<i32>>, a: usize, fa: i32, d: i32) -> i32 {
            if d < 0 {
                return 0;
            }
            let mut cnt = 0;
            // 显式栈保存 (节点, 父节点, 剩余深度) 迭代遍历
            let mut stk = vec![(a, fa, d)];
            while let Some((u, p, rem)) = stk.pop() {
                cnt += 1;
                // 剩余深度为 0 时停止扩展邻居
                if rem == 0 {
                    continue;
                }
                for &b in &g[u] {
                    if b != p {
                        stk.push((b as usize, u as i32, rem - 1));
                    }
                }
            }
            cnt
        }

        let g2 = build(&edges2);
        let m = edges2.len() + 1;
        let mut t = 0;
        // 求第二棵树深度 <= k-1 的最大节点数 t
        for i in 0..m {
            t = t.max(dfs(&g2, i, -1, k - 1));
        }

        let g1 = build(&edges1);
        let n = edges1.len() + 1;
        let mut ans = vec![t; n];
        for i in 0..n {
            ans[i] += dfs(&g1, i, -1, k);
        }

        ans
    }
}
