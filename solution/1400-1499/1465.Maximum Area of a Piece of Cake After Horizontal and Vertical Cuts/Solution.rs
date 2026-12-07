// ============================================================================
// 1465. 切割后面积最大的蛋糕 - 方法一：排序
// 【题目描述】
// 矩形蛋糕的高度为 h 且宽度为 w，给你两个整数数组 horizontalCuts 和 verticalCuts，其中：
//
// - horizontalCuts[i] 是从矩形蛋糕顶部到第 i 个水平切口的距离
//
// - verticalCuts[j] 是从矩形蛋糕的左侧到第 j 个竖直切口的距离
//
// 请你按数组 horizontalCuts 和 verticalCuts 中提供的水平和竖直位置切割后，请你找出 面积最大 的那份蛋糕，并返回其 面积 。由于答案可能是一个很大的数字，因此需要将结果 对 10^9 + 7 取余 后返回。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：h = 5, w = 4, horizontalCuts = [1,2,4], verticalCuts = [1,3]
// 输出：4
// 解释：上图所示的矩阵蛋糕中，红色线表示水平和竖直方向上的切口。切割蛋糕后，绿色的那份蛋糕面积最大。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：h = 5, w = 4, horizontalCuts = [3,1], verticalCuts = [1]
// 输出：6
// 解释：上图所示的矩阵蛋糕中，红色线表示水平和竖直方向上的切口。切割蛋糕后，绿色和黄色的两份蛋糕面积最大。
//
// 示例 3：
//
// 输入：h = 5, w = 4, horizontalCuts = [3], verticalCuts = [3]
// 输出：9
//
// 提示：
//
// - 2 <= h, w <= 10^9
//
// - 1 <= horizontalCuts.length <= min(h - 1, 10^5)
//
// - 1 <= verticalCuts.length <= min(w - 1, 10^5)
//
// - 1 <= horizontalCuts[i] < h
//
// - 1 <= verticalCuts[i] < w
//
// - 题目数据保证 horizontalCuts 中的所有元素各不相同
//
// - 题目数据保证 verticalCuts 中的所有元素各不相同
//
// 【算法思路】
// 水平切口与竖直切口将蛋糕划分成独立网格，最大块的面积必然等于最大相邻水平间距与最大相邻竖直间距的乘积。
// 分别对水平和竖直切口排序，并补齐边界 0 与 h、w（或单独比较首尾边界差），求得两个方向的最大间隔后相乘并对 10^9 + 7 取模。
// 【图示推演】
// h = 5, w = 4, horizontalCuts = [1, 2, 4], verticalCuts = [1, 3]
// 水平补边界排序: [0, 1, 2, 4, 5] -> 相邻差 [1, 1, 2, 1] -> 最大高 x = 2
// 竖直补边界排序: [0, 1, 3, 4]    -> 相邻差 [1, 2, 1]    -> 最大宽 y = 2
// 最大面积 = (2 * 2) % (10^9 + 7) = 4
// 【复杂度分析】
// 时间复杂度：O(m log m + n log n)，空间复杂度：O(log m + log n)，其中 m、n 为两数组长度。
// ============================================================================

impl Solution {
    pub fn max_area(
        h: i32,
        w: i32,
        mut horizontal_cuts: Vec<i32>,
        mut vertical_cuts: Vec<i32>,
    ) -> i32 {
        const MOD: i64 = 1_000_000_007;

        horizontal_cuts.sort();
        vertical_cuts.sort();

        let m = horizontal_cuts.len();
        let n = vertical_cuts.len();

        // 初始化最大高度差为首尾切口到上下边界的距离较大值
        let mut x = i64::max(
            horizontal_cuts[0] as i64,
            (h as i64) - (horizontal_cuts[m - 1] as i64),
        );
        let mut y = i64::max(
            vertical_cuts[0] as i64,
            (w as i64) - (vertical_cuts[n - 1] as i64),
        );

        for i in 1..m {
            // 遍历相邻水平切口更新最大高度差
            x = i64::max(
                x,
                (horizontal_cuts[i] as i64) - (horizontal_cuts[i - 1] as i64),
            );
        }

        for i in 1..n {
            y = i64::max(y, (vertical_cuts[i] as i64) - (vertical_cuts[i - 1] as i64));
        }

        // 用 i64 计算乘积并取模，避免 i32 溢出
        ((x * y) % MOD) as i32
    }
}
