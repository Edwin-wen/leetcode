# ============================================================================
# 3348. 最小可整除数位乘积 II - 方法一：质因数分解 + 贪心从右向左构造
# 【题目描述】
# 给你一个字符串 num ，表示一个 正 整数，同时给你一个整数 t 。
#
# 如果一个整数 没有 任何数位是 0 ，那么我们称这个整数是 无零 数字。
#
# 请你返回一个字符串，这个字符串对应的整数是大于等于 num 的 最小无零 整数，且 各数位之积 能被 t 整除。如果不存在这样的数字，请你返回 "-1" 。
#
# 示例 1：
#
# 输入：num = "1234", t = 256
#
# 输出："1488"
#
# 解释：
#
# 大于等于 1234 且能被 256 整除的最小无零整数是 1488 ，它的数位乘积为 256 。
#
# 示例 2：
#
# 输入：num = "12355", t = 50
#
# 输出："12355"
#
# 解释：
#
# 12355 已经是无零且数位乘积能被 50 整除的整数，它的数位乘积为 150 。
#
# 示例 3：
#
# 输入：num = "11111", t = 26
#
# 输出："-1"
#
# 解释：
#
# 不存在大于等于 11111 且数位乘积能被 26 整除的整数。
#
# 提示：
#
# - 2 <= num.length <= 2 * 10^5
#
# - num 只包含 ['0', '9'] 之间的数字。
#
# - num 不包含前导 0 。
#
# - 1 <= t <= 10^14
#
# 【算法思路】
# 数位 1~9 仅含质因子 2, 3, 5, 7；若 t 除尽 2, 3, 5, 7 后仍大于 1，则无解返回 「-1」。
# 将所需质因子 (c2, c3, c5, c7) 贪心打包为最少个数的数位（优先凑 8、9、6、4），按升序排列即为最小字典序后缀；若所需最少位数大于 len(num)，直接返回该数。
# 否则若 num 无 0 且已满足 t 的质因子需求则直接返回 num；再从右向左（且不超过第一个 '0' 的位置）枚举要增大的位置 i 及更大的数字 bigger，计算剩余所需质因子打包后的最少位数，若不超过右侧空位数 space，则在中间补 '1' 并拼上升序后缀即可；若无法在原长度内构造，则长度加 1 并在高位补 '1'。
# 【图示推演】
# 示例：num = 「1234」, t = 256 = 2^8
# 打包 2^8：8*8*4 -> 最少 3 位 「488」 <= 4 位
# 从右向左尝试：i=3(4) 与 i=2(3) 右侧空位不足；i=1(2) 增大为 4(含 2^2)，剩余需 2^6 -> 打包为 「88」(2位 <= space=2)
# 拼接结果：num[0..0]「1」 + 「4」 + 「88」 = 「1488」
# 【复杂度分析】
# 时间复杂度：O(n + log t)，n 为 num 长度，每位最多尝试 9 个更大数字，质因子打包为 O(1)。
# 空间复杂度：O(n)，构造返回字符串所需的空间。
# ============================================================================

class Solution:
    def smallestNumber(self, num: str, t: int) -> str:
        digit_primes = [
            [0, 0, 0, 0],
            [0, 0, 0, 0],
            [1, 0, 0, 0],
            [0, 1, 0, 0],
            [2, 0, 0, 0],
            [0, 0, 1, 0],
            [1, 1, 0, 0],
            [0, 0, 0, 1],
            [3, 0, 0, 0],
            [0, 2, 0, 0],
        ]

        def factorize(target: int):
            counts = [0, 0, 0, 0]
            for i, p in enumerate((2, 3, 5, 7)):
                while target % p == 0:
                    target //= p
                    counts[i] += 1
            return counts, target == 1

        def subtract(a, b):
            return [max(0, x - y) for x, y in zip(a, b)]

        def to_digits(primes):
            # 贪心将质因子打包成最少个数的数位（优先凑 8、9、6、4）
            count8 = primes[0] // 3
            remaining2 = primes[0] % 3
            count9 = primes[1] // 2
            count3 = primes[1] % 2
            count4 = remaining2 // 2
            count2 = remaining2 % 2
            count6 = 0
            if count2 == 1 and count3 == 1:
                count2 = count3 = 0
                count6 = 1
            if count3 == 1 and count4 == 1:
                count2 = 1
                count6 = 1
                count3 = count4 = 0
            return [
                0,
                0,
                count2,
                count3,
                count4,
                primes[2],
                count6,
                primes[3],
                count8,
                count9,
            ]

        def construct(digits) -> str:
            return "".join(str(d) * digits[d] for d in range(2, 10))

        required, ok = factorize(t)
        # 分解 t 的 2,3,5,7 质因子；若含其他质因子则无解
        if not ok:
            return "-1"
        need = to_digits(required)
        if sum(need) > len(num):
            return construct(need)

        prefix = [0, 0, 0, 0]
        for ch in num:
            d = ord(ch) - 48
            for i in range(4):
                prefix[i] += digit_primes[d][i]
        first_zero = num.find("0")
        if first_zero == -1:
            first_zero = len(num)
            # 若 num 本身无 0 且质因子已覆盖 t，则直接返回 num
            if all(r <= p for r, p in zip(required, prefix)):
                return num

        n = len(num)
        for i in range(n - 1, -1, -1):
            d = ord(num[i]) - 48
            prefix = subtract(prefix, digit_primes[d])
            space = n - 1 - i
            # 首个 '0' 右侧的位置无法保留前缀中的 '0'，直接跳过
            if i > first_zero:
                continue
            for bigger in range(d + 1, 10):
                suffix = to_digits(
                    subtract(subtract(required, prefix), digit_primes[bigger])
                )
                if sum(suffix) <= space:
                    # 拼接前缀、增大位、补足的 '1' 及升序最小后缀
                    return (
                        num[:i]
                        + str(bigger)
                        + "1" * (space - sum(suffix))
                        + construct(suffix)
                    )
        ext = to_digits(required)
        return "1" * (n + 1 - sum(ext)) + construct(ext)
