// ============================================================================
// 3219. 切蛋糕的最小总开销 II - 方法一：贪心 + 双指针
// 【算法思路】
// 与「切蛋糕 I」策略完全相同，但数据规模扩大至 m, n <= 10^5，总开销可能超过 32 位整数范围，需使用 64 位整数累加。
// 将 horizontalCut 与 verticalCut 降序排列，双指针每次贪心选择当前开销更大的切割线：横切乘以当前竖直块数 v 并令 h++，纵切乘以当前水平块数 h 并令 v++。
// 【图示推演】
// 以 m=3, n=2, H=[3,1], V=[5]（已降序）为例，初始 h=1, v=1：
// 1) 选 V[0]=5 纵切：ans += 5*1 = 5, v=2
// 2) 选 H[0]=3 横切：ans += 3*2 = 11, h=2
// 3) 选 H[1]=1 横切：ans += 1*2 = 13, h=3，最终总开销 13。
// 【复杂度分析】
// 时间复杂度 O(m log m + n log n)，空间复杂度 O(log m + log n)。
// ============================================================================

impl Solution {
    pub fn minimum_cost(
        m: i32,
        n: i32,
        mut horizontal_cut: Vec<i32>,
        mut vertical_cut: Vec<i32>,
    ) -> i64 {
        // 升序排序后从末尾倒序贪心选取最大开销
        horizontal_cut.sort();
        vertical_cut.sort();
        let (mut i, mut j) = ((m - 2) as isize, (n - 2) as isize);
        let (mut h, mut v) = (1_i64, 1_i64);
        let mut ans: i64 = 0;

        while i >= 0 || j >= 0 {
            // 双指针选择当前费用更大的方向切割
            if j < 0 || (i >= 0 && horizontal_cut[i as usize] > vertical_cut[j as usize]) {
                // 转为 i64 计算乘积防溢出并累加横切费用
                ans += horizontal_cut[i as usize] as i64 * v;
                i -= 1;
                h += 1;
            } else {
                ans += vertical_cut[j as usize] as i64 * h;
                j -= 1;
                v += 1;
            }
        }

        ans
    }
}
