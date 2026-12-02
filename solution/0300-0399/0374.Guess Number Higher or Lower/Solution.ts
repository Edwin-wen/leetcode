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
// ============================================================================

/**
 * Forward declaration of guess API.
 * @param {number} num   your guess
 * @return 	            -1 if num is lower than the guess number
 *			             1 if num is higher than the guess number
 *                       otherwise return 0
 * var guess = function(num) {}
 */

function guessNumber(n: number): number {
    let l = 1;
    let r = n;
    while (l < r) {
        // 无符号右移求中点，防止 n 接近 2^31 - 1 时求和变负
        const mid = (l + r) >>> 1;
        // 若 mid >= pick（即 guess(mid) <= 0），将右边界收缩到 mid
        if (guess(mid) <= 0) {
            r = mid;
        // 否则说明 mid < pick，左边界右移至 mid + 1
        } else {
            l = mid + 1;
        }
    }
    return l;
}
