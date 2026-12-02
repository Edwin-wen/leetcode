// ============================================================================
// 200. 岛屿数量 - 方法二：广度优先搜索（BFS 沉岛）
//
// 【算法思路】
// 扫描网格遇到 '1' 时岛屿计数加 1，并使用队列按层向外扩展淹没整座岛屿。
// 关键细节：必须在新邻居入队的同时（而非出队时）立即将其标记为 '0'，否则同一陆地格子可能被多个已出队邻居重复加入队列导致内存和耗时膨胀。
//
// 【图示推演】
// 起点 (0,0) 置 '0' 并入队 q=[(0,0)]
// 出队 (0,0) -> 发现邻居 (0,1)='1'、(1,0)='1' -> 立即置 '0' 并入队
// 继续出队直到队列清空，整座连通岛屿全部转为 '0'
//
// 【复杂度分析】
// - 时间复杂度：O(mn)，每个格子至多入队出队一次。
// - 空间复杂度：O(min(m, n)) 到 O(mn)，队列在扩展波前中最多保存的节点数。
// ============================================================================

use std::collections::VecDeque;

const DIRS: [i32; 5] = [-1, 0, 1, 0, -1];

impl Solution {
    pub fn num_islands(grid: Vec<Vec<char>>) -> i32 {
        fn bfs(grid: &mut Vec<Vec<char>>, i: usize, j: usize) {
            // 起点立刻标记为 '0' 防止回访
            grid[i][j] = '0';
            let mut queue = VecDeque::from([(i, j)]);
            while !queue.is_empty() {
                let (i, j) = queue.pop_front().unwrap();
                for k in 0..4 {
                    let x = (i as i32) + DIRS[k];
                    let y = (j as i32) + DIRS[k + 1];
                    if x >= 0
                        && (x as usize) < grid.len()
                        && y >= 0
                        && (y as usize) < grid[0].len()
                        && grid[x as usize][y as usize] == '1'
                    {
                        // 先标 '0' 再入队，避免同一陆地格被相邻节点重复加入队列
                        grid[x as usize][y as usize] = '0';
                        queue.push_back((x as usize, y as usize));
                    }
                }
            }
        }

        let mut grid = grid;
        let mut ans = 0;
        for i in 0..grid.len() {
            for j in 0..grid[0].len() {
                if grid[i][j] == '1' {
                    // 遇到未访问的 '1' 即启动 BFS 淹没并加一
                    bfs(&mut grid, i, j);
                    ans += 1;
                }
            }
        }
        ans
    }
}
