// ============================================================================
// 1020. 飞地的数量 - 方法三：显式栈
//
// 【算法思路】
// 当网格中存在贴近边界蜿蜒数千格的陆地长链时，递归 DFS 存在栈溢出风险；而淹没操作只关心能否走到并标 0，不依赖递归返回值。
// 因此使用显式栈（迭代 DFS）代替系统调用栈：从边界陆地出发，先将该格置 0 后压入栈中。
// 循环弹出栈顶坐标，检查四个方向上仍为 1 的邻居，立即置 0 并入栈；全部边界淹没完毕后统计剩余 1 的总数。
//
// 【图示推演】
// 以边界陆地 (0,1) 连通 (0,2) -> (1,2) 为例：
// 起点 (0,1) 置 0 入栈: stk = [(0,1)]
// 弹出 (0,1)，发现 (0,2)==1 -> 置 0 入栈: stk = [(0,2)]
// 弹出 (0,2)，发现 (1,2)==1 -> 置 0 入栈: stk = [(1,2)]
// 弹出 (1,2)，无新陆地，栈空结束；最后累加矩阵剩余的 1。
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，每个单元格最多入栈和弹出各一次。
// 空间复杂度：O(m * n)，显式栈最多保存 O(m * n) 个坐标。
// ============================================================================

impl Solution {
    pub fn num_enclaves(mut grid: Vec<Vec<i32>>) -> i32 {
        let m = grid.len();
        let n = grid[0].len();
        let dirs = [-1, 0, 1, 0, -1];

        let flood = |grid: &mut Vec<Vec<i32>>, i: usize, j: usize| {
            grid[i][j] = 0;
            // 用显式 Vec 栈实现迭代 DFS，避免长链递归栈溢出
            let mut stk = vec![(i, j)];
            while let Some((a, b)) = stk.pop() {
                for k in 0..4 {
                    let x = a as i32 + dirs[k];
                    let y = b as i32 + dirs[k + 1];
                    if x >= 0 && y >= 0 {
                        let (x, y) = (x as usize, y as usize);
                        // 对边界内的陆地邻格立刻置 0 并入栈
                        if x < m && y < n && grid[x][y] == 1 {
                            grid[x][y] = 0;
                            stk.push((x, y));
                        }
                    }
                }
            }
        };

        // 处理上下两条边界上的陆地
        for j in 0..n {
            if grid[0][j] == 1 {
                flood(&mut grid, 0, j);
            }
            if grid[m - 1][j] == 1 {
                flood(&mut grid, m - 1, j);
            }
        }

        // 处理左右两条边界上的陆地
        for i in 0..m {
            if grid[i][0] == 1 {
                flood(&mut grid, i, 0);
            }
            if grid[i][n - 1] == 1 {
                flood(&mut grid, i, n - 1);
            }
        }

        // 统计网格中剩余的 1
        grid.into_iter().flatten().filter(|&x| x == 1).count() as i32
    }
}
