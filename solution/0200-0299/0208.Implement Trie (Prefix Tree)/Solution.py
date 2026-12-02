# ============================================================================
# 208. 实现 Trie (前缀树) - 方法一：26 叉前缀树
#
# 【算法思路】
# 前缀树（字典树）按字符自顶向下逐层共享公共前缀，每个节点维护子节点映射（26 叉数组或哈希表）和单词结尾标记 isEnd。
# insert(word)：从根节点出发逐字符向下走，若对应子节点不存在则新建节点，最后将末尾节点的 isEnd 置为 true。
# searchPrefix(s)：沿字符路径向下查找，中途缺边则返回空；startsWith 只需路径存在即可，search 还要求终点节点 isEnd 为 true。
#
# 【图示推演】
# 依次执行 insert(「apple」)、search(「app」)、startsWith(「app」)：
#   root -a-> o -p-> o -p-> o(isEnd=F) -l-> o -e-> o(isEnd=T)
#   search(「app」)     -> 停在第 3 个 o，isEnd=F => 返回 false
#   startsWith(「app」) -> 停在第 3 个 o，节点存在 => 返回 true
#
# 【复杂度分析】
# 时间复杂度：初始化 O(1)；插入与查询操作均为 O(m)，其中 m 为单词或前缀长度。
# 空间复杂度：O(T · |Σ|)，T 为所有插入字符建出的树节点总数，|Σ| = 26 为字符集大小。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, word: str) -> None:
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            # 不存在对应字母分支时创建新节点
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        # 到达单词末尾，设置 is_end 标志
        node.is_end = True

    def search(self, word: str) -> bool:
        node = self._search_prefix(word)
        # 完整搜索需检验路径存在且终点为词尾
        return node is not None and node.is_end

    def startsWith(self, prefix: str) -> bool:
        node = self._search_prefix(prefix)
        return node is not None

    def _search_prefix(self, prefix: str):
        node = self
        for c in prefix:
            idx = ord(c) - ord('a')
            # 路径中缺失某字符节点，说明前缀不存在
            if node.children[idx] is None:
                return None
            node = node.children[idx]
        return node


# Your Trie object will be instantiated and called as such:
# obj = Trie()
# obj.insert(word)
# param_2 = obj.search(word)
# param_3 = obj.startsWith(prefix)
