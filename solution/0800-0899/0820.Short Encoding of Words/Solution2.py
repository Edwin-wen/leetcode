# ============================================================================
# 820. 单词的压缩编码 - 方法二：前缀树（按长度降序边插边算）
# 【算法思路】
# 先将所有单词按长度从大到小排序，确保更长的单词一定先于它的任何真后缀被插入倒序字典树中。
# 每次将单词倒序插入字典树时，判断是否新建了节点：若整条路径的所有节点均已存在，说明当前单词是某个已插入更长单词的后缀，贡献为 0；否则说明它未被覆盖，需新增长度 len(w) + 1。
# 该方法在插入阶段直接累加答案，无需二次 DFS 遍历。
# 【图示推演】
# 示例：words = [「me」, 「time」, 「bell」] -> 按长度降序: [「time」, 「bell」, 「me」]
#   1. 倒序插「emit」: 新建节点 -> 贡献 4 + 1 = 5
#   2. 倒序插「lleb」: 新建节点 -> 贡献 4 + 1 = 5
#   3. 倒序插「em」  : 路径已全存在(pref=true) -> 贡献 0
#   累计总长度 = 5 + 5 + 0 = 10
# 【复杂度分析】
# 时间复杂度：O(n log n + sum(len(w)))，排序耗时 O(n log n)，建树耗时 O(sum(len(w)))。
# 空间复杂度：O(sum(len(w)) * 26)，用于存储字典树节点。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26

    def insert(self, w):
        node = self
        pref = True
        for c in w:
            idx = ord(c) - ord("a")
            # 遇到空指针时创建新节点并将 pref 置为 False
            if node.children[idx] is None:
                node.children[idx] = Trie()
                pref = False
            node = node.children[idx]
        # 若整条逆序路径已存在则无需额外编码，否则加上长度与 # 号
        return 0 if pref else len(w) + 1


class Solution:
    def minimumLengthEncoding(self, words: list[str]) -> int:
        # 按长度由长到短排序后逐个倒序插入字典树
        words.sort(key=lambda x: -len(x))
        trie = Trie()
        return sum(trie.insert(w[::-1]) for w in words)
