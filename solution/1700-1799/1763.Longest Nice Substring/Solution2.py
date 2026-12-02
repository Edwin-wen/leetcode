# ============================================================================
# 1763. 最长的美好子字符串 - 方法二：枚举 + 位运算
#
# 【算法思路】
# 英文字母共 26 对大小写，可用两个 32 位整数 lower 和 upper 作为位掩码，分别记录子串中出现的小写与大写字母。
# 枚举子串起点 i，右端点 j 向右扩展时更新对应位掩码；子串为美好字符串当且仅当 lower == upper。
# 若满足 lower == upper 且当前长度严格大于最大长度 mx，则更新答案，将单次校验降至 O(1)。
#
# 【图示推演】
# 以 s = 「YazaAay」 起点 i=3 为例：
#   j=3 ('a'): lower=0b1, upper=0b0 -> 不相等
#   j=4 ('A'): lower=0b1, upper=0b1 -> 相等，长度 2 -> 更新答案 「aA」
#   j=5 ('a'): lower=0b1, upper=0b1 -> 相等，长度 3 -> 更新答案 「aAa」
#   j=6 ('y'): lower=0b100...1, upper=0b1 -> 不相等
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，两层循环枚举子串，位掩码校验仅需 O(1)。
# 空间复杂度：O(1)，仅使用两个整数位掩码。
# ============================================================================

class Solution:
    def longestNiceSubstring(self, s: str) -> str:
        n = len(s)
        ans = ''
        for i in range(n):
            lower = upper = 0
            for j in range(i, n):
                # 按大小写更新对应的字母位掩码 lower 与 upper
                if s[j].islower():
                    lower |= 1 << (ord(s[j]) - ord('a'))
                else:
                    upper |= 1 << (ord(s[j]) - ord('A'))
                # 掩码相等即所有字母成对出现，更长时更新结果
                if lower == upper and len(ans) < j - i + 1:
                    ans = s[i : j + 1]
        return ans
