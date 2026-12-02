# ============================================================================
# 648. 单词替换 - 方法一：前缀树（Trie）
#
# 【算法思路】
# 为了快速为每个衍生词匹配词典中最短的词根前缀，将 dictionary 中的全部词根插入一棵 26 叉前缀树 Trie 中，并在每个词根的结尾节点标记 isEnd = true。
# 随后将句子 sentence 按空格拆分为若干单词，对每个单词 w 从前缀树根节点出发逐字符向下匹配：
# 1) 若中途某字符对应的子节点为空，说明不存在任何词根前缀，直接返回原词 w；
# 2) 若走到某节点时发现 isEnd == true，由于是按前缀长度由短到长推进，当前遇到的必然是最短词根，立即截断并返回该前缀。
# 3) 若整个单词遍历完均未遇到 isEnd，返回原词 w。
#
# 【图示推演】
# 示例：dictionary = [「cat」, 「bat」, 「rat」], sentence = 「the cattle was rattled by the battery」
# Trie 树分支：root -c-> a -> t(end), root -b-> a -> t(end), root -r-> a -> t(end)
# 检索 「cattle」: c -> a -> t(end=true) 立即命中，替换为 「cat」
# 检索 「the」   : t 子节点不存在，直接保留原词 「the」
# 最终拼接得到：「the cat was rat by the bat」
#
# 【复杂度分析】
# - 时间复杂度：O(D + S)，其中 D 为词典中所有词根的总长度，S 为句子长度；建树与检索均只需线性扫描字符。
# - 空间复杂度：O(D + S)，前缀树最多包含 O(D) 个节点，拆分与拼接句子消耗 O(S) 空间。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    # 将词根插入字典树并在尾节点设置结束标志
    def insert(self, w: str) -> None:
        node = self
        for c in w:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.is_end = True

    # 逐字符查询单词，最先遇到 is_end 即为最短词根
    def search(self, w: str) -> str:
        node = self
        for i, c in enumerate(w, 1):
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                return w
            node = node.children[idx]
            # 命中词根结束标记时立即截取并返回前缀
            if node.is_end:
                return w[:i]
        return w


class Solution:
    def replaceWords(self, dictionary: list[str], sentence: str) -> str:
        trie = Trie()
        for w in dictionary:
            trie.insert(w)
        # 对句子分词后逐一替换并用空格拼接
        return " ".join(trie.search(w) for w in sentence.split())
