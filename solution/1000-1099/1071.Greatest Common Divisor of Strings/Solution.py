# ============================================================================
# 1071. 字符串的最大公因子 - 方法一：倒序枚举前缀长度
#
# 【题目描述】
# 对于字符串 s 和 t，只有在 s = t + t + t + ... + t + t（t 自身连接 1 次或多次）时，我们才认定 “t 能除尽 s”。
#
# 给定两个字符串 str1 和 str2 。返回 最长字符串 x，要求满足 x 能除尽 str1 且 x 能除尽 str2 。
#
# 示例 1：
#
# 输入：str1 = "ABCABC", str2 = "ABC"
#
# 输出："ABC"
#
# 示例 2：
#
# 输入：str1 = "ABABAB", str2 = "ABAB"
#
# 输出："AB"
#
# 示例 3：
#
# 输入：str1 = "LEET", str2 = "CODE"
#
# 输出：""
#
# 示例 4：
#
# 输入：str1 = "AAAAAB", str2 = "AAA"
#
# 输出：""
#
# 提示：
#
# - 1 <= str1.length, str2.length <= 1000
#
# - str1 和 str2 由大写英文字母组成
#
# 【算法思路】
# 若字符串 t 是 str1 和 str2 的公因子，则 t 必为两者共同的前缀，且长度不超过 min(len(str1), len(str2))。
# 从最长可能长度 min(len(str1), len(str2)) 向下枚举前缀 t = str1[:i]，每次通过反复拼接 t 检查其能否恰好拼出 str1 与 str2；首个满足条件的 t 即为最长公因子。
#
# 【图示推演】
# str1 = 「ABABAB」, str2 = 「ABAB」, min_len = 4
# i=4: t=「ABAB」-> check(「ABAB」, 「ABABAB」) 拼接得「ABABABAB」!= str1, 失败
# i=3: t=「ABA」 -> check(「ABA」, 「ABABAB」) 拼接得「ABAABA」!= str1, 失败
# i=2: t=「AB」  -> 拼 3 次得「ABABAB」, 拼 2 次得「ABAB」, 均成功 -> 返回 「AB」
#
# 【复杂度分析】
# 时间复杂度：O((m + n) * min(m, n))，m、n 分别为两串长度；空间复杂度：O(m + n)。
# ============================================================================

class Solution:
    def gcdOfStrings(self, str1: str, str2: str) -> str:
        def check(a, b):
            c = ""
            # 反复拼接子串 a 直到长度不少于 b，检验是否完全一致
            while len(c) < len(b):
                c += a
            return c == b

        # 从最长可能前缀长度向下枚举，最先通过校验的即为最大公因子
        for i in range(min(len(str1), len(str2)), 0, -1):
            t = str1[:i]
            if check(t, str1) and check(t, str2):
                return t
        return ''
