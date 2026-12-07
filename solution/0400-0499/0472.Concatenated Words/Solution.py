# ============================================================================
# 472. 连接词 - 方法一：长度排序 + 前缀树 + DFS
#
# 【题目描述】
# 给你一个 不含重复 单词的字符串数组 words ，请你找出并返回 words 中的所有 连接词 。
#
# 连接词 定义为：一个完全由给定数组中的至少两个较短单词（不一定是不同的两个单词）组成的字符串。
#
# 示例 1：
#
# 输入：words = ["cat","cats","catsdogcats","dog","dogcatsdog","hippopotamuses","rat","ratcatdogcat"]
# 输出：["catsdogcats","dogcatsdog","ratcatdogcat"]
# 解释："catsdogcats" 由 "cats", "dog" 和 "cats" 组成;
# "dogcatsdog" 由 "dog", "cats" 和 "dog" 组成;
# "ratcatdogcat" 由 "rat", "cat", "dog" 和 "cat" 组成。
#
# 示例 2：
#
# 输入：words = ["cat","dog","catdog"]
# 输出：["catdog"]
#
# 提示：
#
# - 1 <= words.length <= 10^4
#
# - 1 <= words[i].length <= 30
#
# - words[i] 仅由小写英文字母组成。
#
# - words 中的所有字符串都是 唯一 的。
#
# - 1 <= sum(words[i].length) <= 10^5
#
# 【算法思路】
# 连接词由词典中至少两个更短的单词拼接而成。先将 words 按字符串长度升序排序，保证判断每个单词 w 时，所有比它短的候选成分单词均已处理完毕。
# 使用前缀树（Trie）存储不能被拆分的「原子基础词」。
# 对当前单词 w 执行 DFS 拆分检测：沿前缀树逐字符向下匹配，每当到达一个单词结尾（isEnd == true），便递归判断剩余后缀是否也能被拆分；若整个字符串都能成功切分（到达空串），说明 w 是连接词，直接加入答案（无需插入前缀树，因为后续更长词可直接拆到更短的原子词）；否则将 w 插入前缀树作为基础词。
#
# 【图示推演】
# 以 words = [「cat」, 「dog」, 「catdog」] 为例：
# 按长度排序: 「cat」(3), 「dog」(3), 「catdog」(6)
# 1) 「cat」: 树空 -> dfs 失败 -> 插入 Trie(「cat」)
# 2) 「dog」: 树中无「d」 -> dfs 失败 -> 插入 Trie(「dog」)
# 3) 「catdog」: 在 Trie 匹配 「cat」(isEnd=true) -> 递归 dfs(「dog」) 在 Trie 匹配 「dog」(isEnd=true) -> 递归 dfs(「」)=true -> 加入答案！
#
# 【复杂度分析】
# 时间复杂度：O(n log n + sum(L_i^2))，排序耗时 O(n log n)，最坏情况下每个单词在 Trie 上递归尝试拆分位置（若无记忆化极端构造可能指数级，实际较短词长 <= 30）。
# 空间复杂度：O(sum(L_i) * |Sigma|)，用于存储前缀树节点。
# ============================================================================

class Trie:
    def __init__(self):
        self.children = [None] * 26
        self.is_end = False

    def insert(self, w):
        node = self
        for c in w:
            idx = ord(c) - ord('a')
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        node.is_end = True


class Solution:
    def findAllConcatenatedWordsInADict(self, words: list[str]) -> list[str]:
        def dfs(w):
            if not w:
                return True
            node = trie
            for i, c in enumerate(w):
                idx = ord(c) - ord('a')
                if node.children[idx] is None:
                    return False
                node = node.children[idx]
                # 匹配到一个词结尾后递归检验后缀，只要一种切分到达空串即成功
                if node.is_end and dfs(w[i + 1 :]):
                    return True
            return False

        trie = Trie()
        ans = []
        # 按词长从小到大排序，保证所有更短的词先被处理
        words.sort(key=lambda x: len(x))
        for w in words:
            # 连接词直接收集到 ans（无需插入树），非连接词插入前缀树
            if dfs(w):
                ans.append(w)
            else:
                trie.insert(w)
        return ans
