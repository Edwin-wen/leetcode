// ============================================================================
// 2359. 找到离给定两个节点最近的节点 - 方法一：BFS + 枚举公共点
//
// 【题目描述】
// 给你一个 n 个节点的 有向图 ，节点编号为 0 到 n - 1 ，每个节点 至多 有一条出边。
//
// 有向图用大小为 n 下标从 0 开始的数组 edges 表示，表示节点 i 有一条有向边指向 edges[i] 。如果节点 i 没有出边，那么 edges[i] == -1 。
//
// 同时给你两个节点 node1 和 node2 。
//
// 请你返回一个从 node1 和 node2 都能到达节点的编号，使节点 node1 和节点 node2 到这个节点的距离 较大值最小化。如果有多个答案，请返回 最小 的节点编号。如果答案不存在，返回 -1 。
//
// 注意 edges 可能包含环。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：edges = [2,2,3,-1], node1 = 0, node2 = 1
// 输出：2
// 解释：从节点 0 到节点 2 的距离为 1 ，从节点 1 到节点 2 的距离为 1 。
// 两个距离的较大值为 1 。我们无法得到一个比 1 更小的较大值，所以我们返回节点 2 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：edges = [1,2,-1], node1 = 0, node2 = 2
// 输出：2
// 解释：节点 0 到节点 2 的距离为 2 ，节点 2 到它自己的距离为 0 。
// 两个距离的较大值为 2 。我们无法得到一个比 2 更小的较大值，所以我们返回节点 2 。
//
// 提示：
//
// - n == edges.length
//
// - 2 <= n <= 10^5
//
// - -1 <= edges[i] < n
//
// - edges[i] != i
//
// - 0 <= node1, node2 < n
//
// 【算法思路】
// 有向图中每个节点至多一条出边（边权均为 1），分别从 node1 和 node2 出发做一次 BFS，求出到达图中每个节点的最短距离数组 d1 和 d2（不可达记为无穷大）。
// 随后按编号从小到大枚举每个节点 i，计算 max(d1[i], d2[i])，仅在严格小于当前最优距离 d 时更新答案，从而自然保证并列时返回最小节点编号。
//
// 【图示推演】
// 示例：edges = [2, 2, 3, -1], node1 = 0, node2 = 1
// 1. 从 0 出发 BFS：d1 = [0, inf, 1, 2]
// 2. 从 1 出发 BFS：d2 = [inf, 0, 1, 2]
// 3. 枚举 i=0..3 的 max(d1[i], d2[i])：[inf, inf, 1, 2] -> 最小值在 i=2 处取得
//
// 【复杂度分析】
// 时间复杂度：O(n)，建图、两次 BFS 与一次线性扫描均为 O(n)。
// 空间复杂度：O(n)，用于存储邻接表、队列和两个距离数组。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn closest_meeting_node(edges: Vec<i32>, node1: i32, node2: i32) -> i32 {
        let n = edges.len();
        let mut g = vec![Vec::new(); n];
        for i in 0..n {
            if edges[i] != -1 {
                g[i].push(edges[i] as usize);
            }
        }
        let inf = 1 << 30;
        // BFS 闭包计算单源到各节点的最短距离
        let f = |mut i: usize| -> Vec<i32> {
            let mut dist = vec![inf; n];
            dist[i] = 0;
            let mut q = VecDeque::new();
            q.push_back(i);
            while !q.is_empty() {
                i = q.pop_front().unwrap();
                for &j in &g[i] {
                    // 仅首次访问节点时记录距离，避免环上重复入队
                    if dist[j] == inf {
                        dist[j] = dist[i] + 1;
                        q.push_back(j);
                    }
                }
            }
            dist
        };
        let d1 = f(node1 as usize);
        let d2 = f(node2 as usize);
        let mut ans = -1;
        let mut d = inf;
        for i in 0..n {
            let t = std::cmp::max(d1[i], d2[i]);
            // 枚举公共可达点，寻找 max(d1[i], d2[i]) 最小的节点
            if t < d {
                d = t;
                ans = i as i32;
            }
        }
        ans
    }
}
