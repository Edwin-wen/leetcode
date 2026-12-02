# ============================================================================
# 1754. 构造字典序最大的合并字符串 - 方法一：贪心 + 双指针
#
# 【算法思路】
# 每次只能取两个字符串之一的首字符，为使最终合并结果字典序最大，不能只比较当前首字符。
# 当首字符相同时，需要比较剩余后缀 word1[i:] 与 word2[j:] 的字典序，贪心选取字典序更大的那一侧首字符。
# 当其中一个字符串耗尽后，将另一侧剩余后缀直接拼接到结果末尾即可。
#
# 【图示推演】
# 以 word1 = 「cabaa」, word2 = 「bcaaa」 为例：
#   i=0 「cabaa」 > j=0 「bcaaa」 -> 取 'c', merge=「c」
#   i=1 「abaa」  < j=0 「bcaaa」 -> 取 'b', merge=「cb」
#   i=1 「abaa」  < j=1 「caaa」  -> 取 'c', merge=「cbc」
#   i=1 「abaa」  > j=2 「aaa」   -> 取 'a', merge=「cbca」
#   后续依次取 'b','a','a','a','a','a' -> 最终 「cbcabaaaaa」
#
# 【复杂度分析】
# 时间复杂度：O((m + n)^2)，每次比较后缀最坏耗时 O(m + n)。
# 空间复杂度：O(m + n)，用于存储结果及比较时的子串切片（原地比较时为 O(1) 额外空间）。
# ============================================================================

class Solution:
    def largestMerge(self, word1: str, word2: str) -> str:
        i = j = 0
        ans = []
        while i < len(word1) and j < len(word2):
            # 比较剩余后缀 word1[i:] 与 word2[j:] 的字典序
            if word1[i:] > word2[j:]:
                # 贪心选取 word1[i] 加入结果并右移指针 i
                ans.append(word1[i])
                i += 1
            else:
                ans.append(word2[j])
                j += 1
        # 将两串剩余未处理的后缀拼接到答案列表
        ans.append(word1[i:])
        ans.append(word2[j:])
        return "".join(ans)
