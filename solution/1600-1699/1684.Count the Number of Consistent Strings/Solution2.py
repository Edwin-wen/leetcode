# ============================================================================
# 1684. 统计一致字符串的数目 - 方法二：位运算
#
# 【算法思路】
# 由于仅包含 26 个小写字母，可用一个 32 位整数的二进制位掩码表示字符串中出现的字符集合。
# 先计算 allowed 的掩码 mask，再对每个单词 w 计算掩码 f(w)；若 (mask | f(w)) == mask，说明 w 的字符集是 allowed 的子集，答案加一。
#
# 【图示推演】
# 以 allowed = 「ab」 为例，mask = 0b11：
#   「ad」 -> f=0b1001，mask|f = 0b1011 != 0b11 (不一致)
#   「aaab」 -> f=0b11，mask|f = 0b11 == 0b11 (一致，+1)
#   「baa」 -> f=0b11，mask|f = 0b11 == 0b11 (一致，+1)
#
# 【复杂度分析】
# 时间复杂度：O(m)，遍历所有字符构造位掩码。
# 空间复杂度：O(1)，仅使用常数个整型变量。
# ============================================================================

class Solution:
    def countConsistentStrings(self, allowed: str, words: list[str]) -> int:
        def f(w):
            # 将字符串转为 26 位字符集合掩码
            return reduce(or_, (1 << (ord(c) - ord('a')) for c in w))

        mask = f(allowed)
        # 统计掩码被 allowed 掩码完全包含的单词数
        return sum((mask | f(w)) == mask for w in words)
