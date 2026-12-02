# ============================================================================
# 732. 我的日程安排表 III - 方法一：动态开点线段树
#
# 【算法思路】
# 由于时间坐标范围达到 [0, 10^9]，使用动态开点线段树在 [1, 10^9 + 1] 上维护区间最大覆盖次数 v 与懒标记 add。
# 每次调用 book(start, end) 都会接受该预订，把半开区间 [start, end) 映射为闭区间 [start + 1, end] 并执行区间加 1。
# 修改完成后直接查询整棵线段树根节点覆盖范围 [1, 10^9 + 1] 的最大值，即为当前全局最大 k 次预订。
#
# 【图示推演】
# 根节点 [1, 1e9+1] (v=0)
# 1. book(10, 20) -> [11, 20] += 1 -> 全局 max = 1
# 2. book(50, 60) -> [51, 60] += 1 -> 全局 max = 1
# 3. book(10, 40) -> [11, 40] += 1 -> [11, 20] 升至 2 -> 全局 max = 2
# 4. book(5, 15)  -> [6, 15]  += 1 -> [11, 15] 升至 3 -> 全局 max = 3
#
# 【复杂度分析】
# 时间复杂度 O(n log U)，空间复杂度 O(n log U)，其中 n 为调用次数，U = 10^9。
# ============================================================================

class Node:
    def __init__(self, l, r):
        self.left = None
        self.right = None
        self.l = l
        self.r = r
        self.mid = (l + r) >> 1
        self.v = 0
        self.add = 0


class SegmentTree:
    def __init__(self):
        self.root = Node(1, int(1e9 + 1))

    def modify(self, l: int, r: int, v: int, node: Node = None):
        if l > r:
            return
        if node is None:
            node = self.root
        # 节点区间完全被 [l, r] 覆盖时直接累加节点最大值和懒标记
        if node.l >= l and node.r <= r:
            node.v += v
            node.add += v
            return
        self.pushdown(node)
        if l <= node.mid:
            self.modify(l, r, v, node.left)
        if r > node.mid:
            self.modify(l, r, v, node.right)
        self.pushup(node)

    def query(self, l: int, r: int, node: Node = None) -> int:
        if l > r:
            return 0
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            return node.v
        self.pushdown(node)
        v = 0
        if l <= node.mid:
            v = max(v, self.query(l, r, node.left))
        if r > node.mid:
            v = max(v, self.query(l, r, node.right))
        return v

    def pushup(self, node: Node):
        node.v = max(node.left.v, node.right.v)

    # 动态开点创建左右子树并向下传播挂起的懒标记
    def pushdown(self, node: Node):
        if node.left is None:
            node.left = Node(node.l, node.mid)
        if node.right is None:
            node.right = Node(node.mid + 1, node.r)
        if node.add:
            node.left.v += node.add
            node.right.v += node.add
            node.left.add += node.add
            node.right.add += node.add
            node.add = 0


class MyCalendarThree:
    def __init__(self):
        self.tree = SegmentTree()

    def book(self, start: int, end: int) -> int:
        # 将预订区间 [start + 1, end] 整体加 1，返回根节点维护的全局最大值
        self.tree.modify(start + 1, end, 1)
        return self.tree.query(1, int(1e9 + 1))


# Your MyCalendarThree object will be instantiated and called as such:
# obj = MyCalendarThree()
# param_1 = obj.book(start,end)
