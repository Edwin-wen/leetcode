# ============================================================================
# 211. 添加与搜索单词 - 数据结构设计 - 方法一：前缀树 + DFS 通配搜索
#
# 【题目描述】
# 请你设计一个数据结构，支持 添加新单词 和 查找字符串是否与任何先前添加的字符串匹配 。
#
# 实现词典类 WordDictionary ：
#
# - WordDictionary() 初始化词典对象
#
# - void addWord(word) 将 word 添加到数据结构中，之后可以对它进行匹配
#
# - bool search(word) 如果数据结构中存在字符串与 word 匹配，则返回 true ；否则，返回 false 。word 中可能包含一些 '.' ，每个 . 都可以表示任何一个字母。
#
# 示例：
#
# 输入：
# ["WordDictionary","addWord","addWord","addWord","search","search","search","search"]
# [[],["bad"],["dad"],["mad"],["pad"],["bad"],[".ad"],["b.."]]
# 输出：
# [null,null,null,null,false,true,true,true]
#
# 解释：
# WordDictionary wordDictionary = new WordDictionary();
# wordDictionary.addWord("bad");
# wordDictionary.addWord("dad");
# wordDictionary.addWord("mad");
# wordDictionary.search("pad"); // 返回 False
# wordDictionary.search("bad"); // 返回 True
# wordDictionary.search(".ad"); // 返回 True
# wordDictionary.search("b.."); // 返回 True
#
# 提示：
#
# - 1 <= word.length <= 25
#
# - addWord 中的 word 由小写英文字母组成
#
# - search 中的 word 由 '.' 或小写英文字母组成
#
# - 最多调用 10^4 次 addWord 和 search
#
# 【算法思路】
# 使用 26 叉前缀树存储所有添加的单词，每个节点记录 26 个字母子节点以及是否为词尾的标记 isEnd。
# addWord(word)：按普通前缀树规则逐字符插入，并在末尾置位词尾标记。
# search(word)：递归 DFS 从根匹配模式串；若当前字符为普通字母则沿固定子节点前进，若为通配符「.」则枚举当前节点所有非空子节点分支，只要有一条分支到达字符串末尾且为词尾即返回 true。
#
# 【图示推演】
# 已插入 「bad」、「dad」、「mad」，搜索 「.ad」：
#   root --(.)--> 尝试所有非空子边 {b, d, m}
#     选 b -> 节点「b」 --(a)--> 「ba」 --(d)--> 「bad」(isEnd=T) => 命中，立即返回 true
#   若搜索 「pad」，首字符 p 在 root 下为空分支 => 直接返回 false
#
# 【复杂度分析】
# 时间复杂度：addWord 为 O(L)；search 最坏为 O(|Σ|^L)，无通配符时为 O(L)，其中 L 为单词长度，|Σ| = 26。
# 空间复杂度：O(T · |Σ|)，T 为前缀树节点总数，递归栈深度不超过 O(L)。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False


class WordDictionary:
    def __init__(self):
        self.trie = Trie()

    def addWord(self, word: str) -> None:
        node = self.trie
        for c in word:
            idx = ord(c) - ord('a')
            # 沿路径创建缺失的 Trie 节点
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.is_end = True

    def search(self, word: str) -> bool:
        def search(word, node):
            for i in range(len(word)):
                c = word[i]
                idx = ord(c) - ord('a')
                # 普通字母缺失对应分支则匹配失败
                if c != '.' and node.children[idx] is None:
                    return False
                # 通配符「.」枚举当前节点的所有非空子节点递归匹配后缀
                if c == '.':
                    for child in node.children:
                        if child is not None and search(word[i + 1 :], child):
                            return True
                    return False
                node = node.children[idx]
            # 匹配完所有字符后检查词尾标记
            return node.is_end

        return search(word, self.trie)


# Your WordDictionary object will be instantiated and called as such:
# obj = WordDictionary()
# obj.addWord(word)
# param_2 = obj.search(word)
