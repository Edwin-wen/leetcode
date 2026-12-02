# ============================================================================
# 758. 字符串中的加粗单词 - 方法一：前缀树 + 区间合并
# 【算法思路】
# 首先将关键词列表 words 中的所有单词插入前缀树（Trie）。随后枚举字符串 s 的每个起始下标 i，沿前缀树向后匹配，每当到达单词结尾节点 isEnd 时，记录一个待加粗的闭区间 [i, j]。
# 由于生成的区间天然按左端点 i 升序排列，一次线性扫描即可合并所有重叠或相邻（ed + 1 >= a）的区间。最后按合并后的不相交区间列表重建字符串，在每个区间前后包裹 「<b>」 和 「</b>」 标签。
# 【图示推演】
# 以 words = [「ab」, 「bc」], s = 「aabcd」 为例：
#   1. 前缀树匹配得到区间：[1, 2] (「ab」), [2, 3] (「bc」)
#   2. 区间合并：2 + 1 >= 2，合并为 [1, 3]
#   3. 重建字符串：「a」 + 「<b>」 + 「abc」 + 「</b>」 + 「d」 = 「a<b>abc</b>d」。
# 【复杂度分析】
# 时间复杂度：O(L + n * maxLen)，其中 L 为 words 总字符数，n 为 s 长度，maxLen 为最长关键词长度。
# 空间复杂度：O(L + n * maxLen)，用于存储前缀树节点与匹配出的区间列表。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 128
        self.is_end = False

    def insert(self, word):
        node = self
        for c in word:
            idx = ord(c)
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.is_end = True


class Solution:
    def boldWords(self, words: list[str], s: str) -> str:
        trie = Trie()
        # 将关键词列表逐个插入前缀树
        for w in words:
            trie.insert(w)
        n = len(s)
        pairs = []
        for i in range(n):
            node = trie
            for j in range(i, n):
                idx = ord(s[j])
                if node.children[idx] is None:
                    break
                node = node.children[idx]
                # 沿前缀树扫描到词尾时记录匹配区间 [i, j]
                if node.is_end:
                    pairs.append([i, j])
        if not pairs:
            return s
        st, ed = pairs[0]
        t = []
        for a, b in pairs[1:]:
            # 合并所有重叠及紧邻的区间（ed + 1 >= a）
            if ed + 1 < a:
                t.append([st, ed])
                st, ed = a, b
            else:
                ed = max(ed, b)
        t.append([st, ed])

        ans = []
        i = j = 0
        while i < n:
            if j == len(t):
                ans.append(s[i:])
                break
            st, ed = t[j]
            if i < st:
                ans.append(s[i:st])
            # 在合并后的区间两端包裹 <b> 与 </b> 标签
            ans.append('<b>')
            ans.append(s[st : ed + 1])
            ans.append('</b>')
            j += 1
            i = ed + 1

        return ''.join(ans)
