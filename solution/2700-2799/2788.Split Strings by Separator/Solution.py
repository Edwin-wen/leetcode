# ============================================================================
# 2788. 按分隔符拆分字符串 - 方法一：模拟
#
# 【算法思路】
# 依次遍历字符串数组 words 中的每个字符串 w，按指定字符 separator 将其拆分为若干子串。
# 过滤掉拆分后产生的空字符串，将所有非空子串按原顺序追加到结果数组中。
#
# 【图示推演】
# words = [「$easy$」, 「$problem$」], separator = '$'
# 处理 「$easy$」    -> 拆分得 [「」, 「easy」, 「」]    -> 过滤空串得 [「easy」]
# 处理 「$problem$」 -> 拆分得 [「」, 「problem」, 「」] -> 过滤空串得 [「problem」]
# 最终结果: [「easy」, 「problem」]
#
# 【复杂度分析】
# 时间复杂度 O(nm)，空间复杂度 O(m)，其中 n 为 words 长度，m 为字符串最大长度（不计返回结果空间）。
# ============================================================================

class Solution:
    def splitWordsBySeparator(self, words: list[str], separator: str) -> list[str]:
        # 遍历每个字符串按分隔符拆分并过滤空串
        return [s for w in words for s in w.split(separator) if s]
