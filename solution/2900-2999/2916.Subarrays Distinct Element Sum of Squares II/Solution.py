# ============================================================================
# 2916. 子数组不同元素数目的平方和 II - 方法一：线段树 + 哈希表
#
# 【算法思路】
# 从左到右扫描右端点 i，用哈希表 last 记录每个值上次出现的下标 p（首次出现为 -1）。对于所有左端点 l in [p + 1, i]，子数组 nums[l..i] 的不同元素个数 f(l) 均增加 1。
# 用带懒标记的线段树维护每个左端点的不同计数和 sum 及平方和 sumSq：当区间内所有值整体加 v 时，由 (x + v)^2 = x^2 + 2vx + v^2 可 O(1) 更新节点 sumSq 与 sum；每次更新区间 [p + 1, i] 后，根节点 tr[1].sumSq 即为以 i 结尾的所有子数组的贡献。
#
# 【图示推演】
# 以 nums = [1, 2, 1] 为例，f[l] 表示当前以 i 结尾的子数组 [l..i] 不同计数：
#   i=0 (x=1, p=-1): 区间 [0, 0] +1 -> f = [1, 0, 0], sumSq = 1, ans = 1
#   i=1 (x=2, p=-1): 区间 [0, 1] +1 -> f = [2, 1, 0], sumSq = 4+1 = 5, ans = 6
#   i=2 (x=1, p=0):  区间 [1, 2] +1 -> f = [2, 2, 1], sumSq = 4+4+1 = 9, ans = 15
#   最终返回 15
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为数组长度，每次右端点移动执行一次线段树区间加操作。
# 空间复杂度：O(n)，线段树数组占 4n 空间，哈希表占 O(n) 空间。
# ============================================================================

MOD = 10**9 + 7


class Solution:
    def sumCounts(self, nums: list[int]) -> int:
        n = len(nums)

        class Node:
            __slots__ = ("l", "r", "sum", "sum_sq", "lazy")

            def __init__(self):
                self.l = self.r = 0
                self.sum = self.sum_sq = self.lazy = 0

        tr = [Node() for _ in range(n << 2)]

        def build(u: int, l: int, r: int) -> None:
            tr[u].l, tr[u].r = l, r
            if l == r:
                return
            mid = (l + r) >> 1
            build(u << 1, l, mid)
            build(u << 1 | 1, mid + 1, r)

        def apply(u: int, v: int) -> None:
            length = tr[u].r - tr[u].l + 1
            # 根据 (x+v)^2 = x^2 + 2vx + v^2 同步更新区间平方和
            tr[u].sum_sq += 2 * v * tr[u].sum + v * v * length
            # 同步更新区间和并累加懒标记
            tr[u].sum += v * length
            tr[u].lazy += v

        def pushdown(u: int) -> None:
            if tr[u].lazy:
                apply(u << 1, tr[u].lazy)
                apply(u << 1 | 1, tr[u].lazy)
                tr[u].lazy = 0

        def pushup(u: int) -> None:
            tr[u].sum = tr[u << 1].sum + tr[u << 1 | 1].sum
            tr[u].sum_sq = tr[u << 1].sum_sq + tr[u << 1 | 1].sum_sq

        def modify(u: int, l: int, r: int, v: int) -> None:
            if tr[u].l >= l and tr[u].r <= r:
                apply(u, v)
                return
            pushdown(u)
            mid = (tr[u].l + tr[u].r) >> 1
            if l <= mid:
                modify(u << 1, l, r, v)
            if r > mid:
                modify(u << 1 | 1, l, r, v)
            pushup(u)

        build(1, 0, n - 1)
        last = {}
        ans = 0
        for i, x in enumerate(nums):
            p = last.get(x, -1)
            # 将左端点区间 [p+1, i] 的不同元素计数整体加 1
            modify(1, p + 1, i, 1)
            last[x] = i
            # 累加当前以 i 结尾的所有子数组的平方和贡献并取模
            ans = (ans + tr[1].sum_sq) % MOD
        return ans
