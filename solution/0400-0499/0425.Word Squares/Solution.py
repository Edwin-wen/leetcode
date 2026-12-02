# ============================================================================
# 425. 单词方块 - 方法一：前缀树 + DFS 回溯
#
# 【算法思路】
# 在长度为 L 的单词方块中，第 idx 行单词的前 idx 个字符，必须与已选前 idx 行单词各自的第 idx 列字符完全一致。
# 先将所有单词插入前缀树（Trie），并在每个前缀树节点记录经过该节点的所有单词下标列表 v，从而 O(idx) 查出全部候选单词。
# 枚举首行单词后进行 DFS：每次根据当前已选行 t 的第 idx = t.length 列拼接出目标前缀 pref，从 Trie 中取出所有匹配下标并回溯填充下一行，当 t.length == L 时收集解。
#
# 【图示推演】
# 以 words = [「ball」, 「area」, 「lead」, 「lady」] 为例（L = 4）：
#   已选第 0 行: t = [「ball」]
#   第 1 行前缀为第 0 行第 1 列 -> pref = 「a」 -> Trie 查出「area」
#   已选前 2 行: t = [「ball」, 「area」]
#   第 2 行前缀为各行第 2 列 -> pref = 「l」+「e」=「le」 -> Trie 查出「lead」
#   第 3 行前缀为各行第 3 列 -> pref = 「l」+「a」+「d」=「lad」 -> Trie 查出「lady」-> 收解
#
# 【复杂度分析】
# 时间复杂度：构建 Trie 为 O(N * L)，DFS 最坏情况受前缀剪枝约束，远小于 O(N^L * L)，其中 N <= 1000、L <= 4。
# 空间复杂度：O(N * L^2)，Trie 节点及每个节点保存的候选下标列表。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.v = []

    def insert(self, w, i):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
            # 在路径上的每个前缀树节点记录单词索引 i
            node.v.append(i)

    def search(self, w):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                return []
            node = node.children[idx]
        return node.v


class Solution:
    def wordSquares(self, words: list[str]) -> list[list[str]]:
        def dfs(t):
            # 当已选单词个数等于单词长度时收集一组完整单词方块
            if len(t) == len(words[0]):
                ans.append(t[:])
                return
            idx = len(t)
            # 取已选各行在第 idx 列的字母拼出第 idx 行的前缀约束
            pref = [v[idx] for v in t]
            indexes = trie.search(''.join(pref))
            # 查询 Trie 匹配该前缀的所有候选词并递归回溯
            for i in indexes:
                t.append(words[i])
                dfs(t)
                t.pop()

        trie = Trie()
        ans = []
        for i, w in enumerate(words):
            trie.insert(w, i)
        for w in words:
            dfs([w])
        return ans
