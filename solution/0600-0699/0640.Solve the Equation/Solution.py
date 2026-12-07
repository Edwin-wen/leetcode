# ============================================================================
# 640. 求解方程 - 方法一：数学
#
# 【题目描述】
# 求解一个给定的方程，将x以字符串 "x=#value" 的形式返回。该方程仅包含 '+' ， '-' 操作，变量 x 和其对应系数。
#
# 如果方程没有解或存在的解不为整数，请返回 "No solution" 。如果方程有无限解，则返回 “Infinite solutions” 。
#
# 题目保证，如果方程中只有一个解，则 'x' 的值是一个整数。
#
# 示例 1：
#
# 输入: equation = "x+5-3+x=6+x-2"
# 输出: "x=2"
#
# 示例 2:
#
# 输入: equation = "x=x"
# 输出: "Infinite solutions"
#
# 示例 3:
#
# 输入: equation = "2x=x"
# 输出: "x=0"
#
# 提示:
#
# - 3 <= equation.length <= 1000
#
# - equation 只有一个 '='.
#
# - 方程由绝对值在 [0, 100] 范围内且无任何前导零的整数和变量 'x' 组成。
#
# 【算法思路】
# 将方程按等号 '=' 拆分为左右两部分，分别解析出「未知数 x 的总系数」和「常数总和」，将方程化简为 x1 * x + y1 = x2 * x + y2。
# 比较系数：若 x1 == x2 且 y1 == y2，方程恒成立返回 Infinite solutions；若 x1 == x2 且 y1 != y2，方程矛盾返回 No solution；否则唯一整数解为 (y2 - y1) / (x1 - x2)。
#
# 【图示推演】
# equation = 「x+5-3+x=6+x-2」
#   左式解析: x1 = 1 + 1 = 2, y1 = 5 - 3 = 2  => 2x + 2
#   右式解析: x2 = 1,         y2 = 6 - 2 = 4  => 1x + 4
#   x1 != x2 => x = (4 - 2) / (2 - 1) = 2 => 「x=2」
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)（拆分字符串与切片），其中 n 为方程字符串长度。
# ============================================================================

class Solution:
    def solveEquation(self, equation: str) -> str:
        def f(s):
            x = y = 0
            # 若开头不为负号则补上 '+'，统一按「符号 + 主体」切分每项
            if s[0] != '-':
                s = '+' + s
            i, n = 0, len(s)
            while i < n:
                sign = 1 if s[i] == '+' else -1
                i += 1
                j = i
                # 双指针找出当前带符号项的结尾位置 j
                while j < n and s[j] not in '+-':
                    j += 1
                v = s[i:j]
                # 末位为 'x' 时累加 x 的系数（缺省系数为 1），否则累加常数
                if v[-1] == 'x':
                    x += sign * (int(v[:-1]) if len(v) > 1 else 1)
                else:
                    y += sign * int(v)
                i = j
            return x, y

        a, b = equation.split('=')
        x1, y1 = f(a)
        x2, y2 = f(b)
        # 根据左右两端的 x 系数差与常数差分类输出解
        if x1 == x2:
            return 'Infinite solutions' if y1 == y2 else 'No solution'
        return f'x={(y2 - y1) // (x1 - x2)}'
