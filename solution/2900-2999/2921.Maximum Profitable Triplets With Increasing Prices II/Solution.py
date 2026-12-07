# ============================================================================
# 2921. 价格递增的最大利润三元组 II - 方法一：树状数组
#
# 【算法思路】
# 枚举中间商品 j，需要快速查询左侧价格严格小于 prices[j] 的最大利润 left[j] 以及右侧价格严格大于 prices[j] 的最大利润 right[j]。
# 以价格为下标建立两棵维护前缀最大值的树状数组：正序遍历时用 tree1 查询 [1, prices[i] - 1] 的最大值；倒序遍历时将价格对称映射为 m + 1 - prices[i]，用 tree2 查询对称前缀最大值，最后枚举中间下标合并答案。
#
# 【图示推演】
# 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10], m = 10 为例：
#   正序扫 tree1：i=2 (price=3) 查询 query(2) = 2 -> left[2] = 2
#   倒序扫 tree2（对称值 11 - price）：i=2 (对称值 8) 查询 query(7) = 10 -> right[2] = 10
#   枚举合并：i=2 满足 left[2]>0 且 right[2]>0，总利润 = 2 + 7 + 10 = 19
#
# 【复杂度分析】
# 时间复杂度：O(n log M)，其中 n 为数组长度，M <= 5000 为最大价格。
# 空间复杂度：O(n + M)，用于存储 left、right 数组及两棵树状数组。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
            # 单点更新树状数组维护的前缀最大利润
            self.c[x] = max(self.c[x], v)
            x += x & -x

    def query(self, x: int) -> int:
        mx = 0
        while x:
            mx = max(mx, self.c[x])
            x -= x & -x
        return mx


class Solution:
    def maxProfit(self, prices: list[int], profits: list[int]) -> int:
        n = len(prices)
        left = [0] * n
        right = [0] * n

        m = max(prices)
        tree1 = BinaryIndexedTree(m + 1)
        tree2 = BinaryIndexedTree(m + 1)

        for i, x in enumerate(prices):
            # 查询左侧价格严格小于 prices[i] 的最大利润
            left[i] = tree1.query(x - 1)
            tree1.update(x, profits[i])
        for i in range(n - 1, -1, -1):
            # 将价格对称映射，把右侧严格大于转为前缀严格小于查询
            x = m + 1 - prices[i]
            right[i] = tree2.query(x - 1)
            tree2.update(x, profits[i])

        return max(
            (l + x + r for l, x, r in zip(left, profits, right) if l and r), default=-1
        )
