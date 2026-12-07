# ============================================================================
# 3291. 形成目标字符串需要的最少字符串数 I - 方法一：字典树 + 记忆化搜索
# 【算法思路】
# 任意单词的前缀都是有效字符串，将 words 全部插入字典树（Trie）后，从根节点沿路径走过的每个非空节点都对应一个有效前缀。
# 定义 dfs(i) 表示拼出 target[i..] 所需的最少有效字符串数；从字典树根出发沿 target[i..j] 匹配，每成功进入一个节点即可切分一次并用 1 + dfs(j+1) 更新答案，配合记忆化避免重复计算。
# 【图示推演】
# words = [「abc」, 「aaaaa」, 「bcdef」], target = 「aabcdabc」
# Trie 根 -> a -> a -> a..., a -> b -> c, b -> c -> d -> e -> f
# i=0: 匹配 「a」(1+dfs(1)), 「aa」(1+dfs(2))
# i=2: 匹配 「b」「bc」「bcd」 -> 1+dfs(5); i=5: 匹配 「abc」 -> 1+dfs(8)=1
# 最优切分: 「aa」 + 「bcd」 + 「abc」 => 3 段
# 【复杂度分析】
# 时间复杂度：O(n^2 + L)，其中 n = len(target)，L 为 words 中所有字符串的总长度。
# 空间复杂度：O(n + L)，字典树占用 O(L) 空间，记忆化数组与递归栈占用 O(n) 空间。
# ============================================================================

def min(a: int, b: int) -> int:
    return a if a < b else b


class Trie:
    def __init__(self):
        self.children: list[Optional[Trie]] = [None] * 26

    # 逐字符将单词插入字典树
    def insert(self, w: str):
        node = self
        for i in map(lambda c: ord(c) - 97, w):
            if node.children[i] is None:
                node.children[i] = Trie()
            node = node.children[i]


class Solution:
    def minValidStrings(self, words: list[str], target: str) -> int:
        @cache
        def dfs(i: int) -> int:
            if i >= n:
                return 0
            node = trie
            ans = inf
            for j in range(i, n):
                k = ord(target[j]) - 97
                # 若字典树中无对应子节点，则更长子串也不可能是有效前缀，终止枚举
                if node.children[k] is None:
                    break
                node = node.children[k]
                # 以 target[i..j] 作为一段有效前缀，更新最少段数
                ans = min(ans, 1 + dfs(j + 1))
            return ans

        trie = Trie()
        for w in words:
            trie.insert(w)
        n = len(target)
        ans = dfs(0)
        # 若无法拼出 target 返回 -1
        return ans if ans < inf else -1
