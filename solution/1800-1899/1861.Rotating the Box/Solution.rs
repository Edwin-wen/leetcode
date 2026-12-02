// ============================================================================
// 1861. 旋转盒子 - 方法一：顺时针旋转 + 队列模拟重力下落
//
// 【算法思路】
// 1. 先将 m x n 矩阵顺时针旋转 90 度得到 n x m 矩阵 ans，映射关系为 ans[j][m - i - 1] = boxGrid[i][j]。
// 2. 对旋转后的每一列从底向上（i 从 n - 1 到 0）扫描，并用队列 q 记录当前可落入的空位行号：
//    - 遇到障碍物 '*'：石头无法穿过，清空队列 q；
//    - 遇到空位 '.'：将行号 i 入队；
//    - 遇到石头 '#' 且队列非空：将石头落入队首最低空位，当前位置变为 '.' 并入队。
//
// 【图示推演】
// 以 box = [[「#」,「.」,「#」]] 为例：
//   顺时针旋转 90 度 -> 列为 [「#」, 「.」, 「#」]^T（从上到下 i=0,1,2）
//   从底向上扫描：i=2('#'): q空不动 -> i=1('.'): q=[1] -> i=0('#'): 落至队首 1，ans[1]='#'，ans[0]='.'
//   结果：[[「.」], [「#」], [「#」]]
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，旋转矩阵与逐列扫描下落均访问每个格子常数次。
// - 空间复杂度：O(mn)，存储旋转后的结果矩阵，队列空间 O(n)。
// ============================================================================

use std::collections::VecDeque;

impl Solution {
    pub fn rotate_the_box(box_grid: Vec<Vec<char>>) -> Vec<Vec<char>> {
        let m: usize = box_grid.len();
        let n: usize = box_grid[0].len();
        let mut ans: Vec<Vec<char>> = vec![vec![' '; m]; n];

        for i in 0..m {
            for j in 0..n {
                // 顺时针旋转 90 度映射坐标
                ans[j][m - i - 1] = box_grid[i][j];
            }
        }

        for j in 0..m {
            let mut q: VecDeque<usize> = VecDeque::new();
            for i in (0..n).rev() {
                if ans[i][j] == '*' {
                    // 遇障碍物清空队列
                    q.clear();
                } else if ans[i][j] == '.' {
                    q.push_back(i);
                } else if !q.is_empty() {
                    // 石头落入最低空位，原位置变空并入队
                    let t = q.pop_front().unwrap();
                    ans[t][j] = '#';
                    ans[i][j] = '.';
                    q.push_back(i);
                }
            }
        }

        ans
    }
}
