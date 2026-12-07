# ============================================================================
# 3291. 形成目标字符串需要的最少字符串数 I - 方法二：字典树 + 动态规划
# 【算法思路】
# 将 words 插入字典树以快速判断 target[i..j] 是否为某个单词的前缀。
# 定义 f[i] 表示拼出后缀 target[i..] 所需的最少有效字符串数，边界 f[n] = 0；倒序枚举起点 i，从字典树根沿 target[i..] 向下匹配，每经过一个存在节点即用 1 + f[j+1] 更新 f[i]。
# 【图示推演】
# target = 「aabcdabc」, n = 8, f[8] = 0
# i=5 (「abc」): Trie 匹配到 j=7 -> f[5] = 1 + f[8] = 1
# i=2 (「bcd」): Trie 匹配到 j=4 -> f[2] = 1 + f[5] = 2
# i=0 (「aa」):  Trie 匹配到 j=1 -> f[0] = 1 + f[2] = 3
# 【复杂度分析】
# 时间复杂度：O(n^2 + L)，其中 n = len(target)，L 为 words 所有字符串总长度。
# 空间复杂度：O(n + L)，用于存储字典树与一维 DP 数组 f。
# ============================================================================

class Trie:
    def __init__(self):
        self.children: list[Optional[Trie]] = [None] * 26

    # 将单词逐字符插入字典树
    def insert(self, w: str):
        node = self
        for i in map(lambda c: ord(c) - 97, w):
            if node.children[i] is None:
                node.children[i] = Trie()
            node = node.children[i]


class Solution:
    def minValidStrings(self, words: list[str], target: str) -> int:
        trie = Trie()
        for w in words:
            trie.insert(w)
        n = len(target)
        # 初始化 DP 数组 f，f[n] = 0 表示空后缀需要 0 段
        f = [inf] * (n + 1)
        f[n] = 0
        for i in range(n - 1, -1, -1):
            node = trie
            for j in range(i, n):
                k = ord(target[j]) - 97
                # 字典树断链，后续更长子串必非有效前缀
                if node.children[k] is None:
                    break
                node = node.children[k]
                # 使用 1 + f[j+1] 更新 f[i]
                f[i] = min(f[i], 1 + f[j + 1])
        return f[0] if f[0] < inf else -1
