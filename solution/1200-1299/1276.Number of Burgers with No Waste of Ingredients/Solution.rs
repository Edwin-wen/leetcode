// ============================================================================
// 1276. 不浪费原料的汉堡制作方案 - 方法一：数学（解二元一次方程组）
// 【算法思路】
// 设巨无霸汉堡数量为 x、小皇堡数量为 y，不浪费原料等价于满足方程组：4x + 2y = tomatoSlices 且 x + y = cheeseSlices。
// 消元可得 2y = 4 * cheeseSlices - tomatoSlices，记 k = 4 * cheeseSlices - tomatoSlices，则 y = k / 2，x = cheeseSlices - y。
// 当且仅当 k 为偶数且 x >= 0、y >= 0 时存在合法方案 [x, y]，否则返回空数组。
// 【图示推演】
// 示例 1：tomatoSlices = 16, cheeseSlices = 7
//   k = 4 * 7 - 16 = 12（偶数）
//   y = 12 / 2 = 6 >= 0
//   x = 7 - 6 = 1 >= 0  -> 返回 [1, 6]
// 示例 2：tomatoSlices = 17, cheeseSlices = 4 -> k = -1（奇数且负）-> 返回 []
// 【复杂度分析】
// 时间复杂度：O(1)；空间复杂度：O(1)。
// ============================================================================

impl Solution {
    pub fn num_of_burgers(tomato_slices: i32, cheese_slices: i32) -> Vec<i32> {
        // 由方程组消元得到 2y = 4*cheese_slices - tomato_slices
        let k = 4 * cheese_slices - tomato_slices;
        let y = k / 2;
        let x = cheese_slices - y;
        // 校验 k 为偶数且 x、y 均为非负整数
        if k % 2 != 0 || y < 0 || x < 0 {
            Vec::new()
        } else {
            vec![x, y]
        }
    }
}
