# ============================================================================
# 3549. 两个多项式相乘 - 方法一：FFT
# 【题目描述】
# 给定两个整数数组 poly1 和 poly2，其中每个数组中下标 i 的元素表示多项式中 x^i 的系数。
#
# 设 A(x) 和 B(x) 分别是 poly1 和 poly2 表示的多项式。
#
# 返回一个长度为 (poly1.length + poly2.length - 1) 的整数数组 result 表示乘积多项式 R(x) = A(x) * B(x) 的系数，其中 result[i] 表示 R(x) 中 x^i 的系数。
#
# 示例 1：
#
# 输入：poly1 = [3,2,5], poly2 = [1,4]
#
# 输出：[3,14,13,20]
#
# 解释：
#
# - A(x) = 3 + 2x + 5x^2 且 B(x) = 1 + 4x
#
# - R(x) = (3 + 2x + 5x^2) * (1 + 4x)
#
# - R(x) = 3 * 1 + (3 * 4 + 2 * 1)x + (2 * 4 + 5 * 1)x^2 + (5 * 4)x^3
#
# - R(x) = 3 + 14x + 13x^2 + 20x^3
#
# - 因此，result = [3, 14, 13, 20]。
#
# 示例 2：
#
# 输入：poly1 = [1,0,-2], poly2 = [-1]
#
# 输出：[-1,0,2]
#
# 解释：
#
# - A(x) = 1 + 0x - 2x^2 且 B(x) = -1
#
# - R(x) = (1 + 0x - 2x^2) * (-1)
#
# - R(x) = -1 + 0x + 2x^2
#
# - 因此，result = [-1, 0, 2]。
#
# 示例 3：
#
# 输入：poly1 = [1,5,-3], poly2 = [-4,2,0]
#
# 输出：[-4,-18,22,-6,0]
#
# 解释：
#
# - A(x) = 1 + 5x - 3x^2 且 B(x) = -4 + 2x + 0x^2
#
# - R(x) = (1 + 5x - 3x^2) * (-4 + 2x + 0x^2)
#
# - R(x) = 1 * -4 + (1 * 2 + 5 * -4)x + (5 * 2 + -3 * -4)x^2 + (-3 * 2)x^3 + 0x^4
#
# - R(x) = -4 -18x + 22x^2 -6x^3 + 0x^4
#
# - 因此，result = [-4, -18, 22, -6, 0]。
#
# 提示：
#
# - 1 <= poly1.length, poly2.length <= 5 * 10^4
#
# - -10^3 <= poly1[i], poly2[i] <= 10^3
#
# - poly1 与 poly2 至少包含一个非零系数。
#
# 【算法思路】
# 两个多项式相乘等价于系数序列的离散卷积。使用迭代快速傅里叶变换（FFT）将时间复杂度从 O(n^2) 降至 O(n log n)。
# 先将结果长度 m = |poly1| + |poly2| - 1 向上补齐为 2 的幂 n；对两个多项式系数序列分别执行正 FFT 转换到点值表示。
# 在频域逐点相乘后执行逆 FFT（invert = true，最后除以 n），将结果复数的实部四舍五入取整即得乘积多项式系数。
# 【图示推演】
# 以 poly1 = [3, 2, 5], poly2 = [1, 4] 为例：
# 1. 结果长度 m = 3 + 2 - 1 = 4，补齐 2 的幂 n = 4
# 2. 正 FFT：fa = FFT([3, 2, 5, 0]), fb = FFT([1, 4, 0, 0])
# 3. 频域点乘：fa[i] *= fb[i] (0 <= i < 4)
# 4. 逆 FFT 并取实部四舍五入 -> [3, 14, 13, 20]
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为不小于 |poly1| + |poly2| - 1 的最小 2 的幂。
# 空间复杂度：O(n)，用于存储长度为 n 的复数数组。
# ============================================================================

class Solution:
    def multiply(self, poly1: list[int], poly2: list[int]) -> list[int]:
        if not poly1 or not poly2:
            return []

        m = len(poly1) + len(poly2) - 1
        n = 1
        # 向上补齐长度到 2 的幂 n
        while n < m:
            n <<= 1

        fa = list(map(complex, poly1)) + [0j] * (n - len(poly1))
        fb = list(map(complex, poly2)) + [0j] * (n - len(poly2))

        self._fft(fa, invert=False)
        self._fft(fb, invert=False)

        # 频域逐点相乘，随后逆 FFT 并四舍五入取实部
        for i in range(n):
            fa[i] *= fb[i]

        self._fft(fa, invert=True)
        return [int(round(fa[i].real)) for i in range(m)]

    def _fft(self, a: list[complex], invert: bool) -> None:
        n = len(a)

        j = 0
        # 位逆序置换以支持原地迭代 FFT
        for i in range(1, n):
            bit = n >> 1
            while j & bit:
                j ^= bit
                bit >>= 1
            j ^= bit
            if i < j:
                a[i], a[j] = a[j], a[i]

        len_ = 2
        # 自底向上执行各层蝴蝶变换
        while len_ <= n:
            ang = 2 * math.pi / len_ * (-1 if invert else 1)
            wlen = complex(math.cos(ang), math.sin(ang))
            for i in range(0, n, len_):
                w = 1 + 0j
                half = i + len_ // 2
                for j in range(i, half):
                    u = a[j]
                    v = a[j + len_ // 2] * w
                    a[j] = u + v
                    a[j + len_ // 2] = u - v
                    w *= wlen
            len_ <<= 1

        if invert:
            for i in range(n):
                a[i] /= n
