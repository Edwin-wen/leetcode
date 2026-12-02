# ============================================================================
# 2031. 1 比 0 多的子数组个数 - 方法一：前缀和 + 树状数组
#
# 【算法思路】
# 将数组中的 0 视为 -1、1 保持为 +1，则子数组 nums[l..r] 中 1 比 0 多等价于区间和 > 0，即前缀和 s[r] > s[l - 1]。
# 前缀和值域为 [-n, n]，加上偏移量 base = n + 1 后映射到树状数组下标 [1, 2n + 1]；初始将前缀和 0（下标 base）频次加 1。
# 遍历数组累加当前前缀和 s，查询树状数组中严格小于 s 的历史前缀和个数 query(s - 1 + base) 并累加取模，再将当前前缀和 s 加入树状数组。
#
# 【图示推演】
# 以 nums = [0, 1, 1, 0, 1] 为例，转为 [-1, +1, +1, -1, +1]：
#   初始历史前缀和：{0}
#   s=-1: 小于 -1 有 0 个 -> ans=0, 集合={-1,0}
#   s=0:  小于  0 有 1 个 -> ans=1, 集合={-1,0,0}
#   s=1:  小于  1 有 3 个 -> ans=4, ... 最终 ans = 9
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为数组 nums 的长度。
# 空间复杂度：O(n)。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = ["n", "c"]

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, v: int):
        # 树状数组单点更新，沿 x + lowbit(x) 向上维护
        while x <= self.n:
            self.c[x] += v
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def subarraysWithMoreZerosThanOnes(self, nums: list[int]) -> int:
        n = len(nums)
        base = n + 1
        tree = BinaryIndexedTree(n + base)
        # 初始化前缀和 0 在平移下标 base 处的计数为 1
        tree.update(base, 1)
        mod = 10**9 + 7
        ans = s = 0
        for x in nums:
            s += x or -1
            # 查询严格小于 s 的历史前缀和个数并累加到答案
            ans += tree.query(s - 1 + base)
            ans %= mod
            tree.update(s + base, 1)
        return ans
