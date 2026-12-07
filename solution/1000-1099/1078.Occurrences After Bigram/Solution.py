# ============================================================================
# 1078. Bigram 分词 - 方法一：字符串分割 + 线性遍历
# 【题目描述】
# 给出第一个词 first 和第二个词 second，考虑在某些文本 text 中可能以 "first second third" 形式出现的情况，其中 second 紧随 first 出现，third 紧随 second 出现。
#
# 对于每种这样的情况，将第三个词 "third" 添加到答案中，并返回答案。
#
# 示例 1：
#
# 输入：text = "alice is a good girl she is a good student", first = "a", second = "good"
# 输出：["girl","student"]
#
# 示例 2：
#
# 输入：text = "we will we will rock you", first = "we", second = "will"
# 输出：["we","rock"]
#
# 提示：
#
# - 1 <= text.length <= 1000
#
# - text 由小写英文字母和空格组成
#
# - text 中的所有单词之间都由 单个空格字符 分隔
#
# - 1 <= first.length, second.length <= 10
#
# - first 和 second 由小写英文字母组成
#
# - text 不包含任何前缀或尾随空格。
#
# 【算法思路】
# 将文本 text 按空格分割为单词数组 words。
# 从左到右枚举下标 i ∈ [0, n - 3]，若 words[i] == first 且 words[i + 1] == second，则将紧随其后的 words[i + 2] 加入答案列表。
# 【图示推演】
# 以 text = 「we will we will rock you」, first = 「we」, second = 「will」 为例：
#   words = [「we」, 「will」, 「we」, 「will」, 「rock」, 「you」]
#   i=0: (we, will) 匹配 -> 收集 words[2] = 「we」
#   i=2: (we, will) 匹配 -> 收集 words[4] = 「rock」
# 最终返回 [「we」, 「rock」]
# 【复杂度分析】
# 时间复杂度：O(L)，L 为文本长度，分词与线性遍历各一遍；空间复杂度：O(L)，存储分词结果。
# ============================================================================

class Solution:
    def findOcurrences(self, text: str, first: str, second: str) -> list[str]:
        # 按空白字符将文本切分为单词列表
        words = text.split()
        ans = []
        for i in range(len(words) - 2):
            # 取连续三个单词 (a, b, c)，前两词匹配时收集第三个词 c
            a, b, c = words[i : i + 3]
            if a == first and b == second:
                ans.append(c)
        return ans
