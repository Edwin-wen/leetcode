# ============================================================================
# 3165. 不包含相邻元素的子序列的最大和 - 方法一：线段树
#
# 【算法思路】
# 每次单点修改后需要快速求整个数组不包含相邻元素的子序列最大和（类似动态打家劫舍），适合用线段树维护区间 DP 状态。
# 每个线段树节点维护四个状态：s00（不选左端、不选右端）、s01（不选左端、可选右端）、s10（可选左端、不选右端）、s11（可选左端、可选右端）。合并左右子区间时，保证左子区间右端点与右子区间左端点不同时被选即可 O(1) pushup。每次单点修改后取根节点 s11 累加并取模。
#
# 【图示推演】
# 示例：nums = [3, 5, 9], queries = [[1, -2], [0, -3]]
#   叶子初始化：s11 = max(0, v)，其余 s00 = s01 = s10 = 0
#   查询 1：nums[1] = -2 -> 数组 [3, -2, 9]
#     左半 [3, -2]：s10 = 3, s11 = 3；右半 [9]：s11 = 9
#     合并根节点 s11 = max(left.s10 + right.s11, left.s11 + right.s01) = max(3+9, 3+0) = 12
#   查询 2：nums[0] = -3 -> 数组 [-3, -2, 9] -> 根节点 s11 = 9
#   累计答案 = (12 + 9) % (10^9+7) = 21
#
# 【复杂度分析】
# 时间复杂度：O((n + q) log n)，建树初始化 O(n log n)，每次单点修改与查询 O(log n)。
# 空间复杂度：O(n)，线段树节点数组大小约为 4n。
# ============================================================================

def max(a: int, b: int) -> int:
    return a if a > b else b


class Node:
    __slots__ = "l", "r", "s00", "s01", "s10", "s11"

    def __init__(self, l: int, r: int):
        self.l = l
        self.r = r
        self.s00 = self.s01 = self.s10 = self.s11 = 0


class SegmentTree:
    __slots__ = "tr"

    def __init__(self, n: int):
        self.tr: list[Node | None] = [None] * (n << 2)
        self.build(1, 1, n)

    def build(self, u: int, l: int, r: int):
        self.tr[u] = Node(l, r)
        if l == r:
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)

    def query(self, u: int, l: int, r: int) -> int:
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].s11
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        ans = 0
        if r <= mid:
            ans = self.query(u << 1, l, r)
        if l > mid:
            ans = max(ans, self.query(u << 1 | 1, l, r))
        return ans

    def pushup(self, u: int):
        left, right = self.tr[u << 1], self.tr[u << 1 | 1]
        # 合并左右子区间四个状态，保证交界相邻元素不同时选中
        self.tr[u].s00 = max(left.s00 + right.s10, left.s01 + right.s00)
        self.tr[u].s01 = max(left.s00 + right.s11, left.s01 + right.s01)
        self.tr[u].s10 = max(left.s10 + right.s10, left.s11 + right.s00)
        self.tr[u].s11 = max(left.s10 + right.s11, left.s11 + right.s01)

    def modify(self, u: int, x: int, v: int):
        if self.tr[u].l == self.tr[u].r:
            # 叶子节点 s11 取 max(0, v)（允许选空子序列）
            self.tr[u].s11 = max(0, v)
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)


class Solution:
    def maximumSumSubsequence(self, nums: list[int], queries: list[list[int]]) -> int:
        n = len(nums)
        tree = SegmentTree(n)
        for i, x in enumerate(nums, 1):
            tree.modify(1, i, x)
        ans = 0
        mod = 10**9 + 7
        for i, x in queries:
            # 单点更新后查询全区间 s11 并累加取模
            tree.modify(1, i + 1, x)
            ans = (ans + tree.query(1, 1, n)) % mod
        return ans
