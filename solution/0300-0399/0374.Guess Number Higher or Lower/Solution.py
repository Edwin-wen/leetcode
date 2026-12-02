# ============================================================================
# 374. 猜数字大小 - 方法一：二分查找
#
# 【算法思路】
# 目标数字 pick 位于有序区间 [1, n] 内，交互接口 guess(mid) 提供单调的方向反馈：
#   - guess(mid) == -1 表示 mid > pick（猜大了）；
#   - guess(mid) == 1  表示 mid < pick（猜小了）；
#   - guess(mid) == 0  表示 mid == pick（猜中）。
# 利用标准二分查找：若 guess(mid) <= 0，说明目标在 [left, mid] 中，收缩 right = mid；否则收缩 left = mid + 1，最终收敛到唯一答案。
#
# 【图示推演】
# 示例 n = 10, pick = 6，初始 [left, right] = [1, 10]：
#   mid = 5 -> guess(5) = 1 (5 < 6)  -> left = 6,  [6, 10]
#   mid = 8 -> guess(8) = -1 (8 > 6) -> right = 8, [6, 8]
#   mid = 7 -> guess(7) = -1 (7 > 6) -> right = 7, [6, 7]
#   mid = 6 -> guess(6) = 0          -> right = 6, [6, 6] 收敛返回 6。
#
# 【复杂度分析】
# 时间复杂度：O(log n)；空间复杂度：O(1)。
#
# 【语言实现说明】
# Python 利用 bisect.bisect 配自定义键 -guess(x)：随 x 增大 -guess(x) 单调非降（-1, 0, 1），bisect_right 返回 0 之后的索引（在 1..n 上恰好等于 pick 本身）。
# ============================================================================

# The guess API is already defined for you.
# @param num, your guess
# @return -1 if num is higher than the picked number
#          1 if num is lower than the picked number
#          otherwise return 0
# def guess(num: int) -> int:


class Solution:
    # 在有序区间 [1, n] 上利用二分查找快速定位目标数字
    def guessNumber(self, n: int) -> int:
        # 以 -guess(x) 为单调非降键值，在 [1, n] 上用 bisect 定位目标位置
        return bisect.bisect(range(1, n + 1), 0, key=lambda x: -guess(x))
