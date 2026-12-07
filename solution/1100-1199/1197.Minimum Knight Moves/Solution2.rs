// ============================================================================
// 1197. 进击的骑士 - 方法二：双向 BFS
// 【题目描述】
// 一个坐标可以从 -infinity 延伸到 +infinity 的 无限大的 棋盘上，你的 骑士 驻扎在坐标为 [0, 0] 的方格里。
//
// 骑士的走法和中国象棋中的马相似，走 “日” 字：即先向左（或右）走 1 格，再向上（或下）走 2 格；或先向左（或右）走 2 格，再向上（或下）走 1 格。
//
// 每次移动，他都可以按图示八个方向之一前进。
//
// [图示见题面]
//
// 返回 骑士前去征服坐标为 [x, y] 的部落所需的最小移动次数 。本题确保答案是一定存在的。
//
// 示例 1：
//
// 输入：x = 2, y = 1
// 输出：1
// 解释：[0, 0] → [2, 1]
//
// 示例 2：
//
// 输入：x = 5, y = 5
// 输出：4
// 解释：[0, 0] → [2, 1] → [4, 2] → [3, 4] → [5, 5]
//
// 提示：
//
// - -300 <= x, y <= 300
//
// - 0 <= |x| + |y| <= 300
//
// 【算法思路】
// 1. 维护从起点 (0, 0) 与终点 (x, y) 同时出发的两个队列 q1、q2，以及对应的已访问步数映射 m1、m2。
// 2. 每次优先扩展节点数较少的一侧队列一整层，若扩展出的新坐标已存在于另一侧的映射中，则两侧相遇，返回两段步数之和。
// 【图示推演】
// 起点 (0,0) -> q1, 终点 (5,5) -> q2
// 两侧交替扩展更小队列，各自记录到起点/终点的步数 m1、m2
// 当某步扩展到交点 p 使 p 同时属于 m1 与 m2 时，最短步数 = step + 1 + m2[p] = 4
// 【复杂度分析】
// 时间复杂度：O((|x| + |y|)^2)，实际扩展节点数远少于单向 BFS；空间复杂度：O((|x| + |y|)^2)。
// ============================================================================

use std::collections::HashMap;
use std::collections::VecDeque;

const DIR: [(i32, i32); 8] = [
    (-2, 1),
    (2, 1),
    (-1, 2),
    (1, 2),
    (2, -1),
    (-2, -1),
    (1, -2),
    (-1, -2),
];

impl Solution {
    #[allow(dead_code)]
    pub fn min_knight_moves(x: i32, y: i32) -> i32 {
        if x == 0 && y == 0 {
            return 0;
        }
        // Otherwise, let's shift <X, Y> from [-300, 300] -> [0, 600]
        let x = x + 300;
        let y = y + 300;
        let mut ret = -1;
        // Initialize the two hash map, used to track if a node has been visited
        let mut map_to: HashMap<i32, i32> = HashMap::new();
        let mut map_from: HashMap<i32, i32> = HashMap::new();
        // Input the original status
        map_to.insert(601 * 300 + 300, 0);
        map_from.insert(601 * x + y, 0);
        let mut q_to: VecDeque<(i32, i32)> = VecDeque::new();
        let mut q_from: VecDeque<(i32, i32)> = VecDeque::new();
        // Initialize the two queue
        q_to.push_back((300, 300));
        q_from.push_back((x, y));

        while !q_to.is_empty() && !q_from.is_empty() {
            // 每次优先扩展长度更短的一侧队列
            let step = if q_to.len() < q_from.len() {
                Self::extend(&mut map_to, &mut map_from, &mut q_to)
            } else {
                Self::extend(&mut map_from, &mut map_to, &mut q_from)
            };
            if step != -1 {
                ret = step;
                break;
            }
        }

        ret
    }

    #[allow(dead_code)]
    fn extend(
        map_to: &mut HashMap<i32, i32>,
        map_from: &mut HashMap<i32, i32>,
        cur_q: &mut VecDeque<(i32, i32)>,
    ) -> i32 {
        let n = cur_q.len();
        for _ in 0..n {
            let (i, j) = cur_q.front().unwrap().clone();
            cur_q.pop_front();
            // The cur_step here must exist
            let cur_step = map_to.get(&(601 * i + j)).unwrap().clone();
            for (dx, dy) in DIR {
                let x = i + dx;
                let y = j + dy;
                // Check if this node has been visited
                // 跳过当前方向已经访问过的节点
                if map_to.contains_key(&(601 * x + y)) {
                    // Just ignore this node
                    continue;
                }
                // Check if this node has been visited by the other side
                // 若另一方向已访问过该节点，返回两端步数之和
                if map_from.contains_key(&(601 * x + y)) {
                    // We found the node
                    return (cur_step + 1 + map_from.get(&(601 * x + y)).unwrap().clone());
                }
                // Otherwise, update map_to and push the new node to queue
                map_to.insert(601 * x + y, cur_step + 1);
                cur_q.push_back((x, y));
            }
        }
        -1
    }
}
