# ============================================================================
# 1065. 字符串的索引对 - 方法二：前缀树（Trie）匹配
#
# 【题目描述】
# 给出 字符串 text 和 字符串列表 words, 返回所有的索引对 [i, j] 使得子字符串 text[i]...text[j]（包括 i 和 j）属于字符串列表 words。
#
# 按顺序返回索引对 [i, j]（即，按它们的第一个坐标进行排序，如果相同，则按它们的第二个坐标对它们进行排序）。
#
# 示例 1:
#
# 输入: text = "thestoryofleetcodeandme", words = ["story","fleet","leetcode"]
# 输出: [[3,7],[9,13],[10,17]]
#
# 示例 2:
#
# 输入: text = "ababa", words = ["aba","ab"]
# 输出: [[0,1],[0,2],[2,3],[2,4]]
# 解释:
# 注意，返回的配对可以有交叉，比如，"aba" 既在 [0,2] 中也在 [2,4] 中
#
# 提示:
#
# - 1 <= text.length <= 100
#
# - 1 <= words.length <= 20
#
# - 1 <= words[i].length <= 50
#
# - text 和 words[i] 都只包含小写字母。
#
# - 保证 words 中的字符串无重复。
#
# 【算法思路】
# 将所有目标单词插入同一棵前缀树 Trie，并在单词结尾节点标记 isEnd = true。
# 外层按序枚举子串左端点 i，内层从 Trie 根节点出发随 j 向右逐字符转移：一旦当前字符在树中没有对应子节点，即可提前 break 终止该左端点的后续匹配；若途经 isEnd 为真的节点，则将 [i, j] 加入答案。
#
# 【图示推演】
# words = [「aba」, 「ab」] -> Trie 路径: root -a-> n1 -b-> n2(end) -a-> n3(end)
# text = 「ababa」:
#   i=0: j=0('a')->n1, j=1('b')->n2(end)->记[0,1], j=2('a')->n3(end)->记[0,2], j=3('b')失配break
#   i=1: j=1('b') 根节点无 'b' 立即 break
#   i=2: 类似 i=0，依次命中 [2,3] 与 [2,4]
#
# 【复杂度分析】
# 时间复杂度：O(W * L + n * min(n, maxL))，建树后每个起点至多走最大单词长度步；空间复杂度：O(W * L * 26)。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, word):
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            # 在前缀树中按需创建字符子节点
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.is_end = True


class Solution:
    def indexPairs(self, text: str, words: list[str]) -> list[list[int]]:
        trie = Trie()
        # 将所有待查单词预先插入 Trie
        for w in words:
            trie.insert(w)
        n = len(text)
        ans = []
        for i in range(n):
            node = trie
            for j in range(i, n):
                idx = ord(text[j]) - ord('a')
                # 若前缀树中不存在该字符分支则提前结束当前起点扫描
                if node.children[idx] is None:
                    break
                node = node.children[idx]
                # 经过单词结尾节点即记录匹配索引对 [i, j]
                if node.is_end:
                    ans.append([i, j])
        return ans
