# ============================================================================
# 1649. 通过指令创建有序数组 - 方法二：线段树
#
# 【算法思路】
# 使用线段树维护值域 [1, M] 内各数字的出现次数区间和。
# 插入 num 前，查询 [1, num - 1] 得到严格小于 num 的个数 a，
# 用总个数减去 [1, num] 的个数得到严格大于 num 的个数 b，累加 min(a, b) 后单点加 1。
#
# 【图示推演】
# 示例：instructions = [1, 5, 6, 2]（值域 [1, 6]）
#   插入 1: [1,0]=0, (1,6]=0 -> cost=0 -> 频次 {1:1}
#   插入 5: [1,4]=1, (5,6]=0 -> cost=0 -> 频次 {1:1, 5:1}
#   插入 6: [1,5]=2, (6,6]=0 -> cost=0 -> 频次 {1:1, 5:1, 6:1}
#   插入 2: [1,1]=1, (2,6]=2 -> cost=min(1,2)=1 -> 总代价=1
#
# 【复杂度分析】
# 时间复杂度：O(M + n log M)，建树 O(M)，每次查询与修改 O(log M)。
# 空间复杂度：O(M)，线段树需开 4M 节点空间。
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
        # 二分递归构建线段树
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)

    def modify(self, u, x, v):
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v += v
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        # 回溯合并左右子节点的频次和
        self.pushup(u)

    def pushup(self, u):
        self.tr[u].v = self.tr[u << 1].v + self.tr[u << 1 | 1].v

    def query(self, u, l, r):
        # 当前区间完全落在查询范围内，直接返回节点值
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v = self.query(u << 1, l, r)
        if r > mid:
            v += self.query(u << 1 | 1, l, r)
        return v


class Solution:
    def createSortedArray(self, instructions: list[int]) -> int:
        n = max(instructions)
        tree = SegmentTree(n)
        ans = 0
        for num in instructions:
            # 查询严格小于 num 的元素个数
            a = tree.query(1, 1, num - 1)
            # 查询严格大于 num 的元素个数
            b = tree.query(1, 1, n) - tree.query(1, 1, num)
            ans += min(a, b)
            # 单点更新，将 num 的频次加 1
            tree.modify(1, num, 1)
        return ans % int((1e9 + 7))
