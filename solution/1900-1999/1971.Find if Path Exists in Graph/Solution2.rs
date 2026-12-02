// ============================================================================
// 1971. 寻找图中是否存在路径 - 方法二：广度优先搜索（BFS）
//
// 【算法思路】
// 1. 根据 edges 构建无向图邻接表 g，将起点 source 加入队列并标记为已访问。
// 2. 不断从队首取出顶点 i：若 i == destination 则返回 true；否则将所有未访问的邻接点 j 标记并入队。
// 3. 若队列清空仍未到达终点，说明两点不连通，返回 false。
//
// 【图示推演】
// 示例：n = 3, edges = [[0,1],[1,2],[2,0]], source = 0, destination = 2
//   初始队列：[0], vis={0}
//   弹出 0 -> 邻居 1, 2 入队 -> 队列 [1, 2]
//   弹出 1 -> 弹出 2 == destination -> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(n + m)，其中 n 为顶点数，m 为边数。
// 空间复杂度：O(n + m)，用于存储邻接表、访问标记与队列。
// ============================================================================

use std::collections::{HashSet, VecDeque};

impl Solution {
    pub fn valid_path(n: i32, edges: Vec<Vec<i32>>, source: i32, destination: i32) -> bool {
        let n = n as usize;
        let source = source as usize;
        let destination = destination as usize;

        let mut g = vec![Vec::new(); n];
        for edge in edges {
            let u = edge[0] as usize;
            let v = edge[1] as usize;
            // 构建无向图邻接表
            g[u].push(v);
            g[v].push(u);
        }

        let mut q = VecDeque::new();
        let mut vis = HashSet::new();
        q.push_back(source);
        vis.insert(source);

        while let Some(i) = q.pop_front() {
            // 队首节点为终点，存在有效路径
            if i == destination {
                return true;
            }
            for &j in &g[i] {
                if !vis.contains(&j) {
                    // 标记未访问邻接点并入队
                    vis.insert(j);
                    q.push_back(j);
                }
            }
        }

        false
    }
}
