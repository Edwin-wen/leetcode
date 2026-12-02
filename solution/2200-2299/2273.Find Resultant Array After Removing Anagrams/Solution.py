# ============================================================================
# 2273. 移除字母异位词后的结果数组 - 方法一：模拟
#
# 【算法思路】
# 连续互为字母异位词的一组单词，最终只会保留该组中的第一个单词。
# 先将 words[0] 加入结果数组，随后从 i = 1 开始顺序遍历：只要 words[i] 与前一个单词 words[i - 1] 不是字母异位词，就将 words[i] 加入答案。
# 辅助函数 check(s, t) 通过比较长度及 26 个字母的频次差来判断 s 与 t 是否不为字母异位词。
#
# 【图示推演】
# 以 words = [「abba」, 「baba」, 「bbaa」, 「cd」, 「cd」] 为例：
#   初始化 ans = [「abba」]
#   i=1: 「abba」 与 「baba」 是异位词 -> 跳过
#   i=2: 「baba」 与 「bbaa」 是异位词 -> 跳过
#   i=3: 「bbaa」 与 「cd」 不是异位词 -> 加入 「cd」, ans = [「abba」, 「cd」]
#   i=4: 「cd」 与 「cd」 是异位词 -> 跳过，最终返回 [「abba」, 「cd」]
#
# 【复杂度分析】
# 时间复杂度：O(L)，其中 L 为数组 words 中所有字符串的总长度。
# 空间复杂度：O(|Sigma|)，仅需长度为 26 的计数数组（不计返回值空间）。
# ============================================================================

class Solution:
    def removeAnagrams(self, words: list[str]) -> list[str]:
        def check(s: str, t: str) -> bool:
            if len(s) != len(t):
                return True
            cnt = Counter(s)
            for c in t:
                cnt[c] -= 1
                # 若 t 中某字符频次超过 s，说明两者不是字母异位词
                if cnt[c] < 0:
                    return True
            return False

        # 保留首词以及所有与前一个词不互为异位词的单词
        return [words[0]] + [t for s, t in pairwise(words) if check(s, t)]
