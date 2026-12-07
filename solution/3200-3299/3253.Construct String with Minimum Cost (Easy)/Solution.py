# ============================================================================
# 3253. 最小代价构造字符串（简单） - 方法一：字典树 + 记忆化搜索
# 【算法思路】
# 将所有 words 插入字典树，并在每个单词结尾节点维护最小代价 node.cost。
# 定义 dfs(i) 表示构造后缀 target[i:] 的最小代价：从字典树根出发沿 target[i..n-1] 向下走，每走到一个有效节点就尝试转移 node.cost + dfs(j + 1)，若某字符无对应子节点则立即终止当前匹配。使用记忆化数组 f 避免重复计算。
# 【图示推演】
# 以 target = 「abcdef」, words = [「abc」,「d」,「ef」], costs = [1,1,5] 为例：
# dfs(0): 沿字典树匹配 「abc」(j=2, cost=1) -> 1 + dfs(3)
# dfs(3): 匹配 「d」(j=3, cost=1) -> 1 + dfs(4)
# dfs(4): 匹配 「ef」(j=5, cost=5) -> 5 + dfs(6)=5 -> dfs(0) = 1+1+5 = 7。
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
        # 保留到达该字典树节点的最小单词代价
        node.cost = min(node.cost, cost)


class Solution:
    def minimumCost(self, target: str, words: list[str], costs: list[int]) -> int:
        @cache
        def dfs(i: int) -> int:
            if i >= len(target):
                return 0
            # 使用 @cache 记忆化搜索后缀 target[i:] 的最小代价
            ans = inf
            node = trie
            for j in range(i, len(target)):
                idx = ord(target[j]) - ord("a")
                if node.children[idx] is None:
                    return ans
                node = node.children[idx]
                # 沿字典树向下走并用 node.cost + dfs(j + 1) 更新最小值
                ans = min(ans, node.cost + dfs(j + 1))
            return ans

        trie = Trie()
        for word, cost in zip(words, costs):
            trie.insert(word, cost)
        ans = dfs(0)
        return ans if ans < inf else -1
