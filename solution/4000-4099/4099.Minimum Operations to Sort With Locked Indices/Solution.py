# ============================================================================
# 4099. 将锁定数组排序的最少操作次数 - 方法一：树状数组 + 贪心
# 【算法思路】
# 总操作次数分为最少相邻交换次数和最少解锁次数：最少相邻交换次数恒等于排列的逆序对数 inv，可倒序遍历配合树状数组在 O(n log n) 内求出。
# 正序遍历维护前缀最大值 mx：每当 mx == i + 1 时切出一个极小独立区间 [j..i]。若区间长度 > 1（即 i > j），其内部所有下标都必须参与跨界交换，因此必须全部解锁；累加所需解锁次数 cnt，若 cnt > k 返回 -1，否则返回 cnt + inv。
# 【图示推演】
# 以 nums = [2, 1, 3, 4], locked = [0, 1, 0, 1], k = 1 为例：
# 逆序对统计：仅 (2, 1) -> inv = 1
# 极小独立区间划分：[0..1] (mx=2, 长度>1 需解锁 locked[0]+locked[1]=1), [2..2] (长度1 不需解锁), [3..3] (长度1 不需解锁)
# cnt = 1 <= k -> 总操作次数 = cnt + inv = 1 + 1 = 2
# 【复杂度分析】
# 时间复杂度：O(n log n)，树状数组统计逆序对耗时 O(n log n)，划分独立区间耗时 O(n)。
# 空间复杂度：O(n)，用于树状数组存储。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, delta: int) -> None:
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def minOperations(self, nums: list[int], locked: list[int], k: int) -> int:
        n = len(nums)
        bit = BinaryIndexedTree(n)
        inv = 0
        for x in reversed(nums):
            # 倒序用树状数组统计逆序对数（最少相邻交换次数）
            inv += bit.query(x - 1)
            bit.update(x, 1)

        cnt = mx = j = 0
        for i, x in enumerate(nums):
            mx = max(mx, x)
            # mx == i + 1 时结算极小独立区间 [j..i]
            if mx == i + 1:
                if i > j:
                    # 长度大于 1 的区间内所有锁定下标都必须解锁
                    cnt += sum(locked[j : i + 1])
                j = i + 1

        return -1 if cnt > k else cnt + inv
