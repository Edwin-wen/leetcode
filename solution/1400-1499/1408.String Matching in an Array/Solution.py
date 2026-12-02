# ============================================================================
# 1408. 数组中的字符串匹配 - 方法一：暴力枚举
# 【算法思路】
# 由于 words 长度不超过 100 且单个单词长度不超过 30，直接双重循环枚举所有有序对 (i, j)（i != j）。
# 判断 words[i] 是否为 words[j] 的子串；一旦命中即加入答案并跳出内层循环，避免重复添加。
# 【图示推演】
# 以 words = [「mass」, 「as」, 「hero」, 「superhero」] 为例：
# i=0 (「mass」)：不是其余任一词的子串 -> 跳过
# i=1 (「as」)  ：是 「mass」 的子串 -> 加入答案，break
# i=2 (「hero」)：是 「superhero」 的子串 -> 加入答案，break
# 最终返回 [「as」, 「hero」]
# 【复杂度分析】
# 时间复杂度：O(n^2 * L^2)，n 为单词数，L 为最大单词长度；空间复杂度：O(1)（不含返回值）。
# ============================================================================

class Solution:
    def stringMatching(self, words: list[str]) -> list[str]:
        ans = []
        for i, s in enumerate(words):
            # 检查当前单词 s 是否为数组中其他任意单词的子串
            if any(i != j and s in t for j, t in enumerate(words)):
                # 满足条件则加入结果列表
                ans.append(s)
        return ans
