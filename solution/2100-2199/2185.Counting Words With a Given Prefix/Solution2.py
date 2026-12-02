# ============================================================================
# 2185. 统计包含给定前缀的字符串 - 方法二：前缀树
# 【算法思路】
# 构建一棵 26 叉前缀树（Trie），每个节点维护子节点数组 children 和经过该节点的单词计数 cnt。
# 将 words 中所有单词依次插入前缀树，沿路径将每个节点的 cnt 加 1；最后在前缀树中沿 pref 向下查找，若中途节点缺失则返回 0，否则返回终点的 cnt。
# 【图示推演】
# 以 words = [「pay」, 「attention」, 「attend」], pref = 「at」 为例：
# 插入后路径计数：root -> a(cnt=2) -> t(cnt=2) -> t(cnt=2) -> ...
#                root -> p(cnt=1) -> a(cnt=1) -> y(cnt=1)
# 查询 pref = 「at」：root -> a -> t，到达节点 t，返回 cnt = 2
# 【复杂度分析】
# 时间复杂度：O(L + m)，其中 L 为 words 中所有字符串长度之和，m 为 pref 长度。
# 空间复杂度：O(L * |Σ|)，其中 |Σ| = 26。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.cnt = 0

    def insert(self, w):
        node = self
        for c in w:
            i = ord(c) - ord('a')
            # 子节点不存在时新建 Trie 节点
            if node.children[i] is None:
                node.children[i] = Trie()
            node = node.children[i]
            # 沿插入路径递增当前前缀的单词计数
            node.cnt += 1

    def search(self, pref):
        node = self
        for c in pref:
            i = ord(c) - ord('a')
            # 前缀路径缺失时直接返回 0
            if node.children[i] is None:
                return 0
            node = node.children[i]
        return node.cnt


class Solution:
    def prefixCount(self, words: list[str], pref: str) -> int:
        tree = Trie()
        for w in words:
            # 将所有单词插入前缀树并查询 pref 的计数
            tree.insert(w)
        return tree.search(pref)
