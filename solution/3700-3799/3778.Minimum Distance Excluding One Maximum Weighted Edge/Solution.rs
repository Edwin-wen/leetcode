// ============================================================================
// 3778. 排除一个最大权重边的最小距离 - 方法一：Dijkstra 算法
// 【算法思路】
// 路径代价为边权和减去其中一条最大边，等价于从 0 到 n-1 的路径中，恰好有一次机会将某条经过的边权免费视为 0（因为免费删去任意边中，删最大边一定最优）。
// 采用分层图 Dijkstra：定义 dist[u][used] 表示到达节点 u 且免费机会使用状态为 used（0 未使用，1 已使用）的最小开销。
// 使用小根堆维护三元组 (cur, u, used)，每次取出最小代价状态并松弛邻边：既可以正常支付边权 w，也可以在 used == 0 时消耗免费机会以 0 代价转移到 (v, 1)。
// 【图示推演】
// 以 n = 3, edges = [[0,1,1], [1,2,1], [0,2,50000]] 为例：
// 初始入队: (0, u=0, used=0)
// 从 u=0 松弛边 (0,2,50000): 正常 -> (50000, 2, 0)；免费 -> (0, 2, 1)
// 从 u=0 松弛边 (0,1,1): 正常 -> (1, 1, 0)；免费 -> (0, 1, 1)
// 堆顶弹出 (0, u=2, used=1)，已到达终点且用过免费机会 -> 返回 0
// 【复杂度分析】
// 时间复杂度：O((n + m) log n)，分层图有 2n 个状态与 3m 条有向转移，其中 m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、距离数组和优先队列。
// ============================================================================

use std::cmp::Reverse;
use std::collections::BinaryHeap;

impl Solution {
    pub fn min_cost_excluding_max(n: i32, edges: Vec<Vec<i32>>) -> i64 {
        let n = n as usize;

        let mut g: Vec<Vec<(usize, i64)>> = vec![Vec::new(); n];
        for e in edges {
            let u = e[0] as usize;
            let v = e[1] as usize;
            let w = e[2] as i64;
            g[u].push((v, w));
            g[v].push((u, w));
        }

        let inf: i64 = i64::MAX / 4;
        // dist[u][0/1] 存储到达 u 时未用/已用免费机会的最短距离
        let mut dist = vec![[inf; 2]; n];
        dist[0][0] = 0;

        // (cur_cost, node, used)
        let mut pq = BinaryHeap::new();
        pq.push(Reverse((0_i64, 0_usize, 0_usize)));

        while let Some(Reverse((cur, u, used))) = pq.pop() {
            if cur > dist[u][used] {
                continue;
            }

            // 首次从最小堆弹出终点且已用免费机会时返回答案
            if u == n - 1 && used == 1 {
                return cur;
            }

            for &(v, w) in &g[u] {
                // normal edge
                let nxt = cur + w;
                // 正常走过边 (u, v) 并尝试松弛 dist[v][used]
                if nxt < dist[v][used] {
                    dist[v][used] = nxt;
                    pq.push(Reverse((nxt, v, used)));
                }

                // skip max edge (only once)
                // 未用过免费机会时，尝试以 0 代价走过该边并更新 dist[v][1]
                if used == 0 {
                    let nxt = cur;
                    if nxt < dist[v][1] {
                        dist[v][1] = nxt;
                        pq.push(Reverse((nxt, v, 1)));
                    }
                }
            }
        }

        dist[n - 1][1]
    }
}
