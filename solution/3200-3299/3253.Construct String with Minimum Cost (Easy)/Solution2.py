# ============================================================================
# 3253. 最小代价构造字符串（简单） - 方法二：字典树 + 动态规划
# 【算法思路】
# 先将所有 words 及其最小代价插入字典树。设 f[i] 表示构造后缀 target[i:] 的最小代价，边界 f[n] = 0，其余初始化为无穷大。
# 从 i = n - 1 倒序枚举到 0，从字典树根节点出发沿 target[i..n-1] 向下匹配；每步走到节点 node 时，用 node.cost + f[j + 1] 更新 f[i]，若子节点为空则提前结束内层循环。
# 【图示推演】
# 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
# 初始 f[6] = 0；倒序计算：
# i=4: 匹配 「ef」(j=5) -> f[4] = 5 + f[6] = 5
# i=3: 匹配 「d」(j=3) -> f[3] = 1 + f[4] = 6
# i=0: 匹配 「abc」(j=2) -> f[0] = 1 + f[3] = 7。
# 【复杂度分析】
# 时间复杂度 O(n^2 + L)，空间复杂度 O(n + L)，其中 n 为 target 长度，L 为 words 总长度。
# ============================================================================

class Trie:
    def __init__(self):
        self.children: list[Optional[Trie]] = [None] * 26
        self.cost = inf

    def insert(self, word: str, cost: int):
        node = self
        for c in word:
            idx = ord(c) - ord("a")
            if node.children[idx] is None:
                node.children[idx] = Trie()
            node = node.children[idx]
        # 在单词结尾节点维护最小代价
        node.cost = min(node.cost, cost)


class Solution:
    def minimumCost(self, target: str, words: list[str], costs: list[int]) -> int:
        trie = Trie()
        for word, cost in zip(words, costs):
            trie.insert(word, cost)
        n = len(target)
        f = [inf] * (n + 1)
        # 空后缀边界 f[n] = 0
        f[n] = 0
        for i in range(n - 1, -1, -1):
            node = trie
            for j in range(i, n):
                idx = ord(target[j]) - ord("a")
                if node.children[idx] is None:
                    break
                node = node.children[idx]
                # 沿字典树匹配并用 node.cost + f[j + 1] 更新 f[i]
                f[i] = min(f[i], node.cost + f[j + 1])
        return f[0] if f[0] < inf else -1
