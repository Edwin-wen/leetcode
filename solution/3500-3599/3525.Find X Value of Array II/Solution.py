# ============================================================================
# 3525. 求出数组的 X 值 II - 方法一：线段树
# 【算法思路】
# 每次查询先持久化修改 nums[index] = value，再强制移除前缀 nums[0..start-1]，之后可移除任意后缀，因此等价于统计区间 [start, n-1] 中有多少非空前缀的乘积模 k 等于 x。
# 由于 k <= 5 且支持单点修改与区间查询，使用线段树维护每个区间的信息：prod 表示整个区间的元素乘积模 k，cnt[r] 表示该区间内乘积模 k 为 r 的非空前缀个数。
# 合并左右子区间 a 和 b 时：c.prod = (a.prod * b.prod) % k；左区间前缀直接继承 a.cnt，跨过左区间到达右区间的前缀则将 b.cnt[r] 累加到 c.cnt[(a.prod * r) % k]。
# 【图示推演】
# 设 k = 3，左区间 a = [1, 2] (prod=2, cnt=[0,1,1])，右区间 b = [2, 4] (prod=2, cnt=[0,0,2])：
# 1. 合并整段乘积：c.prod = (2 * 2) % 3 = 1
# 2. 继承左段前缀：c.cnt = [0, 1, 1]
# 3. 合并右段前缀：r=2 时 (2 * 2) % 3 = 1，c.cnt[1] += b.cnt[2](2) -> c.cnt = [0, 3, 1]
# 4. 查询 [start+1, n] 后直接读取返回结点的 cnt[x] 即可
# 【复杂度分析】
# 时间复杂度：O((n + q) * k * log n)，建树 O(n * k)，每次修改与查询耗时 O(k * log n)。
# 空间复杂度：O(n * k)，线段树节点数组占用 4n 个节点。
# ============================================================================

class Node:
    __slots__ = "l", "r", "prod", "cnt"

    def __init__(self, l: int, r: int, k: int):
        self.l = l
        self.r = r
        self.prod = 1
        self.cnt = [0] * k


class SegmentTree:
    __slots__ = "k", "tr"

    def __init__(self, nums: list[int], k: int):
        self.k = k
        n = len(nums)
        self.tr = [None] * (n << 2)
        self.build(1, 1, n, nums)

    # 合并左右子节点，计算新整段乘积并映射累加右段前缀计数
    def merge(self, a: Node, b: Node) -> tuple[int, list[int]]:
        k = self.k
        prod = a.prod * b.prod % k
        cnt = a.cnt[:]
        for r, c in enumerate(b.cnt):
            # 右段前缀乘上左段总乘积 a.prod 后更新到对应余数槽位
            cnt[a.prod * r % k] += c
        return prod, cnt

    def pushup(self, u: int):
        prod, cnt = self.merge(self.tr[u << 1], self.tr[u << 1 | 1])
        self.tr[u].prod = prod
        self.tr[u].cnt = cnt

    def build(self, u: int, l: int, r: int, nums: list[int]):
        self.tr[u] = Node(l, r, self.k)
        if l == r:
            v = nums[l - 1] % self.k
            self.tr[u].prod = v
            self.tr[u].cnt[v] = 1
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid, nums)
        self.build(u << 1 | 1, mid + 1, r, nums)
        self.pushup(u)

    def modify(self, u: int, x: int, v: int):
        if self.tr[u].l == self.tr[u].r:
            # 单点更新叶子节点的 prod 与 cnt 数组
            v %= self.k
            self.tr[u].prod = v
            self.tr[u].cnt = [0] * self.k
            self.tr[u].cnt[v] = 1
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def query(self, u: int, l: int, r: int) -> Node:
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u]
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if r <= mid:
            return self.query(u << 1, l, r)
        if l > mid:
            return self.query(u << 1 | 1, l, r)
        left = self.query(u << 1, l, r)
        right = self.query(u << 1 | 1, l, r)
        prod, cnt = self.merge(left, right)
        res = Node(0, 0, self.k)
        res.prod = prod
        res.cnt = cnt
        return res


class Solution:
    def resultArray(
        self, nums: list[int], k: int, queries: list[list[int]]
    ) -> list[int]:
        n = len(nums)
        tree = SegmentTree(nums, k)
        ans = []
        for idx, val, start, x in queries:
            tree.modify(1, idx + 1, val)
            # 查询 [start+1, n] 区间并取出余数 x 的前缀个数
            ans.append(tree.query(1, start + 1, n).cnt[x])
        return ans
