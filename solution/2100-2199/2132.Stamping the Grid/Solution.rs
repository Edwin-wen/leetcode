// ============================================================================
// 2132. 用邮票贴满网格图 - 方法一：二维前缀和 + 二维差分
// 【题目描述】
// 给你一个 m x n 的二进制矩阵 grid ，每个格子要么为 0 （空）要么为 1 （被占据）。
//
// 给你邮票的尺寸为 stampHeight x stampWidth 。我们想将邮票贴进二进制矩阵中，且满足以下 限制 和 要求 ：
//
// - 覆盖所有 空 格子。
//
// - 不覆盖任何 被占据 的格子。
//
// - 我们可以放入任意数目的邮票。
//
// - 邮票可以相互有 重叠 部分。
//
// - 邮票不允许 旋转 。
//
// - 邮票必须完全在矩阵 内 。
//
// 如果在满足上述要求的前提下，可以放入邮票，请返回 true ，否则返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：grid = [[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0],[1,0,0,0]], stampHeight = 4, stampWidth = 3
// 输出：true
// 解释：我们放入两个有重叠部分的邮票（图中标号为 1 和 2），它们能覆盖所有与空格子。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：grid = [[1,0,0,0],[0,1,0,0],[0,0,1,0],[0,0,0,1]], stampHeight = 2, stampWidth = 2
// 输出：false
// 解释：没办法放入邮票覆盖所有的空格子，且邮票不超出网格图以外。
//
// 提示：
//
// - m == grid.length
//
// - n == grid[r].length
//
// - 1 <= m, n <= 10^5
//
// - 1 <= m * n <= 2 * 10^5
//
// - grid[r][c] 要么是 0 ，要么是 1 。
//
// - 1 <= stampHeight, stampWidth <= 10^5
//
// 【算法思路】
// 先构造二维前缀和数组 s，以便 O(1) 查询任意大小为 stampHeight x stampWidth 的子矩阵内是否存在被占据的格子（1）。
// 枚举所有不越界的邮票左上角 (i, j)，若该区域内 1 的数量为 0，则贪心贴上一张邮票，并用二维差分数组 d 在 O(1) 内将该区域覆盖次数 +1；最后对 d 求二维前缀和还原每个格子的覆盖次数，若存在空格子覆盖次数为 0 则返回 false。
// 【图示推演】
// 以 5x4 网格 (首列全 1，其余全 0) 和 4x3 邮票为例：
//   前缀和判定: (1,2)..(4,4) 和为 0 -> 差分标记覆盖区域 1
//               (2,2)..(5,4) 和为 0 -> 差分标记覆盖区域 2
//   还原差分矩阵: 所有 0 格子覆盖次数均 >= 1 -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(m * n)，空间复杂度：O(m * n)，其中 m 和 n 分别为网格的行数和列数。
// ============================================================================

impl Solution {
    pub fn possible_to_stamp(grid: Vec<Vec<i32>>, stamp_height: i32, stamp_width: i32) -> bool {
        let n: usize = grid.len();
        let m: usize = grid[0].len();

        let mut prefix_vec: Vec<Vec<i32>> = vec![vec![0; m + 1]; n + 1];

        // Initialize the prefix vector
        for i in 0..n {
            for j in 0..m {
                // 构建二维前缀和数组，用于 O(1) 查询子矩阵内占据格子数
                prefix_vec[i + 1][j + 1] =
                    prefix_vec[i][j + 1] + prefix_vec[i + 1][j] - prefix_vec[i][j] + grid[i][j];
            }
        }

        let mut diff_vec: Vec<Vec<i32>> = vec![vec![0; m + 1]; n + 1];

        // Construct the difference vector based on prefix sum vector
        for i in 0..n {
            for j in 0..m {
                // If the value of the cell is one, just bypass this
                if grid[i][j] == 1 {
                    continue;
                }
                // Otherwise, try stick the stamp
                let x: usize = i + (stamp_height as usize);
                let y: usize = j + (stamp_width as usize);
                // Check the bound
                if x <= n && y <= m {
                    // If the region can be sticked (All cells are empty, which means the sum will be zero)
                    if prefix_vec[x][y] - prefix_vec[x][j] - prefix_vec[i][y] + prefix_vec[i][j]
                        == 0
                    {
                        // Update the difference vector
                        // 区域全为空格子时，在二维差分数组中对该矩形区域覆盖次数 +1
                        diff_vec[i][j] += 1;
                        diff_vec[x][y] += 1;

                        diff_vec[x][j] -= 1;
                        diff_vec[i][y] -= 1;
                    }
                }
            }
        }

        let mut check_vec: Vec<Vec<i32>> = vec![vec![0; m + 1]; n + 1];

        // Check the prefix sum of difference vector, to determine if there is any empty cell left
        for i in 0..n {
            for j in 0..m {
                // If the value of the cell is one, just bypass this
                if grid[i][j] == 1 {
                    continue;
                }
                // Otherwise, check if the region is empty, by calculating the prefix sum of difference vector
                check_vec[i + 1][j + 1] =
                    check_vec[i][j + 1] + check_vec[i + 1][j] - check_vec[i][j] + diff_vec[i][j];
                // 还原差分覆盖次数，若空格子未被覆盖则返回 false
                if check_vec[i + 1][j + 1] == 0 {
                    return false;
                }
            }
        }

        true
    }
}
