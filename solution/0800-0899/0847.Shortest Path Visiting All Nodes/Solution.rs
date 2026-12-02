// ============================================================================
// 847. 访问所有节点的最短路径 - 方法一：状态压缩 + BFS
// 【算法思路】
// 节点数 n <= 12，可用 n 位二进制掩码 st 表示已访问节点集合，状态 (i, st) 表示当前位于节点 i 且已访问集合为 st。
// 由于边权均为 1 且允许从任意节点出发，初始将所有 (i, 1 << i) 入队并标记已访问，按层做多源 BFS。
// 首次出队满足 st == (1 << n) - 1 的状态时，当前步数即为访问所有节点的最短路径长度。
//
// 【图示推演】
// graph = [[1,2,3],[0],[0],[0]], n = 4, 目标掩码 = 1111(15)
// 步数 0 (初始多源): (0,0001), (1,0010), (2,0100), (3,1000)
// 步数 1 (从 1 出发): (1,0010) ─> (0,0011)
// 步数 2: (0,0011) ─> (2,0111), (3,1011)
// 步数 3: (2,0111) ─> (0,0111) ─> 步数 4: (0,0111) ─> (3,1111) 命中返回 4
//
// 【复杂度分析】
// 时间复杂度：O(n^2 * 2^n)，共 n * 2^n 个状态，每个状态至多遍历 O(n) 条邻边。
// 空间复杂度：O(n * 2^n)，用于队列与访问标记表 vis。
//
// 【语言实现说明】
// 队列元素直接携带已走步数 count，采用单队列标准出队方式推进搜索。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    #[allow(dead_code)]
    pub fn shortest_path_length(graph: Vec<Vec<i32>>) -> i32 {
        let n = graph.len();
        // 二维布尔数组 vis 记录状态 (节点, 掩码) 是否已访问
        let mut vis = vec![vec![false; 1 << n]; n];
        let mut q = VecDeque::new();

        // Initialize the queue
        for i in 0..n {
            // 将每个起点及其初始步数 0 压入双端队列
            q.push_back(((i, 1 << i), 0));
            vis[i][1 << i] = true;
        }

        // Begin BFS
        while !q.is_empty() {
            let ((i, st), count) = q.pop_front().unwrap();
            // 首次弹出全集掩码时返回其携带的最短步数
            if st == (1 << n) - 1 {
                return count;
            }
            // If the path has not been visited
            for j in &graph[i] {
                // 计算转移后的掩码 nst，未访问则入队并累加步数
                let nst = st | (1 << *j);
                if !vis[*j as usize][nst] {
                    q.push_back(((*j as usize, nst), count + 1));
                    vis[*j as usize][nst] = true;
                }
            }
        }

        -1
    }
}
