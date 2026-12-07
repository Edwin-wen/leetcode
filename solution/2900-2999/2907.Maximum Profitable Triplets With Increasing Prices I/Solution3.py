# ============================================================================
# 2907. 价格递增的最大利润三元组 I - 方法三：离散化 + 树状数组
#
# 【算法思路】
# 方法二直接以价格原值作为树状数组下标，当价格值域 M 较大时空间开销偏高；本题可将所有价格排序去重后离散化为 1..m 的名次（m <= n）。
# 利用二分查找将每个 prices[i] 映射为名次 x，随后与方法二相同，分别正序和倒序借助两棵树状数组维护前缀最大利润，最终枚举中间下标求最大三元组利润和。
#
# 【图示推演】
# 以 prices = [10, 2, 3, 4], profits = [100, 2, 7, 10] 为例：
#   排序去重得 s = [2, 3, 4, 10]，名次映射为 2->1, 3->2, 4->3, 10->4 (m=4)：
#   正序扫 tree1：i=2 (名次2) 查 query(1)=2 得 left[2]=2
#   倒序扫 tree2（对称名次 5 - rank）：i=2 (对称名次3) 查 query(2)=10 得 right[2]=10
#   合并 i=2: 2 + 7 + 10 = 19，树状数组大小从 M 缩减至 m + 1
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序离散化、二分查找及树状数组操作均在 O(n log n) 内完成。
# 空间复杂度：O(n)，离散化数组、left/right 数组及树状数组大小均不超过 n + 1。
# ============================================================================

class BinaryIndexedTree:
    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        while x <= self.n:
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

        # 对价格去重并排序，构建离散化映射表
        s = sorted(set(prices))
        m = len(s)
        tree1 = BinaryIndexedTree(m + 1)
        tree2 = BinaryIndexedTree(m + 1)

        for i, x in enumerate(prices):
            # 二分查找当前价格对应的离散化名次（1-based）
            x = bisect_left(s, x) + 1
            left[i] = tree1.query(x - 1)
            tree1.update(x, profits[i])
        for i in range(n - 1, -1, -1):
            # 将离散化名次对称映射，用于查询右侧更大价格的最大利润
            x = m + 1 - (bisect_left(s, prices[i]) + 1)
            right[i] = tree2.query(x - 1)
            tree2.update(x, profits[i])

        return max(
            (l + x + r for l, x, r in zip(left, profits, right) if l and r), default=-1
        )
