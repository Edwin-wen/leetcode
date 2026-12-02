// ============================================================================
// 296. 最佳的碰头地点 - 方法一：曼哈顿距离维度拆分 + 中位数
//
// 【算法思路】
// 两点间的曼哈顿距离 |x1 - x2| + |y1 - y2| 可以将横坐标与纵坐标完全独立开来，分别求最小值再相加。
// 在一维数轴上，给定若干点坐标，到所有点距离绝对值之和最小的点恰为这些坐标的中位数（任意中位数均可使左右两侧点数平衡）。
// 按行序扫描网格收集所有 1 的行坐标 rows 和列坐标 cols：由于按行遍历，rows 天然有序；只需对 cols 排序。分别取 rows 和 cols 的中位数作为最佳碰头点 (i, j)，累加各点到中位数的绝对差即可。
//
// 【图示推演】
// 示例：grid = [[1,0,0,0,1],[0,0,0,0,0],[0,0,1,0,0]]
// 三个 1 的位置：(0,0), (0,4), (2,2)
// rows = [0, 0, 2] (已有序)   -> 中位数 i = 0 -> 行距离 = |0-0|+|0-0|+|2-0| = 2
// cols = [0, 4, 2] -> 排序 [0, 2, 4] -> 中位数 j = 2 -> 列距离 = |0-2|+|2-2|+|4-2| = 4
// 最小总距离 = 2 + 4 = 6
//
// 【复杂度分析】
// - 时间复杂度：O(mn + k log k)，k 为 1 的个数（最多 mn），遍历网格 O(mn)，对 cols 排序 O(k log k)。
// - 空间复杂度：O(k)，用于存储所有 1 的行坐标与列坐标数组。
// ============================================================================

impl Solution {
    #[allow(dead_code)]
    pub fn min_total_distance(grid: Vec<Vec<i32>>) -> i32 {
        let n = grid.len();
        let m = grid[0].len();

        let mut row_vec = Vec::new();
        let mut col_vec = Vec::new();

        // Initialize the two vector
        for i in 0..n {
            for j in 0..m {
                // 遍历网格收集朋友位置的行坐标与列坐标
                if grid[i][j] == 1 {
                    row_vec.push(i as i32);
                    col_vec.push(j as i32);
                }
            }
        }

        // Since the row vector is originally sorted, we only need to sort the col vector here
        // 行坐标已按行扫描有序，只需对列坐标排序
        col_vec.sort();

        // 分别计算行、列方向到各自中位数的曼哈顿距离之和
        Self::compute_manhattan_dis(&row_vec, row_vec[row_vec.len() / 2])
            + Self::compute_manhattan_dis(&col_vec, col_vec[col_vec.len() / 2])
    }

    #[allow(dead_code)]
    fn compute_manhattan_dis(v: &Vec<i32>, e: i32) -> i32 {
        let mut ret = 0;

        for num in v {
            ret += (num - e).abs();
        }

        ret
    }
}
