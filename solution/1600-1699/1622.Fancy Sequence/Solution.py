# ============================================================================
# 1622. 奇妙序列 - 方法一：动态开点线段树
# 【算法思路】
# append 在末尾插入新值，addAll 与 multAll 对当前前缀 [1, n] 统一做区间加和区间乘，getIndex 做单点查询，可用动态开点线段树在 [1, 10^5] 上维护。
# 每个节点维护区间和 v 以及乘法懒标记 mul、加法懒标记 add（语义为先乘 mul 再加 add）；合并新标记 (m2, a2) 时更新为 mul' = mul * m2，add' = add * m2 + a2，下传时按相同规则作用到左右子节点。
# 【图示推演】
# 以 append(2) -> addAll(3) -> append(7) -> multAll(2) 为例：
# append(2): n=1, modify(1,1, mul=1, add=2) -> [2]
# addAll(3): modify(1,1, mul=1, add=3) -> 节点 [1,1] 变为 5
# append(7): n=2, modify(2,2, mul=1, add=7) -> [5, 7]
# multAll(2): modify(1,2, mul=2, add=0) -> 标记下传后 getIndex(0)=10, getIndex(1)=14
# 【复杂度分析】
# 时间复杂度：单次操作 O(log N)，总复杂度 O(m log N)，其中 N = 10^5，m 为操作次数。
# 空间复杂度：O(m log N)，动态开点仅创建访问到的树节点。
# ============================================================================

MOD = 10**9 + 7


class Node:
    __slots__ = "left", "right", "l", "r", "mid", "v", "add", "mul"

    def __init__(self, l, r):
        self.left = self.right = None
        self.l, self.r = l, r
        self.mid = (l + r) >> 1
        self.v = self.add = 0
        self.mul = 1


class SegmentTree:
    def __init__(self):
        self.root = Node(1, 10**5 + 1)

    def modify(self, l, r, mul, add, node=None):
        if l > r:
            return
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            self.apply(node, mul, add)
            return
        self.pushdown(node)
        if l <= node.mid:
            self.modify(l, r, mul, add, node.left)
        if r > node.mid:
            self.modify(l, r, mul, add, node.right)
        self.pushup(node)

    def query(self, l, r, node=None):
        if l > r:
            return 0
        if node is None:
            node = self.root
        if node.l >= l and node.r <= r:
            return node.v
        self.pushdown(node)
        v = 0
        if l <= node.mid:
            v = (v + self.query(l, r, node.left)) % MOD
        if r > node.mid:
            v = (v + self.query(l, r, node.right)) % MOD
        return v

    def apply(self, node, mul, add):
        # 按先乘后加规则合并区间和与懒标记
        node.v = (node.v * mul + (node.r - node.l + 1) * add) % MOD
        node.add = (node.add * mul + add) % MOD
        node.mul = node.mul * mul % MOD

    def pushup(self, node):
        node.v = (node.left.v + node.right.v) % MOD

    def pushdown(self, node):
        if node.left is None:
            node.left = Node(node.l, node.mid)
        if node.right is None:
            node.right = Node(node.mid + 1, node.r)
        if node.add or node.mul != 1:
            # 下传懒标记至左右子节点并清空当前节点标记
            self.apply(node.left, node.mul, node.add)
            self.apply(node.right, node.mul, node.add)
            node.add = 0
            node.mul = 1


class Fancy:
    def __init__(self):
        self.n = 0
        self.tree = SegmentTree()

    def append(self, val: int) -> None:
        self.n += 1
        self.tree.modify(self.n, self.n, 1, val)

    def addAll(self, inc: int) -> None:
        self.tree.modify(1, self.n, 1, inc)

    def multAll(self, m: int) -> None:
        self.tree.modify(1, self.n, m, 0)

    def getIndex(self, idx: int) -> int:
        # 下标越界返回 -1，否则单点查询 idx + 1
        return -1 if idx >= self.n else self.tree.query(idx + 1, idx + 1)
