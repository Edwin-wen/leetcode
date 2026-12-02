// clang-format off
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
// clang-format on

/**
 * Forward declaration of guess API.
 * @param  num   your guess
 * @return 	     -1 if num is lower than the guess number
 *			      1 if num is higher than the guess number
 *               otherwise return 0
 * int guess(int num);
 */

class Solution {
public:
    int guessNumber(int n) {
        int left = 1, right = n;
        while (left < right) {
            // 使用防溢出的方式计算区间中点 mid
            int mid = left + ((right - left) >> 1);
            // guess(mid) <= 0 说明 pick <= mid，保留 mid 收缩右边界
            if (guess(mid) <= 0) {
                right = mid;
            // guess(mid) == 1 说明 pick > mid，排除 mid 提升左边界
            } else {
                left = mid + 1;
            }
        }
        return left;
    }
};