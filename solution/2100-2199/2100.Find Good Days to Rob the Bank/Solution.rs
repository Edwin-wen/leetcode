// ============================================================================
// 2100. 适合野炊的日子 - 方法一：前后缀递推（动态规划）
//
// 【算法思路】
// 1. 若总天数 n <= 2 * time，不存在前后各有至少 time 天的日子，直接返回空列表。
// 2. 分别递推每个位置左右两侧的连续单调天数：left[i] 表示第 i 天前连续非递增的天数（若 security[i] <= security[i-1]，则 left[i] = left[i-1] + 1，否则为 0）；right[i] 表示第 i 天后连续非递减的天数（若 security[i] <= security[i+1]，则 right[i] = right[i+1] + 1，否则为 0）。
// 3. 遍历 [time, n - time) 内的每一天 i，若 min(left[i], right[i]) >= time，则第 i 天满足条件，加入答案。
//
// 【图示推演】
// security = [5, 3, 3, 3, 5, 6, 2], time = 2
//   left  (连续非递增): [0, 1, 2, 3, 0, 0, 1]
//   right (连续非递减): [0, 4, 3, 2, 1, 0, 0]
//   检查 i in [2, 5):
//     i=2: min(2, 3) = 2 >= 2 ✓   i=3: min(3, 2) = 2 >= 2 ✓
//     i=4: min(0, 1) = 0 <  2 ✗   -> 返回 [2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，三次线性遍历数组。
// 空间复杂度：O(n)，用于存储 left 和 right 两个递推数组。
//
// 【语言实现说明】
// Rust 版本先计算相邻元素的升降符号数组 g（-1 降、0 平、1 升），再用两个前缀和数组 a、b 分别统计严格上升与严格下降的次数，从而 O(1) 判断左侧无严格上升且右侧无严格下降。
// ============================================================================

use std::cmp::Ordering;

impl Solution {
    pub fn good_days_to_rob_bank(security: Vec<i32>, time: i32) -> Vec<i32> {
        let time = time as usize;
        let n = security.len();
        if time * 2 >= n {
            return vec![];
        }
        let mut g = vec![0; n];
        for i in 1..n {
            // 记录相邻两天的升降趋势符号 g[i]（-1 降、0 平、1 升）
            g[i] = match security[i].cmp(&security[i - 1]) {
                Ordering::Less => -1,
                Ordering::Greater => 1,
                Ordering::Equal => 0,
            };
        }
        let (mut a, mut b) = (vec![0; n + 1], vec![0; n + 1]);
        for i in 1..=n {
            // 前缀和 a 统计严格上升次数，b 统计严格下降次数
            a[i] = a[i - 1] + (if g[i - 1] == 1 { 1 } else { 0 });
            b[i] = b[i - 1] + (if g[i - 1] == -1 { 1 } else { 0 });
        }
        let mut res = vec![];
        for i in time..n - time {
            // 左侧 time 天无严格上升且右侧 time 天无严格下降即为合法日子
            if a[i + 1] - a[i + 1 - time] == 0 && b[i + 1 + time] - b[i + 1] == 0 {
                res.push(i as i32);
            }
        }
        res
    }
}
