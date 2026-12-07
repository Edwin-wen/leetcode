// ============================================================================
// 3203. 合并两棵树后的最小直径 - 方法一：两次 DFS
//
// 【算法思路】
// 设两棵树的直径分别为 d1 和 d2。合并后新树的直径只可能来自两种情况：完全落在原树内部，即 max(d1, d2)；或跨越新连的边，此时最优策略是连接两棵树的中心（直径中点），长度为 ceil(d1/2) + ceil(d2/2) + 1。
// 因此问题转化为分别求两棵树的直径，最终返回 max(d1, d2, (d1 + 1) / 2 + (d2 + 1) / 2 + 1)。
// 求树直径采用经典的两次 DFS：先从任意节点 0 出发找到最远节点 a，再从 a 出发找到最远节点，其距离即为树的直径。
//
// 【图示推演】
// 以 edges1 = [[0,1],[0,2],[0,3]] (d1=2), edges2 = [[0,1]] (d2=1) 为例：
//   树 1: 0 为中心，半径 r1 = ceil(2/2) = 1
//   树 2: 0-1，半径 r2 = ceil(1/2) = 1
//   跨树最短直径: r1 + r2 + 1 = 1 + 1 + 1 = 3
//   最终答案: max(2, 1, 3) = 3
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，空间复杂度：O(n + m)，其中 n 和 m 分别为两棵树的节点数。
// ============================================================================

impl Solution {
    pub fn minimum_diameter_after_merge(edges1: Vec<Vec<i32>>, edges2: Vec<Vec<i32>>) -> i32 {
        let d1 = Self::tree_diameter(&edges1);
        let d2 = Self::tree_diameter(&edges2);
        // 取两树原直径与两树半径之和加 1 的最大值
        d1.max(d2).max((d1 + 1) / 2 + (d2 + 1) / 2 + 1)
    }

    fn tree_diameter(edges: &Vec<Vec<i32>>) -> i32 {
        let n = edges.len() + 1;
        let mut g = vec![vec![]; n];
        for e in edges {
            let a = e[0] as usize;
            let b = e[1] as usize;
            g[a].push(b);
            g[b].push(a);
        }
        let mut ans = 0;
        let mut a = 0;
        fn dfs(g: &Vec<Vec<usize>>, i: usize, fa: isize, t: i32, ans: &mut i32, a: &mut usize) {
            for &j in &g[i] {
                if j as isize != fa {
                    dfs(g, j, i as isize, t + 1, ans, a);
                }
            }
            if *ans < t {
                *ans = t;
                *a = i;
            // 更新最远距离及最远节点
            }
        }
        // 两次 DFS 求出树的直径
        dfs(&g, 0, -1, 0, &mut ans, &mut a);
        dfs(&g, a, -1, 0, &mut ans, &mut a);
        ans
    }
}
