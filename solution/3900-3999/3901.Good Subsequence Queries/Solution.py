# ============================================================================
# 3901. 好子序列查询 - 方法一：线段树 + GCD
# 【算法思路】
# 只有 p 的倍数才能进入 GCD 恰为 p 的子序列。用线段树维护每个位置的值：若 nums[i] 是 p 的倍数则存 nums[i]，否则存 0（gcd(x, 0) = x），同时维护 p 的倍数个数 cnt。
# 每次单点更新后，若根节点全局 GCD 不等于 p 则无解；若等于 p 且 cnt < n（直接取全部 p 的倍数）或 n > 6（因值域内最多 6 个不同质因子，必可删去 1 个元素仍保持 GCD 为 p）则必有解；仅当 cnt == n 且 n <= 6 时枚举删除一个位置并用线段树查询左右区间 GCD 合并判断。
# 【图示推演】
# 以 nums = [4, 8, 12, 16], p = 2, queries = [[0, 3], [2, 6]] 为例：
#   查询 [0, 3]：nums 变为 [3, 8, 12, 16]，线段树存 [0, 8, 12, 16]，根 GCD = 4 != 2 -> 否
#   查询 [2, 6]：nums 变为 [3, 8, 6, 16]，线段树存 [0, 8, 6, 16]，根 GCD = 2 且 cnt = 3 < 4 -> 是
#   累计满足条件的查询次数为 1
# 【复杂度分析】
# 时间复杂度：O((n + q) log n)，空间复杂度：O(n)。
# ============================================================================

class Node:
    __slots__ = "l", "r", "g"

    def __init__(self, l: int, r: int):
        self.l = l
        self.r = r
        self.g = 0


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

    def pushup(self, u: int):
        # 向上合并左右子区间的 GCD
        self.tr[u].g = gcd(self.tr[u << 1].g, self.tr[u << 1 | 1].g)

    def modify(self, u: int, x: int, v: int):
        if self.tr[u].l == self.tr[u].r:
            self.tr[u].g = v
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def query(self, u: int, l: int, r: int) -> int:
        if l > r:
            return 0
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].g
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if r <= mid:
            return self.query(u << 1, l, r)
        if l > mid:
            return self.query(u << 1 | 1, l, r)
        return gcd(self.query(u << 1, l, mid), self.query(u << 1 | 1, mid + 1, r))


class Solution:
    def countGoodSubseq(self, nums: list[int], p: int, queries: list[list[int]]) -> int:
        n = len(nums)
        tree = SegmentTree(n)
        cnt = 0

        for i, x in enumerate(nums, 1):
            # 仅将 p 的倍数写入线段树，非倍数位置保持为 0
            if x % p == 0:
                tree.modify(1, i, x)
                cnt += 1

        ans = 0
        for idx, val in queries:
            if nums[idx] % p == 0:
                tree.modify(1, idx + 1, 0)
                cnt -= 1
            if val % p == 0:
                tree.modify(1, idx + 1, val)
                cnt += 1
            nums[idx] = val

            if tree.tr[1].g != p:
                continue

            # 全局 GCD 为 p 时，若非全为倍数或 n > 6 则必存在长度 < n 的好子序列
            if cnt < n or n > 6:
                ans += 1
                continue

            for i in range(1, n + 1):
                left_g = tree.query(1, 1, i - 1)
                right_g = tree.query(1, i + 1, n)
                # 当 n <= 6 且全为 p 的倍数时，枚举删除位置 i 并合并左右区间 GCD 校验
                if gcd(left_g, right_g) == p:
                    ans += 1
                    break

        return ans
