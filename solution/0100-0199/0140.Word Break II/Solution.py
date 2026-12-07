# ============================================================================
# 140. 单词拆分 II - 方法一：前缀树 + DFS
#
# 【题目描述】
# 给定一个字符串 s 和一个字符串字典 wordDict ，在字符串 s 中增加空格来构建一个句子，使得句子中所有的单词都在词典中。以任意顺序 返回所有这些可能的句子。
#
# 注意：词典中的同一个单词可能在分段中被重复使用多次。
#
# 示例 1：
#
# 输入:s = "catsanddog", wordDict = ["cat","cats","and","sand","dog"]
# 输出:["cats and dog","cat sand dog"]
#
# 示例 2：
#
# 输入:s = "pineapplepenapple", wordDict = ["apple","pen","applepen","pine","pineapple"]
# 输出:["pine apple pen apple","pineapple pen apple","pine applepen apple"]
# 解释: 注意你可以重复使用字典中的单词。
#
# 示例 3：
#
# 输入:s = "catsandog", wordDict = ["cats","dog","sand","and","cat"]
# 输出:[]
#
# 提示：
#
# - 1 <= s.length <= 20
#
# - 1 <= wordDict.length <= 1000
#
# - 1 <= wordDict[i].length <= 10
#
# - s 和 wordDict[i] 仅有小写英文字母组成
#
# - wordDict 中所有字符串都 不同
#
# 【算法思路】
# 要求构造出所有合法的单词拆分句子。先将 wordDict 中的全部词插入前缀树（Trie），用于高效判断任意前缀 s[:i] 是否为字典单词。
# 定义 dfs(s) 返回剩余字符串 s 的所有合法拆词列表（每个元素为单词序列）：当 s 为空时返回 [[]]，表示找到一种完整拆分终点。
# 递归过程中枚举当前切分长度 i (1 <= i <= len(s))：若 s[:i] 在 Trie 中成词，则递归求解 dfs(s[i:])，将 s[:i] 拼在每个子结果的头部后收集，最终把所有单词序列用空格拼成句子返回。
#
# 【图示推演】
# 示例：s = 「catsanddog」, wordDict = [「cat」, 「cats」, 「and」, 「sand」, 「dog」]
# dfs(「catsanddog」):
#   ├─ 前缀「cat」成词 -> dfs(「sanddog」) -> 「sand」-> dfs(「dog」) -> 「dog」
#   │                                     得 [「cat」, 「sand」, 「dog」]
#   └─ 前缀「cats」成词 -> dfs(「anddog」) -> 「and」-> dfs(「dog」) -> 「dog」
#                                         得 [「cats」, 「and」, 「dog」]
#
# 【复杂度分析】
# - 时间复杂度：O(n * 2^n + L)，最坏情况下每个位置均可切分共有 O(2^n) 个结果序列，构造和拼接每个序列耗时 O(n)，L 为字典总字符数。
# - 空间复杂度：O(n * 2^n + L)，Trie 树占用 O(L * 26)，递归返回及保存全部句子占用 O(n * 2^n)。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, word):
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.is_end = True

    def search(self, word):
        node = self
        for c in word:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                return False
            node = node.children[idx]
        return node.is_end


class Solution:
    def wordBreak(self, s: str, wordDict: list[str]) -> list[str]:
        def dfs(s):
            # 空字符串意味着完成一种合法分割，返回包含空路径的列表
            if not s:
                return [[]]
            res = []
            for i in range(1, len(s) + 1):
                # 通过 Trie 判定前缀 s[:i] 成词后，递归拆分剩余后缀 s[i:]
                if trie.search(s[:i]):
                    for v in dfs(s[i:]):
                        res.append([s[:i]] + v)
            return res

        trie = Trie()
        for w in wordDict:
            trie.insert(w)
        ans = dfs(s)
        # 将所有合法的单词列表用空格拼接为最终句子
        return [' '.join(v) for v in ans]
