# ============================================================================
# 642. 设计搜索自动补全系统 - 方法一：前缀树 + 排序/优先队列
#
# 【算法思路】
# 建立 27 叉前缀树（a..z 占 0..25，空格 ' ' 占 26），在每个完整句子的末尾节点保存句子原文 w 与累计热度 v。
# 输入字符 c 时：若 c == '#'，将当前缓冲串插入前缀树使热度加 1 并清空缓冲返回空列表；否则追加 c 到当前前缀串，在前缀树中定位前缀节点后遍历其子树收集所有合法历史句子，按热度降序、ASCII 字典序升序取前 3 条。
#
# 【图示推演】
# 初始化: 「i love you」(5), 「island」(3), 「ironman」(2), 「i love leetcode」(2)
#   input('i'): 前缀 「i」 匹配全部 4 句 -> 取热度前3:
#     [「i love you」(5), 「island」(3), 「i love leetcode」(2)] (与 ironman 同热度2, ASCII 更小)
#   input(' '): 前缀 「i 」 仅匹配 [「i love you」, 「i love leetcode」]
#   input('#'): 写入当前输入句子并重置输入缓冲
#
# 【复杂度分析】
# 时间复杂度：初始化 O(sum |w|)，单次 input 最坏 O(N + K log K)（Java 使用容量为 3 的堆为 O(N + K log 3)），空间复杂度 O(sum |w|)，其中 N 为树节点数，K 为匹配子树中的句子数。
#
# 【语言实现说明】
# Python 版本在 DFS 中直接将匹配前缀子树内的所有 (热度, 句子) 收集到列表，再统一按 (-热度, 句子) 排序并切片取前 3 条。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 27
        self.v = 0
        self.w = ''

    def insert(self, w, t):
        node = self
        for c in w:
            # 将空格映射到第 26 槽位，小写字母映射到 0..25
            idx = 26 if c == ' ' else ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.v += t
        node.w = w

    def search(self, pref):
        node = self
        for c in pref:
            idx = 26 if c == ' ' else ord(c) - ord('a')
            if node.children[idx] is None:
                return None
            node = node.children[idx]
        return node


class AutocompleteSystem:
    def __init__(self, sentences: list[str], times: list[int]):
        self.trie = Trie()
        for a, b in zip(sentences, times):
            self.trie.insert(a, b)
        self.t = []

    def input(self, c: str) -> list[str]:
        def dfs(node):
            if node is None:
                return
            if node.v:
                res.append((node.v, node.w))
            for nxt in node.children:
                dfs(nxt)

        # 遇到 '#' 表示句子输入完毕，入树计数并清空当前前缀
        if c == '#':
            s = ''.join(self.t)
            self.trie.insert(s, 1)
            self.t = []
            return []

        res = []
        self.t.append(c)
        node = self.trie.search(''.join(self.t))
        if node is None:
            return res
        # 递归收集当前前缀节点子树下所有完整历史句子
        dfs(node)
        # 按热度降序、同热度按 ASCII 码升序排序并返回前 3 条
        res.sort(key=lambda x: (-x[0], x[1]))
        return [v[1] for v in res[:3]]


# Your AutocompleteSystem object will be instantiated and called as such:
# obj = AutocompleteSystem(sentences, times)
# param_1 = obj.input(c)
