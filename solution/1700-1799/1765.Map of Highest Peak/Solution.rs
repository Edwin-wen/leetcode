// ============================================================================
// 1765. 地图中的最高点 - 方法一：多源 BFS
//
// 【题目描述】
// 给你一个大小为 m x n 的整数矩阵 isWater ，它代表了一个由 陆地 和 水域 单元格组成的地图。
//
// - 如果 isWater[i][j] == 0 ，格子 (i, j) 是一个 陆地 格子。
//
// - 如果 isWater[i][j] == 1 ，格子 (i, j) 是一个 水域 格子。
//
// 你需要按照如下规则给每个单元格安排高度：
//
// - 每个格子的高度都必须是非负的。
//
// - 如果一个格子是 水域 ，那么它的高度必须为 0 。
//
// - 任意相邻的格子高度差 至多 为 1 。当两个格子在正东、南、西、北方向上相互紧挨着，就称它们为相邻的格子。（也就是说它们有一条公共边）
//
// 找到一种安排高度的方案，使得矩阵中的最高高度值 最大 。
//
// 请你返回一个大小为 m x n 的整数矩阵 height ，其中 height[i][j] 是格子 (i, j) 的高度。如果有多种解法，请返回 任意一个 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：isWater = [[0,1],[0,0]]
// 输出：[[1,0],[2,1]]
// 解释：上图展示了给各个格子安排的高度。
// 蓝色格子是水域格，绿色格子是陆地格。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：isWater = [[0,0,1],[1,0,0],[0,0,0]]
// 输出：[[1,1,0],[0,1,1],[1,2,2]]
// 解释：所有安排方案中，最高可行高度为 2 。
// 任意安排方案中，只要最高高度为 2 且符合上述规则的，都为可行方案。
//
// 提示：
//
// - m == isWater.length
//
// - n == isWater[i].length
//
// - 1 <= m, n <= 1000
//
// - isWater[i][j] 要么是 0 ，要么是 1 。
//
// - 至少有 1 个水域格子。
//
// 注意：本题与 542 题相同。
//
// 【算法思路】
// 水域格子高度固定为 0，且相邻格子高度差不超过 1，因此每个陆地格子能达到的最大高度恰好是它到最近水域格子的曼哈顿距离。
// 采用多源广度优先搜索：初始化所有水域格子高度为 0 并全部入队，所有陆地格子标记为 -1（未访问）。
// 从队列依次弹出格子向四个方向扩展，首次访问到的陆地格子高度设为当前高度 + 1 并入队。
//
// 【图示推演】
// 以 isWater = [[0, 1], [0, 0]] 为例：
//   初始化：ans = [[-1, 0], [-1, -1]]，队列 q = [(0,1)]
//   弹出 (0,1) 高度 0 -> 扩展 (0,0)=1, (1,1)=1，队列 q = [(0,0), (1,1)]
//   弹出 (0,0) 高度 1 -> 扩展 (1,0)=2，队列 q = [(1,1), (1,0)]
//   最终高度矩阵：[[1, 0], [2, 1]]
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个格子最多入队和出队一次。
// 空间复杂度：O(m * n)，队列和结果矩阵占用 O(m * n) 空间。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    #[allow(dead_code)]
    pub fn highest_peak(is_water: Vec<Vec<i32>>) -> Vec<Vec<i32>> {
        let n = is_water.len();
        let m = is_water[0].len();
        let mut ret_vec = vec![vec![-1; m]; n];
        let mut q: VecDeque<(usize, usize)> = VecDeque::new();
        let vis_pair: Vec<(i32, i32)> = vec![(-1, 0), (1, 0), (0, -1), (0, 1)];

        // Initialize the return vector
        for i in 0..n {
            for j in 0..m {
                // 将所有水域格子高度设为 0 并作为多源起点入队
                if is_water[i][j] == 1 {
                    // This cell is water, the height of which must be 0
                    ret_vec[i][j] = 0;
                    q.push_back((i, j));
                }
            }
        }

        while !q.is_empty() {
            // Get the front X-Y Coordinates
            let (x, y) = q.front().unwrap().clone();
            q.pop_front();
            // Traverse through the vis pair
            for d in &vis_pair {
                let (dx, dy) = *d;
                // 检查四邻域坐标合法性以及是否尚未访问
                if Self::check_bounds((x as i32) + dx, (y as i32) + dy, n as i32, m as i32) {
                    if ret_vec[((x as i32) + dx) as usize][((y as i32) + dy) as usize] == -1 {
                        // This cell hasn't been visited, update its height
                        // 未访问陆地高度设为当前格高度 + 1 并入队
                        ret_vec[((x as i32) + dx) as usize][((y as i32) + dy) as usize] =
                            ret_vec[x][y] + 1;
                        // Enqueue the current cell
                        q.push_back((((x as i32) + dx) as usize, ((y as i32) + dy) as usize));
                    }
                }
            }
        }

        ret_vec
    }

    #[allow(dead_code)]
    fn check_bounds(i: i32, j: i32, n: i32, m: i32) -> bool {
        i >= 0 && i < n && j >= 0 && j < m
    }
}
