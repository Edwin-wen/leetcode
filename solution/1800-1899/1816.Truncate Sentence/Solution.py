# ============================================================================
# 1816. 截断句子 - 方法一：字符串分割
#
# 【题目描述】
# 句子 是一个单词列表，列表中的单词之间用单个空格隔开，且不存在前导或尾随空格。每个单词仅由大小写英文字母组成（不含标点符号）。
#
# - 例如，"Hello World"、"HELLO" 和 "hello world hello world" 都是句子。
#
# 给你一个句子 s 和一个整数 k ，请你将 s 截断 ，使截断后的句子仅含 前 k 个单词。返回 截断 s 后得到的句子。
#
# 示例 1：
#
# 输入：s = "Hello how are you Contestant", k = 4
# 输出："Hello how are you"
# 解释：
# s 中的单词为 ["Hello", "how" "are", "you", "Contestant"]
# 前 4 个单词为 ["Hello", "how", "are", "you"]
# 因此，应当返回 "Hello how are you"
#
# 示例 2：
#
# 输入：s = "What is the solution to this problem", k = 4
# 输出："What is the solution"
# 解释：
# s 中的单词为 ["What", "is" "the", "solution", "to", "this", "problem"]
# 前 4 个单词为 ["What", "is", "the", "solution"]
# 因此，应当返回 "What is the solution"
#
# 示例 3：
#
# 输入：s = "chopper is not a tanuki", k = 5
# 输出："chopper is not a tanuki"
#
# 提示：
#
# - 1 <= s.length <= 500
#
# - k 的取值范围是 [1, s 中单词的数目]
#
# - s 仅由大小写英文字母和空格组成
#
# - s 中的单词之间由单个空格隔开
#
# - 不存在前导或尾随空格
#
# 【算法思路】
# 句子中的单词由单个空格分隔且不含首尾空格，可以直接利用字符串分割将其拆分为单词列表。
# 随后截取列表的前 k 个单词，再以单个空格重新拼接即可得到截断后的句子。
#
# 【图示推演】
# 示例: s = 「Hello how are you Contestant」, k = 4
#   split() -> [「Hello」, 「how」, 「are」, 「you」, 「Contestant」]
#   [:4]    -> [「Hello」, 「how」, 「are」, 「you」]
#   join()  -> 「Hello how are you」。
#
# 【复杂度分析】
# 时间复杂度：O(n)，分割与拼接均线性扫描字符串。
# 空间复杂度：O(n)，存储分割后的单词列表。
# ============================================================================

class Solution:
    def truncateSentence(self, s: str, k: int) -> str:
        # 按空格分词后取前 k 个单词重新用空格拼接
        return ' '.join(s.split()[:k])
