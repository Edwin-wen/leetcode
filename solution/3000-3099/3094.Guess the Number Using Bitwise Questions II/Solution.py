# ============================================================================
# 3094. 使用按位查询猜测数字 II - 方法一：位运算
#
# 【算法思路】
# 1. 每次调用 commonBits(num) 会返回当前 n 与 num 相同二进制位的个数，随后执行 n ^= num。
# 2. 对同一掩码 1 << i 连续调用两次 commonBits(1 << i)：第二次调用会把 n 异或回原值，不破坏后续查询。
# 3. 比较两次返回值 count1 和 count2：第一次查询后仅第 i 位被翻转；若原来第 i 位为 1，翻转后变成 0 会导致与 1 << i 的相同位数减少 1（即 count1 > count2），据此逐位还原 n。
#
# 【图示推演】
# 假设隐藏数字 n 的第 i 位为 1，其余 29 位中有 k 个 0（与 1<<i 的 0 相同）：
# 第 1 次 commonBits(1<<i)：第 i 位同为 1，返回 count1 = k + 1，随后 n 的第 i 位翻为 0
# 第 2 次 commonBits(1<<i)：第 i 位不同，返回 count2 = k，随后 n 的第 i 位翻回 1
# 因为 count1 > count2，确认原 n 的第 i 位为 1，执行 n |= (1 << i)。
#
# 【复杂度分析】
# 时间复杂度：O(log n)，固定探测 32 个二进制位（每位调用两次 API）。
# 空间复杂度：O(1)，仅使用常数个额外变量。
# ============================================================================

# Definition of commonBits API.
# def commonBits(num: int) -> int:


class Solution:
    def findNumber(self) -> int:
        n = 0
        for i in range(32):
            # 连续两次查询 1 << i，在探测该位的同时恢复隐藏数
            count1 = commonBits(1 << i)
            count2 = commonBits(1 << i)
            # 若第一次计数更大，说明原数第 i 位为 1，置位还原
            if count1 > count2:
                n |= 1 << i
        return n
