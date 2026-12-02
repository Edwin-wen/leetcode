// ============================================================================
// 2492. 两个城市间路径的最小分数 - 方法二：BFS
// 【算法思路】
// 由于路径可重复走边且 1 与 n 连通，答案即为节点 1 所在连通块的最小边权。
// 使用队列从节点 1 开始 BFS 遍历整个连通块，遍历每个出队节点的所有邻接边并更新最小边权 ans，将未访问的邻居节点标记并入队，避免了链状图下递归栈溢出的风险。
// 【图示推演】
// 初始队列 q = [1], vis[1] = true, ans = inf
// 弹出 1 -> 遍历邻边更新 ans，未访问邻居入队
// 逐层扩展直至队列为空 -> ans 即为节点 1 所在连通块的最小边权。
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为节点数，m 为边数。
// 空间复杂度：O(n + m)，邻接表、访问数组与队列共占用 O(n + m) 空间。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn min_score(n: i32, roads: Vec<Vec<i32>>) -> i32 {
        let n = n as usize;
        let mut g: Vec<Vec<(usize, i32)>> = vec![vec![]; n + 1];

        for e in roads {
            let a = e[0] as usize;
            let b = e[1] as usize;
            let w = e[2];
            g[a].push((b, w));
            g[b].push((a, w));
        }

        let mut vis = vec![false; n + 1];
        let mut ans = i32::MAX;
        let mut q = VecDeque::new();
        q.push_back(1);
        vis[1] = true;

        while !q.is_empty() {
            for _ in 0..q.len() {
                let a = q.pop_front().unwrap();
                for &(b, w) in &g[a] {
                    // 用邻边权值更新全局最小分数
                    ans = ans.min(w);
                    // 将未访问的邻居标记并推入队列
                    if !vis[b] {
                        vis[b] = true;
                        q.push_back(b);
                    }
                }
            }
        }
        // 返回连通块最小边权
        ans
    }
}
