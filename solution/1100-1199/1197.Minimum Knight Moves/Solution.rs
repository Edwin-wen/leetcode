// ============================================================================
// 1197. 进击的骑士 - 方法一：BFS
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
// 1. 骑士每次沿「日」字 8 个方向跳跃，每步代价均为 1，求从 (0, 0) 到 (x, y) 的最少步数即无权图最短路问题。
// 2. 使用队列按层广度优先搜索，配合访问数组（坐标整体平移以避开负数下标）或哈希集合去重，首次出队目标坐标时的层数即为答案。
// 【图示推演】
// 目标 (x, y) = (2, 1)
// 第 0 层: (0, 0)
// 第 1 层: (-2,1), (-1,2), (1,2), (2,1) <- 命中目标!
// 返回最小步数 1
// 【复杂度分析】
// 时间复杂度：O((|x| + |y|)^2)；空间复杂度：O((|x| + |y|)^2)。
// ============================================================================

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
        // The original x, y are from [-300, 300]
        // Let's shift them to [0, 600]
        // 将 [-300, 300] 平移到 [0, 600] 以便用二维数组判重
        let x: i32 = x + 300;
        let y: i32 = y + 300;
        let mut ret = -1;
        let mut vis: Vec<Vec<bool>> = vec![vec![false; 618]; 618];
        // <X, Y, Current Steps>
        let mut q: VecDeque<(i32, i32, i32)> = VecDeque::new();

        q.push_back((300, 300, 0));

        // 队首出队并检查是否到达目标坐标
        while !q.is_empty() {
            let (i, j, s) = q.front().unwrap().clone();
            q.pop_front();
            if i == x && j == y {
                ret = s;
                break;
            }
            Self::enqueue(&mut vis, &mut q, i, j, s);
        }

        ret
    }

    #[allow(dead_code)]
    fn enqueue(
        vis: &mut Vec<Vec<bool>>,
        q: &mut VecDeque<(i32, i32, i32)>,
        i: i32,
        j: i32,
        cur_step: i32,
    ) {
        let next_step = cur_step + 1;
        for (dx, dy) in DIR {
            let x = i + dx;
            let y = j + dy;
            // 过滤越界或已访问坐标后入队并累加步数
            if Self::check_bounds(x, y) || vis[x as usize][y as usize] {
                // This <X, Y> pair is either out of bound, or has been visited before
                // Just ignore this pair
                continue;
            }
            // Otherwise, add the pair to the queue
            // Also remember to update the vis vector
            vis[x as usize][y as usize] = true;
            q.push_back((x, y, next_step));
        }
    }

    #[allow(dead_code)]
    fn check_bounds(i: i32, j: i32) -> bool {
        i < 0 || i > 600 || j < 0 || j > 600
    }
}
