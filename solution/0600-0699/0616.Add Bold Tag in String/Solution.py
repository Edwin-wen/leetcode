# ============================================================================
# 616. 给字符串添加加粗标签 - 方法一：前缀树 + 区间合并
#
# 【题目描述】
# 给定字符串 s 和字符串数组 words。
#
# 对于 s 内部的子字符串，若其存在于 words 数组中， 则通过添加闭合的粗体标签 <b> 和 </b> 进行加粗标记。
#
# - 如果两个这样的子字符串重叠，你应该仅使用一对闭合的粗体标签将它们包围起来。
#
# - 如果被粗体标签包围的两个子字符串是连续的，你应该将它们合并。
#
# 返回添加加粗标签后的字符串 s 。
#
# 示例 1：
#
# 输入： s = "abcxyz123", words = ["abc","123"]
# 输出："<b>abc</b>xyz<b>123</b>"
# 解释：两个单词字符串是 s 的子字符串，如下所示: "abcxyz123"。
# 我们在每个子字符串之前添加<b>，在每个子字符串之后添加</b>。
#
# 示例 2：
#
# 输入：s = "aaabbb", words = ["aa","b"]
# 输出："<b>aaabbb</b>"
# 解释：
# "aa"作为子字符串出现了两次: "aaabbb" 和 "aaabbb"。
# "b"作为子字符串出现了三次: "aaabbb"、"aaabbb" 和 "aaabbb"。
# 我们在每个子字符串之前添加<b>，在每个子字符串之后添加</b>: "<b>a<b>a</b>a</b><b>b</b><b>b</b><b>b</b>"。
# 由于前两个<b>重叠，把它们合并得到: "<b>aaa</b><b>b</b><b>b</b><b>b</b>"。
# 由于现在这四个<b>是连续的，把它们合并得到: "<b>aaabbb</b>"。
#
# 提示：
#
# - 1 <= s.length <= 1000
#
# - 0 <= words.length <= 100
#
# - 1 <= words[i].length <= 1000
#
# - s 和 words[i] 由英文字母和数字组成
#
# - words 中的所有值 互不相同
#
# 注：此题与「758 - 字符串中的加粗单词」相同 - https://leetcode.cn/problems/bold-words-in-string
#
# 【算法思路】
# 将 words 中所有单词插入字典树（Trie），然后枚举 s 的每个起始下标 i，沿 Trie 向右匹配找出所有存在的单词结束位置 j，得到所有匹配闭区间 [i, j]。
# 按起始位置自然有序后合并重叠或紧邻（ed + 1 >= a）的区间，最后顺序扫描合并后的区间列表，将加粗部分用 <b>...</b> 包裹并与原未加粗片段拼接。
#
# 【图示推演】
# s = 「aaabbb」, words = [「aa」, 「b」]
#   Trie 匹配区间: [0,1], [1,2], [3,3], [4,4], [5,5]
#   区间合并（ed + 1 >= a 则合并）:
#     [0,1] + [1,2] -> [0,2]
#     [0,2] + [3,3] -> [0,3] -> ... -> [0,5]
#   拼接输出: 「<b>aaabbb</b>」
#
# 【复杂度分析】
# 时间复杂度 O(W + n * L_max + n)，空间复杂度 O(W * Sigma + n)，其中 W 为 words 总字符数，n 为 s 长度，L_max 为最长单词长度，Sigma=128。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 128
        self.is_end = False

    # 向 Trie 树插入单词，使用 ASCII 码索引子节点
    def insert(self, word):
        node = self
        for c in word:
            idx = ord(c)
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.is_end = True


class Solution:
    def addBoldTag(self, s: str, words: list[str]) -> str:
        trie = Trie()
        for w in words:
            trie.insert(w)
        n = len(s)
        pairs = []
        # 枚举左端点 i 并在 Trie 中向后延伸寻找所有匹配右端点 j
        for i in range(n):
            node = trie
            for j in range(i, n):
                idx = ord(s[j])
                if node.children[idx] is None:
                    break
                node = node.children[idx]
                if node.is_end:
                    pairs.append([i, j])
        if not pairs:
            return s
        st, ed = pairs[0]
        t = []
        for a, b in pairs[1:]:
            # 合并重叠或连续紧邻的加粗区间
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
            # 将未匹配片段与包裹 <b> 标签的加粗片段依次加入结果列表
            if i < st:
                ans.append(s[i:st])
            ans.append('<b>')
            ans.append(s[st : ed + 1])
            ans.append('</b>')
            j += 1
            i = ed + 1

        return ''.join(ans)
