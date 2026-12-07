// ============================================================================
// 2087. 网格图中机器人回家的最小代价 - 方法一：贪心
//
// 【题目描述】
// 给你一个 m x n 的网格图，其中 (0, 0) 是最左上角的格子，(m - 1, n - 1) 是最右下角的格子。给你一个整数数组 startPos ，startPos = [start_row, start_col] 表示 初始 有一个 机器人 在格子 (start_row, start_col) 处。同时给你一个整数数组 homePos ，homePos = [home_row, home_col] 表示机器人的 家 在格子 (home_row, home_col) 处。
//
// 机器人需要回家。每一步它可以往四个方向移动：上，下，左，右，同时机器人不能移出边界。每一步移动都有一定代价。再给你两个下标从 0 开始的整数数组：长度为 m 的数组 rowCosts 和长度为 n 的数组 colCosts 。
//
// - 如果机器人往 上 或者往 下 移动到第 r 行 的格子，那么代价为 rowCosts[r] 。
//
// - 如果机器人往 左 或者往 右 移动到第 c 列 的格子，那么代价为 colCosts[c] 。
//
// 请你返回机器人回家需要的 最小总代价 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：startPos = [1, 0], homePos = [2, 3], rowCosts = [5, 4, 3], colCosts = [8, 2, 6, 7]
// 输出：18
// 解释：一个最优路径为：
// 从 (1, 0) 开始
// -> 往下走到 (2, 0) 。代价为 rowCosts[2] = 3 。
// -> 往右走到 (2, 1) 。代价为 colCosts[1] = 2 。
// -> 往右走到 (2, 2) 。代价为 colCosts[2] = 6 。
// -> 往右走到 (2, 3) 。代价为 colCosts[3] = 7 。
// 总代价为 3 + 2 + 6 + 7 = 18
//
// 示例 2：
//
// 输入：startPos = [0, 0], homePos = [0, 0], rowCosts = [5], colCosts = [26]
// 输出：0
// 解释：机器人已经在家了，所以不需要移动。总代价为 0 。
//
// 提示：
//
// - m == rowCosts.length
//
// - n == colCosts.length
//
// - 1 <= m, n <= 10^5
//
// - 0 <= rowCosts[r], colCosts[c] <= 10^4
//
// - startPos.length == 2
//
// - homePos.length == 2
//
// - 0 <= start_row, home_row < m
//
// - 0 <= start_col, home_col < n
//
// 【算法思路】
// 1. 每进入某一行 r 需支付 rowCosts[r]，每进入某一列 c 需支付 colCosts[c]，与经过顺序无关。由于代价均为非负数，任何绕路或折返只会增加额外开销。
// 2. 设起点为 (x0, y0)，家为 (x1, y1)：若 x0 < x1 则向下经过行 [x0 + 1, x1]，若 x0 > x1 则向上经过行 [x1, x0 - 1]；列方向同理，分别累加对应行、列代价即可。
//
// 【图示推演】
// startPos = (1, 0), homePos = (2, 3)
// rowCosts = [5, 4, 3], colCosts = [8, 2, 6, 7]
//   行移动: 1 -> 2, 经过行 [2], dx = rowCosts[2] = 3
//   列移动: 0 -> 3, 经过列 [1, 2, 3], dy = 2 + 6 + 7 = 15
//   最小总代价 = dx + dy = 3 + 15 = 18
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为行数和列数。
// 空间复杂度：O(1)，仅使用常数额外空间。
// ============================================================================

impl Solution {
    pub fn min_cost(
        start_pos: Vec<i32>,
        home_pos: Vec<i32>,
        row_costs: Vec<i32>,
        col_costs: Vec<i32>,
    ) -> i32 {
        // 闭包累加闭区间 [i, j] 内的行或列代价
        let calc = |nums: &Vec<i32>, i: i32, j: i32| -> i32 {
            let mut res = 0;
            for k in i..=j {
                res += nums[k as usize];
            }
            res
        };

        let x0 = start_pos[0];
        let y0 = start_pos[1];
        let x1 = home_pos[0];
        let y1 = home_pos[1];

        // 计算行方向单调移动所需的总代价
        let dx = if x0 < x1 {
            calc(&row_costs, x0 + 1, x1)
        } else {
            calc(&row_costs, x1, x0 - 1)
        };

        // 计算列方向单调移动所需的总代价
        let dy = if y0 < y1 {
            calc(&col_costs, y0 + 1, y1)
        } else {
            calc(&col_costs, y1, y0 - 1)
        };

        dx + dy
    }
}
