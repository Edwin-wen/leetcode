// ============================================================================
// 374. 猜数字大小 - 方法一：二分查找
//
// 【算法思路】
// 目标数字 pick 位于有序区间 [1, n] 内，交互接口 guess(mid) 提供单调的方向反馈：
//   - guess(mid) == -1 表示 mid > pick（猜大了）；
//   - guess(mid) == 1  表示 mid < pick（猜小了）；
//   - guess(mid) == 0  表示 mid == pick（猜中）。
// 利用标准二分查找：若 guess(mid) <= 0，说明目标在 [left, mid] 中，收缩 right = mid；否则收缩 left = mid + 1，最终收敛到唯一答案。
//
// 【图示推演】
// 示例 n = 10, pick = 6，初始 [left, right] = [1, 10]：
//   mid = 5 -> guess(5) = 1 (5 < 6)  -> left = 6,  [6, 10]
//   mid = 8 -> guess(8) = -1 (8 > 6) -> right = 8, [6, 8]
//   mid = 7 -> guess(7) = -1 (7 > 6) -> right = 7, [6, 7]
//   mid = 6 -> guess(6) = 0          -> right = 6, [6, 6] 收敛返回 6。
//
// 【复杂度分析】
// 时间复杂度：O(log n)；空间复杂度：O(1)。
//
// 【语言实现说明】
// Rust 版本直接对 guess(mid) 的返回值进行三分支模式匹配，猜中（0）时提前 break 返回。
// ============================================================================

/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is lower than the guess number
 *			      1 if num is higher than the guess number
 *               otherwise return 0
 * unsafe fn guess(num: i32) -> i32 {}
 */

impl Solution {
    unsafe fn guessNumber(n: i32) -> i32 {
        let mut l = 1;
        let mut r = n;
        loop {
            // 防溢出计算中点 mid
            let mid = l + (r - l) / 2;
            // 依据交互反馈 -1（偏大）、1（偏小）或 0（猜中）精确收缩区间或提前返回
            match guess(mid) {
                -1 => {
                    r = mid - 1;
                }
                1 => {
                    l = mid + 1;
                }
                _ => {
                    // 猜中目标数字，直接跳出循环并返回 mid
                    break mid;
                }
            }
        }
    }
}
