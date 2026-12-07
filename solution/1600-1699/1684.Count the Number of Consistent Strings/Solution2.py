# ============================================================================
# 1684. 统计一致字符串的数目 - 方法二：位运算
#
# 【题目描述】
# 给你一个由不同字符组成的字符串 allowed 和一个字符串数组 words 。如果一个字符串的每一个字符都在 allowed 中，就称这个字符串是 一致字符串 。
#
# 请你返回 words 数组中 一致字符串 的数目。
#
# 示例 1：
#
# 输入：allowed = "ab", words = ["ad","bd","aaab","baa","badab"]
# 输出：2
# 解释：字符串 "aaab" 和 "baa" 都是一致字符串，因为它们只包含字符 'a' 和 'b' 。
#
# 示例 2：
#
# 输入：allowed = "abc", words = ["a","b","c","ab","ac","bc","abc"]
# 输出：7
# 解释：所有字符串都是一致的。
#
# 示例 3：
#
# 输入：allowed = "cad", words = ["cc","acd","b","ba","bac","bad","ac","d"]
# 输出：4
# 解释：字符串 "cc"，"acd"，"ac" 和 "d" 是一致字符串。
#
# 提示：
#
# - 1
#
# - 1
#
# - 1
#
# - allowed 中的字符 互不相同 。
#
# - words[i] 和 allowed 只包含小写英文字母。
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
