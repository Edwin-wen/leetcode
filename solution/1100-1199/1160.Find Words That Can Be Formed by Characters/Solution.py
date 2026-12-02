# ============================================================================
# 1160. 拼写单词 - 方法一：计数
# 【算法思路】
# 一个单词能由 chars 拼出，当且仅当该单词中每种字母的出现次数都不超过其在 chars 中的出现次数。
# 先统计 chars 的 26 字母频次 cnt，再逐个遍历 words 中的单词并统计其字母频次 wc，若任一字母超限则跳过，否则将单词长度累加到答案。
# 【图示推演】
# 以 words = [「cat」, 「bt」, 「hat」], chars = 「atach」为例：
#   chars 频次: a:2, c:1, h:1, t:1
#   「cat」 -> a:1≤2, c:1≤1, t:1≤1 ✓ -> ans += 3
#   「bt」  -> b:1 > 0 ✗
#   「hat」 -> h:1≤1, a:1≤2, t:1≤1 ✓ -> ans += 3，总计 6。
# 【复杂度分析】
# 时间复杂度：O(L)，L 为所有字符串总长度；空间复杂度：O(C)，字符集大小 C = 26。
# ============================================================================

class Solution:
    def countCharacters(self, words: list[str], chars: str) -> int:
        # 统计 chars 中每个字母的频次
        cnt = Counter(chars)
        ans = 0
        for w in words:
            wc = Counter(w)
            # 检查单词中每种字母的频次是否均不超过 chars 中的频次
            if all(cnt[c] >= v for c, v in wc.items()):
                ans += len(w)
        return ans
