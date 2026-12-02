# ============================================================================
# 737. 句子相似性 II - 方法一：并查集
#
# 【算法思路】
# 由于这里的词间相似关系具有传递性，所有直接或间接相似的单词会构成图上的若干连通分量。
# 先检查两句单词数是否相等，不等直接返回 false。
# 遍历 similarPairs，为出现过的每个单词分配连续编号并写入哈希表 words，同时在并查集中合并每对相似单词。
# 再逐位比对 sentence1[i] 与 sentence2[i]：若完全相同则跳过；否则两词都必须在 words 中出现过且在并查集中属于同一连通分量（find 根相同）。
#
# 【图示推演】
# similarPairs = [[「great」,「good」], [「fine」,「good」], [「drama」,「acting」], [「skills」,「talent」]]
# 并查集连通分量:
#   {「great」, 「good」, 「fine」}  (根相同)
#   {「drama」, 「acting」}         (根相同)
#   {「skills」, 「talent」}        (根相同)
# 逐词比对 sentence1=「great acting skills」 与 sentence2=「fine drama talent」 -> 均同源 -> true
#
# 【复杂度分析】
# 时间复杂度 O(n * alpha(n) + m)，空间复杂度 O(n)，其中 n 为相似单词对数量，m 为句子单词数。
# ============================================================================

class Solution:
    def areSentencesSimilarTwo(
        self, sentence1: list[str], sentence2: list[str], similarPairs: list[list[str]]
    ) -> bool:
        # 单词数量不一致时无法匹配，直接返回 False
        if len(sentence1) != len(sentence2):
            return False
        n = len(similarPairs)
        p = list(range(n << 1))

        def find(x):
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        words = {}
        idx = 0
        for a, b in similarPairs:
            if a not in words:
                words[a] = idx
                idx += 1
            if b not in words:
                words[b] = idx
                idx += 1
            # 动态为单词编码并在并查集中合并相似单词对
            p[find(words[a])] = find(words[b])

        for i in range(len(sentence1)):
            if sentence1[i] == sentence2[i]:
                continue
            # 词不相等时检查两词是否都在词表中且并查集根节点相同
            if (
                sentence1[i] not in words
                or sentence2[i] not in words
                or find(words[sentence1[i]]) != find(words[sentence2[i]])
            ):
                return False
        return True
