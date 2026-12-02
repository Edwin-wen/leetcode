# ============================================================================
# 2276. 统计区间中的整数数目 - 方法一：线段树（动态开点）
#
# 【算法思路】
# 坐标范围高达 [1, 10^9]，无法预先建树，采用动态开点线段树按需创建子节点。
# 每个节点维护所辖区间 [l, r] 内已被覆盖的整数个数 v，以及区间全覆盖懒标记 add。
# add(left, right) 将区间 [left, right] 标记为全覆盖（v = r - l + 1）并在递归访问子节点前通过 pushdown 动态开点及下传懒标记；count() 直接查询根节点覆盖总数。
#
# 【图示推演】
# 操作序列：add(2,3), add(7,10), count(), add(5,8), count()：
#   add(2,3)  -> [2,3] 覆盖数 = 2，根 v = 2
#   add(7,10) -> [7,10] 覆盖数 = 4，根 v = 6 -> count() 返回 6
#   add(5,8)  -> [5,6] 新增 2，[7,8] 已覆盖不重复计 -> 根 v = 8 -> count() 返回 8
#
# 【复杂度分析】
# 时间复杂度：单次 add 为 O(log n)，单次 count 为 O(1) 或 O(log n)，其中 n = 10^9 为值域范围。
# 空间复杂度：O(m log n)，其中 m 为 add 操作次数，每次最多动态创建 O(log n) 个节点。
# ============================================================================

class Node:
    __slots__ = ("left", "right", "l", "r", "mid", "v", "add")

    def __init__(self, l, r):
        self.left = None
        self.right = None
        self.l = l
        self.r = r
        self.mid = (l + r) // 2
        self.v = 0
        self.add = 0


class SegmentTree:
    def __init__(self):
        self.root = Node(1, int(1e9) + 1)

    def modify(self, l, r, v, node=None):
        if node is None:
            node = self.root
        if l > r:
            return
        # 当前节点区间完全被 [l, r] 覆盖，直接置满并打上懒标记
        if node.l >= l and node.r <= r:
            node.v = node.r - node.l + 1
            node.add = v
            return
        # 下传懒标记并在需要时动态创建左右子节点
        self.pushdown(node)
        if l <= node.mid:
            self.modify(l, r, v, node.left)
        if r > node.mid:
            self.modify(l, r, v, node.right)
        # 回溯时汇总左右子节点的已覆盖整数数量
        self.pushup(node)

    def query(self, l, r, node=None):
        if node is None:
            node = self.root
        if l > r:
            return 0
        if node.l >= l and node.r <= r:
            return node.v
        self.pushdown(node)
        v = 0
        if l <= node.mid:
            v += self.query(l, r, node.left)
        if r > node.mid:
            v += self.query(l, r, node.right)
        return v

    def pushup(self, node):
        node.v = node.left.v + node.right.v

    def pushdown(self, node):
        if node.left is None:
            node.left = Node(node.l, node.mid)
        if node.right is None:
            node.right = Node(node.mid + 1, node.r)
        if node.add != 0:
            left, right = node.left, node.right
            left.add = node.add
            right.add = node.add
            left.v = left.r - left.l + 1
            right.v = right.r - right.l + 1
            node.add = 0


class CountIntervals:
    def __init__(self):
        self.tree = SegmentTree()

    def add(self, left, right):
        self.tree.modify(left, right, 1)

    def count(self):
        return self.tree.query(1, int(1e9))


# Your CountIntervals object will be instantiated and called as such:
# obj = CountIntervals()
# obj.add(left, right)
# param_2 = obj.count()
