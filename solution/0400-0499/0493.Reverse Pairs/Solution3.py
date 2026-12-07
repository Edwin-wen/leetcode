# ============================================================================
# 493. 翻转对 - 方法三：离散化 + 线段树
#
# 【题目描述】
# 给定一个数组 nums ，如果 i < j 且 nums[i] > 2*nums[j] 我们就将 (i, j) 称作一个重要翻转对。
#
# 你需要返回给定数组中的重要翻转对的数量。
#
# 示例 1:
#
# 输入: [1,3,2,3,1]
# 输出: 2
#
# 示例 2:
#
# 输入: [2,4,3,5,1]
# 输出: 3
#
# 注意:
#
# - 给定数组的长度不会超过50000。
#
# - 输入数组中的所有数字都在32位整数的表示范围内。
#
# 【算法思路】
# 先将所有 nums[i] 与 2 * nums[i] 共同去重排序完成离散化映射，随后建立维护值域频次和的动态区间线段树。
# 倒序遍历 nums：对每个 nums[i]，查询线段树区间 [1, rank(nums[i]) - 1] 的元素总数累加到答案，再将 rank(2 * nums[i]) 位置频次加一并向上 pushup。
#
# 【图示推演】
# 离散化值域 [1..M] 对应线段树根节点区间：
# 倒序到位置 i 时，树内恰好存有所有 j > i 的 2 * nums[j] 频次
# query(1, 1, rank(nums[i]) - 1) -> 统计所有 2 * nums[j] < nums[i] 的计数
# modify(1, rank(2 * nums[i]), +1) -> 计入当前位置供更左侧元素查询
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)。
# ============================================================================

class Node:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTree:
    def __init__(self, n):
        self.tr = [Node() for _ in range(4 * n)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l = l
        self.tr[u].r = r
        if l == r:
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)

    def modify(self, u, x, v):
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v += 1
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def pushup(self, u):
        self.tr[u].v = self.tr[u << 1].v + self.tr[u << 1 | 1].v

    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v += self.query(u << 1, l, r)
        if r > mid:
            v += self.query(u << 1 | 1, l, r)
        return v


class Solution:
    def reversePairs(self, nums: list[int]) -> int:
        s = set()
        # 收集 num 与 2 * num 进行排序去重以压缩值域
        for num in nums:
            s.add(num)
            s.add(num * 2)
        alls = sorted(s)
        m = {v: i for i, v in enumerate(alls, 1)}
        tree = SegmentTree(len(m))
        ans = 0
        for v in nums[::-1]:
            x = m[v]
            # 倒序查询线段树中排名严格小于 x 的元素计数
            ans += tree.query(1, 1, x - 1)
            # 将当前元素的二倍值插入线段树对应叶节点
            tree.modify(1, m[v * 2], 1)
        return ans
