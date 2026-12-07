// ============================================================================
// 3203. 合并两棵树后的最小直径 - 方法二：两次显式栈
//
// 【题目描述】
// 给你两棵 无向 树，分别有 n 和 m 个节点，节点编号分别为 0 到 n - 1 和 0 到 m - 1 。给你两个二维整数数组 edges1 和 edges2 ，长度分别为 n - 1 和 m - 1 ，其中 edges1[i] = [a_i, b_i] 表示在第一棵树中节点 a_i 和 b_i 之间有一条边，edges2[i] = [u_i, v_i] 表示在第二棵树中节点 u_i 和 v_i 之间有一条边。
//
// 你必须在第一棵树和第二棵树中分别选一个节点，并用一条边连接它们。
//
// 请你返回添加边后得到的树中，最小直径 为多少。
//
// 一棵树的 直径 指的是树中任意两个节点之间的最长路径长度。
//
// 示例 1：[图示见题面]
//
// 输入：edges1 = [[0,1],[0,2],[0,3]], edges2 = [[0,1]]
//
// 输出：3
//
// 解释：
//
// 将第一棵树中的节点 0 与第二棵树中的任意节点连接，得到一棵直径为 3 的树。
//
// 示例 2：[图示见题面]
//
// 输入：edges1 = [[0,1],[0,2],[0,3],[2,4],[2,5],[3,6],[2,7]], edges2 = [[0,1],[0,2],[0,3],[2,4],[2,5],[3,6],[2,7]]
//
// 输出：5
//
// 解释：
//
// 将第一棵树中的节点 0 和第二棵树中的节点 0 连接，可以得到一棵直径为 5 的树。
//
// 提示：
//
// - 1 <= n, m <= 10^5
//
// - edges1.length == n - 1
//
// - edges2.length == m - 1
//
// - edges1[i].length == edges2[i].length == 2
//
// - edges1[i] = [a_i, b_i]
//
// - 0 <= a_i, b_i < n
//
// - edges2[i] = [u_i, v_i]
//
// - 0 <= u_i, v_i < m
//
// - 输入保证 edges1 和 edges2 分别表示一棵合法的树。
//
// 【算法思路】
// 与方法一数学结论相同：合并后的最小直径为 max(d1, d2, ceil(d1/2) + ceil(d2/2) + 1)。
// 为避免当树退化为长度为 10^5 的长链时递归 DFS 发生栈溢出，改用显式栈迭代实现求最远点函数 farthest(start)。
// 对每棵树调用两次 farthest：先从节点 0 找到最远端点 a，再从 a 出发找到最远距离即为直径。
//
// 【图示推演】
//   farthest(0): 栈中维护 (当前节点 i, 父节点 fa, 距离 t)，弹出并压入邻接点，记录最大 t 及端点 a
//   farthest(a): 从直径一端 a 出发再次迭代遍历，记录的最大距离即为树直径
//   合并答案: max(d1, d2, (d1 + 1) / 2 + (d2 + 1) / 2 + 1)
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，空间复杂度：O(n + m)，其中 n 和 m 分别为两棵树的节点数。
// ============================================================================

impl Solution {
    pub fn minimum_diameter_after_merge(edges1: Vec<Vec<i32>>, edges2: Vec<Vec<i32>>) -> i32 {
        let d1 = Self::tree_diameter(&edges1);
        let d2 = Self::tree_diameter(&edges2);
        // 取两原树直径与跨树最短直径的最大值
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
        fn farthest(g: &Vec<Vec<usize>>, start: usize) -> (i32, usize) {
            let mut ans = 0;
            let mut node = start;
            let mut stk = vec![(start, -1isize, 0i32)];
            while let Some((i, fa, t)) = stk.pop() {
                // 显式栈迭代遍历树，查找最远端点与距离
                if ans < t {
                    ans = t;
                    node = i;
                }
                for &j in &g[i] {
                    if j as isize != fa {
                        stk.push((j, i as isize, t + 1));
                    }
                }
            }
            (ans, node)
        }
        // 两次调用 farthest 求出树的直径
        let (_, a) = farthest(&g, 0);
        let (ans, _) = farthest(&g, a);
        ans
    }
}
