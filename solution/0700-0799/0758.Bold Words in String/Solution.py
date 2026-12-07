# ============================================================================
# 758. 字符串中的加粗单词 - 方法一：前缀树 + 区间合并
# 【题目描述】
# 给定一个关键词集合 words 和一个字符串 s，将所有 s 中出现的关键词 words[i] 加粗。所有在标签 <b> 和 <b> 中的字母都会加粗。
#
# 加粗后返回 s 。返回的字符串需要使用尽可能少的标签，当然标签应形成有效的组合。
#
# 示例 1:
#
# 输入: words = ["ab","bc"], s = "aabcd"
# 输出: "a<b>abc</b>d"
# 解释: 注意返回 "a<b>a<b>b</b>c</b>d" 会使用更多的标签，因此是错误的。
#
# 示例 2:
#
# 输入: words = ["ab","cb"], s = "aabcd"
# 输出: "a<b>ab</b>cd"
#
# 提示:
#
# - 1 <= s.length <= 500
#
# - 0 <= words.length <= 50
#
# - 1 <= words[i].length <= 10
#
# - s 和 words[i] 由小写英文字母组成
#
# 注：此题与「616 - 给字符串添加加粗标签」相同 - https://leetcode.cn/problems/add-bold-tag-in-string/
#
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
