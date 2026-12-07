# ============================================================================
# 745. 前缀和后缀搜索 - 方法二：双字典树 + 逆序双指针
#
# 【题目描述】
# 设计一个包含一些单词的特殊词典，并能够通过前缀和后缀来检索单词。
#
# 实现 WordFilter 类：
#
# - WordFilter(string[] words) 使用词典中的单词 words 初始化对象。
#
# - f(string pref, string suff) 返回词典中具有前缀 pref 和后缀 suff 的单词的下标。如果存在不止一个满足要求的下标，返回其中 最大的下标 。如果不存在这样的单词，返回 -1 。
#
# 示例：
#
# 输入
# ["WordFilter", "f"]
# [[["apple"]], ["a", "e"]]
# 输出
# [null, 0]
# 解释
# WordFilter wordFilter = new WordFilter(["apple"]);
# wordFilter.f("a", "e"); // 返回 0 ，因为下标为 0 的单词：前缀 prefix = "a" 且 后缀 suffix = "e" 。
#
# 提示：
#
# - 1 <= words.length <= 10^4
#
# - 1 <= words[i].length <= 7
#
# - 1 <= pref.length, suff.length <= 7
#
# - words[i]、pref 和 suff 仅由小写英文字母组成
#
# - 最多对函数 f 执行 10^4 次调用
#
# 【算法思路】
# 构建两棵字典树：前缀树 p 插入原单词，后缀树 s 插入反转后的单词；在经过的每个节点上按顺序追加当前单词下标 i。
# 由于 words 按下标 0, 1, ..., N - 1 顺序插入，每个节点保存的 indexes 列表天然严格递增。
# 查询 f(pref, suff) 时，先在 p 中查出 pref 对应的下标列表 a，在 s 中查出 reverse(suff) 对应的下标列表 b，再从两个有序列表末尾出发用双指针寻找最大的公共下标。
#
# 【图示推演】
# words = [「apple」, 「able」, 「ape」] (下标 0, 1, 2)
# p(「a」) -> [0, 1, 2];  s(reverse(「e」)) -> [0, 1, 2]
# 若查 pref=「ap」, suff=「e」: a = [0, 2], b = [0, 1, 2]
# 双指针从尾向前: i=1 (a[1]=2), j=2 (b[2]=2) -> 相等命中，立即返回最大公共下标 2
#
# 【复杂度分析】
# 时间复杂度：初始化 O(N * L)，单次查询 O(L + N)；空间复杂度 O(N * L)，其中 N 为单词数，L 为最大词长。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.indexes = []

    def insert(self, word, i):
        node = self
        for c in word:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
            # 把经过该前缀节点的单词下标追加到递增列表中
            node.indexes.append(i)

    def search(self, pref):
        node = self
        for c in pref:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                return []
            node = node.children[idx]
        return node.indexes


class WordFilter:
    def __init__(self, words: list[str]):
        self.p = Trie()
        self.s = Trie()
        for i, w in enumerate(words):
            # 分别向正序前缀树和反转后缀树录入所有单词
            self.p.insert(w, i)
            self.s.insert(w[::-1], i)

    def f(self, pref: str, suff: str) -> int:
        a = self.p.search(pref)
        b = self.s.search(suff[::-1])
        if not a or not b:
            return -1
        i, j = len(a) - 1, len(b) - 1
        # 从尾部双指针归并查找两个有序列表中最大的共同下标
        while ~i and ~j:
            if a[i] == b[j]:
                return a[i]
            if a[i] > b[j]:
                i -= 1
            else:
                j -= 1
        return -1


# Your WordFilter object will be instantiated and called as such:
# obj = WordFilter(words)
# param_1 = obj.f(pref,suff)
