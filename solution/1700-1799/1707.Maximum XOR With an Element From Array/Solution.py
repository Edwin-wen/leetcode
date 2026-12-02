# ============================================================================
# 1707. 与数组中元素的最大异或值 - 方法一：离线查询 + 0-1 字典树
# 【算法思路】
# 将 nums 升序排列，并将所有查询按上限 m_i 升序离线排序（保留原始查询下标 idx）。
# 按 m_i 从小到大处理每个查询：用指针 j 将所有不超过 m_i 的 nums[j] 插入 0-1 字典树（从第 30 位到第 0 位），再在字典树上贪心优先走与 x_i 当前位相反的分支以最大化异或值；若树为空则返回 -1。
# 【图示推演】
# 以 nums = [0, 1, 2, 3, 4], queries = [[3, 1], [1, 3]] 为例：
# 1. 查询 [3, 1]：插入 <= 1 的 {0, 1} 到 0-1 Trie -> 3(11) 优先走 0 -> 3 XOR 0 = 3
# 2. 查询 [1, 3]：继续插入 <= 3 的 {2, 3} -> 1(01) 优先走 10(2) -> 1 XOR 2 = 3
# 【复杂度分析】
# 时间复杂度：O(n log n + q log q + (n + q) log M)；空间复杂度：O(n log M)，其中 M = max(nums) <= 10^9。
# ============================================================================

class Trie:
    __slots__ = ["children"]

    def __init__(self):
        self.children = [None] * 2

    def insert(self, x: int):
        node = self
        for i in range(30, -1, -1):
            v = x >> i & 1
            if node.children[v] is None:
                node.children[v] = Trie()
            node = node.children[v]

    def search(self, x: int) -> int:
        node = self
        ans = 0
        for i in range(30, -1, -1):
            v = x >> i & 1
            # 贪心优先走相反比特分支以最大化异或值
            if node.children[v ^ 1]:
                ans |= 1 << i
                node = node.children[v ^ 1]
            elif node.children[v]:
                node = node.children[v]
            else:
                return -1
        return ans


class Solution:
    def maximizeXor(self, nums: list[int], queries: list[list[int]]) -> list[int]:
        trie = Trie()
        nums.sort()
        j, n = 0, len(queries)
        ans = [-1] * n
        # 按上限 m 升序离线遍历所有查询
        for i, (x, m) in sorted(zip(range(n), queries), key=lambda x: x[1][1]):
            # 将所有不超过 m 的元素插入 0-1 字典树
            while j < len(nums) and nums[j] <= m:
                trie.insert(nums[j])
                j += 1
            ans[i] = trie.search(x)
        return ans
