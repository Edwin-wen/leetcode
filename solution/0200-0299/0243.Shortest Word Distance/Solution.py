# ============================================================================
# 243. 最短单词距离 - 方法一：单次遍历双指针
#
# 【算法思路】
# 由于 word1 != word2，任意位置的一对 word1 与 word2 的最近配对一定出现在「最近一次出现的 word1」与「最近一次出现的 word2」之间。
# 使用两个指针 i 和 j 分别记录遍历过程中最近一次遇到 word1 和 word2 的下标（初始为 -1）；每当其中之一更新且两个下标均有效时，用 |i - j| 更新最小距离。
#
# 【图示推演】
# 以 wordsDict = [「practice」, 「makes」, 「perfect」, 「coding」, 「makes」], word1=「makes」, word2=「coding」 为例：
#   k=0 (practice): i=-1, j=-1
#   k=1 (makes):    i=1,  j=-1
#   k=2 (perfect):  i=1,  j=-1
#   k=3 (coding):   i=1,  j=3  => ans = min(inf, |1-3|) = 2
#   k=4 (makes):    i=4,  j=3  => ans = min(2,   |4-3|) = 1
# 最终返回 1
#
# 【复杂度分析】
# 时间复杂度：O(n * L)，其中 n 为数组长度，L 为单词平均长度（字符串比较开销）。
# 空间复杂度：O(1)，仅使用常数个指针与答案变量。
# ============================================================================

class Solution:
    def shortestDistance(self, wordsDict: list[str], word1: str, word2: str) -> int:
        i = j = -1
        ans = inf
        for k, w in enumerate(wordsDict):
            # 遍历并实时记录 word1 与 word2 的最新下标
            if w == word1:
                i = k
            if w == word2:
                j = k
            # 两个位置均有效时取间距最小值
            if i != -1 and j != -1:
                ans = min(ans, abs(i - j))
        return ans
