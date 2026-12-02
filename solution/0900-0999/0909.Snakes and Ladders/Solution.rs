// ============================================================================
// 909. 蛇梯棋 - 方法一：BFS
//
// 【算法思路】
// 1. 将棋盘编号 1..n^2 视为无权图节点，每次掷骰可从当前编号 x 尝试走到 y ∈ [x+1, min(x+6, n^2)]，求到达 n^2 的最少掷骰次数即无权图最短路，使用 BFS 求解。
// 2. 编号 y 到二维坐标 (i, j) 的蛇形映射：先求自底向上的行号 i = (y-1)/n 与列偏移 j = (y-1)%n；若 i 为奇数行则列翻转 j = n-1-j；最后行翻转 i = n-1-i。
// 3. 若 board[i][j] != -1，则必须传送到 z = board[i][j]（否则 z = y）；使用 vis 避免重复入队，首次出队 n^2 时的层数即为最少步数。
//
// 【图示推演】
// 以 2x2 棋盘 board = [[-1, 4], [-1, 3]] 为例（编号：底行 1->2，顶行 4<-3）：
//   第 0 层：q = [1]
//   第 1 层：x=1 掷骰可达 y=2(梯子->3), y=3(无->3), y=4(无->4) -> q = [3, 4]
//   第 2 层：出队 4 == n^2，返回最少步数 1（或同层检出）。
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，每个编号最多入队一次，每次最多枚举 6 个后继。
// - 空间复杂度：O(n^2)，队列与访问标记数组 vis 的大小均为 O(n^2)。
// ============================================================================

use std::collections::{HashSet, VecDeque};

impl Solution {
    pub fn snakes_and_ladders(board: Vec<Vec<i32>>) -> i32 {
        let n = board.len();
        let m = (n * n) as i32;
        let mut q = VecDeque::new();
        q.push_back(1);
        let mut vis = HashSet::new();
        vis.insert(1);
        let mut ans = 0;

        while !q.is_empty() {
            for _ in 0..q.len() {
                let x = q.pop_front().unwrap();
                // 首次到达终点 n^2，当前 BFS 层数即为最少掷骰次数
                if x == m {
                    return ans;
                }
                for y in x + 1..=i32::min(x + 6, m) {
                    // 将编号 y 按蛇形规则映射为矩阵坐标 (i, j)
                    let (mut i, mut j) = ((y - 1) / n as i32, (y - 1) % n as i32);
                    if i % 2 == 1 {
                        j = (n as i32 - 1) - j;
                    }
                    i = (n as i32 - 1) - i;
                    // 遇到蛇或梯子则强制传送至目的地，否则停留在 y
                    let z = if board[i as usize][j as usize] == -1 {
                        y
                    } else {
                        board[i as usize][j as usize]
                    };
                    // 未访问过的目标格子入队并标记
                    if !vis.contains(&z) {
                        vis.insert(z);
                        q.push_back(z);
                    }
                }
            }
            ans += 1;
        }

        -1
    }
}
