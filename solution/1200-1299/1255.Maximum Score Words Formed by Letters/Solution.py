# ============================================================================
# 1255. 得分最高的单词集合 - 方法一：二进制枚举
#
# 【算法思路】
# 单词数量 n <= 14，总共至多有 2^14 = 16384 个子集，可直接用长度为 n 的二进制掩码 i 枚举所有单词组合。
# 先用数组 cnt[26] 统计字母表 letters 中各字母的可用存量。对每个掩码 i，统计被选中单词（i >> j & 1 == 1）所需的各字母总数 cur[26]。
# 若对全部 26 个字母都满足 cur[c] <= cnt[c]，说明该单词子集可由 letters 拼出，累加其总得分并更新最大值 ans。
#
# 【图示推演】
# words = [「dog」, 「cat」, 「dad」, 「good」], letters = {a:2, c:1, d:3, g:1, o:2}
# 掩码 i=1100 (选 「dad」 + 「good」): 需 {a:1, d:3, g:1, o:2} <= cnt (合法)
# 得分: 1*1 + 3*5 + 1*3 + 2*2 = 23 -> 更新 ans = 23
#
# 【复杂度分析】
# 时间复杂度：O(2^n * (n * M + C))，其中 n 为单词数，M 为单词最大长度，C = 26。
# 空间复杂度：O(C)，仅需常数大小的字母频次数组。
# ============================================================================

class Solution:
    def maxScoreWords(
        self, words: list[str], letters: list[str], score: list[int]
    ) -> int:
        cnt = Counter(letters)
        n = len(words)
        ans = 0
        for i in range(1 << n):
            # 用二进制掩码 i 枚举单词子集并统计所需字母频次
            cur = Counter(''.join([words[j] for j in range(n) if i >> j & 1]))
            # 若所需字母均不超过 letters 存量，计算总得分并更新最大值
            if all(v <= cnt[c] for c, v in cur.items()):
                t = sum(v * score[ord(c) - ord('a')] for c, v in cur.items())
                ans = max(ans, t)
        return ans
