# ============================================================================
# 1804. 实现 Trie （前缀树） II - 方法一：数组实现前缀树
#
# 【题目描述】
# 前缀树（trie ，发音为 "try"）是一个树状的数据结构，用于高效地存储和检索一系列字符串的前缀。前缀树有许多应用，如自动补全和拼写检查。
#
# 实现前缀树 Trie 类：
#
# - Trie() 初始化前缀树对象。
#
# - void insert(String word) 将字符串 word 插入前缀树中。
#
# - int countWordsEqualTo(String word) 返回前缀树中字符串 word 的实例个数。
#
# - int countWordsStartingWith(String prefix) 返回前缀树中以 prefix 为前缀的字符串个数。
#
# - void erase(String word) 从前缀树中移除字符串 word 。
#
# 示例 1:
#
# 输入
# ["Trie", "insert", "insert", "countWordsEqualTo", "countWordsStartingWith", "erase", "countWordsEqualTo", "countWordsStartingWith", "erase", "countWordsStartingWith"]
# [[], ["apple"], ["apple"], ["apple"], ["app"], ["apple"], ["apple"], ["app"], ["apple"], ["app"]]
# 输出
# [null, null, null, 2, 2, null, 1, 1, null, 0]
#
# 解释
# Trie trie = new Trie();
# trie.insert("apple"); // 插入 "apple"。
# trie.insert("apple"); // 插入另一个 "apple"。
# trie.countWordsEqualTo("apple"); // 有两个 "apple" 实例，所以返回 2。
# trie.countWordsStartingWith("app"); // "app" 是 "apple" 的前缀，所以返回 2。
# trie.erase("apple"); // 移除一个 "apple"。
# trie.countWordsEqualTo("apple"); // 现在只有一个 "apple" 实例，所以返回 1。
# trie.countWordsStartingWith("app"); // 返回 1
# trie.erase("apple"); // 移除 "apple"。现在前缀树是空的。
# trie.countWordsStartingWith("app"); // 返回 0
#
# 提示：
#
# - 1 <= word.length, prefix.length <= 2000
#
# - word 和 prefix 只包含小写英文字母。
#
# - insert、 countWordsEqualTo、 countWordsStartingWith 和 erase 总共调用最多 3 * 10^4 次。
#
# - 保证每次调用 erase 时，字符串 word 总是存在于前缀树中。
#
# 【算法思路】
# 在标准 26 叉前缀树节点中额外维护两个整型计数器：v 记录以该节点结尾的单词数量，pv 记录以该节点为前缀的单词数量。
# insert 沿单词路径创建缺失节点并递增沿途 pv，终点递增 v；
# countWordsEqualTo 与 countWordsStartingWith 复用 search 定位到目标节点，分别返回 v 与 pv；
# erase 沿路径递减沿途 pv，终点递减 v。
#
# 【图示推演】
# insert(「apple」) x2 -> 路径 a->p->p->l->e 各节点 pv=2, 终点 e 的 v=2
# countWordsStartingWith(「app」) -> 节点 p 的 pv=2
# erase(「apple」) -> 路径各节点 pv 减为 1, 终点 e 的 v 减为 1
# countWordsEqualTo(「apple」) -> 返回 1。
#
# 【复杂度分析】
# 时间复杂度：单次插入、查询、删除操作均为 O(L)，L 为字符串长度。
# 空间复杂度：O(T * C)，其中 T 为总节点数，字符集大小 C = 26。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.v = self.pv = 0

    def insert(self, word: str) -> None:
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
            # 沿途递增前缀经过计数 pv
            node.pv += 1
        # 在单词末尾节点递增完整单词计数 v
        node.v += 1

    def countWordsEqualTo(self, word: str) -> int:
        node = self.search(word)
        return 0 if node is None else node.v

    def countWordsStartingWith(self, prefix: str) -> int:
        node = self.search(prefix)
        return 0 if node is None else node.pv

    def erase(self, word: str) -> None:
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            node = node.children[idx]
            # 删除单词时沿途递减 pv 并在末尾递减 v
            node.pv -= 1
        node.v -= 1

    def search(self, word):
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                return None
            node = node.children[idx]
        return node


# Your Trie object will be instantiated and called as such:
# obj = Trie()
# obj.insert(word)
# param_2 = obj.countWordsEqualTo(word)
# param_3 = obj.countWordsStartingWith(prefix)
# obj.erase(word)
