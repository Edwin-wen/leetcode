// ============================================================================
// 2087. 网格图中机器人回家的最小代价 - 方法一：贪心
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
