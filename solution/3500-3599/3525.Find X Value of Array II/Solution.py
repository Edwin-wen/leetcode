# ============================================================================
# 3525. 求出数组的 X 值 II - 方法一：线段树
# 【题目描述】
# 给你一个由 正整数 组成的数组 nums 和一个 正整数 k。同时给你一个二维数组 queries，其中 queries[i] = [index_i, value_i, start_i, x_i]。
#
# 你可以对 nums 执行 一次 操作，移除 nums 的任意 后缀 ，使得 nums 仍然非空。
#
# 给定一个 x，nums 的 x值 定义为执行以上操作后剩余元素的 乘积 除以 k 的 余数 为 x 的方案数。
#
# 对于 queries 中的每个查询，你需要执行以下操作，然后确定 x_i 对应的 nums 的 x值：
#
# - 将 nums[index_i] 更新为 value_i。仅这个更改在接下来的所有查询中保留。
#
# - 移除 前缀 nums[0..(start_i - 1)]（nums[0..(-1)] 表示 空前缀 ）。
#
# 返回一个长度为 queries.length 的数组 result，其中 result[i] 是第 i 个查询的答案。
#
# 数组的一个 前缀 是从数组开始位置到任意位置的子数组。
#
# 数组的一个 后缀 是从数组中任意位置开始直到结束的子数组。
#
# 子数组 是数组中一段连续的元素序列。
#
# 注意：操作中所选的前缀或后缀可以是 空的 。
#
# 注意：x值在本题中与问题 I 有不同的定义。
#
# 示例 1：
#
# 输入： nums = [1,2,3,4,5], k = 3, queries = [[2,2,0,2],[3,3,3,0],[0,1,0,1]]
#
# 输出： [2,2,2]
#
# 解释：
#
# - 对于查询 0，nums 变为 [1, 2, 2, 4, 5] 。移除空前缀后，可选操作包括：
#
# - 移除后缀 [2, 4, 5] ，nums 变为 [1, 2]。
#
# - 不移除任何后缀。nums 保持为 [1, 2, 2, 4, 5]，乘积为 80，对 3 取余为 2。
#
# - 对于查询 1，nums 变为 [1, 2, 2, 3, 5] 。移除前缀 [1, 2, 2] 后，可选操作包括：
#
# - 不移除任何后缀，nums 为 [3, 5]。
#
# - 移除后缀 [5] ，nums 为 [3]。
#
# - 对于查询 2，nums 保持为 [1, 2, 2, 3, 5] 。移除空前缀后。可选操作包括：
#
# - 移除后缀 [2, 2, 3, 5]。nums 为 [1]。
#
# - 移除后缀 [3, 5]。nums 为 [1, 2, 2]。
#
# 示例 2：
#
# 输入： nums = [1,2,4,8,16,32], k = 4, queries = [[0,2,0,2],[0,2,0,1]]
#
# 输出： [1,0]
#
# 解释：
#
# - 对于查询 0，nums 变为 [2, 2, 4, 8, 16, 32]。唯一可行的操作是：
#
# - 移除后缀 [2, 4, 8, 16, 32]。
#
# - 对于查询 1，nums 仍为 [2, 2, 4, 8, 16, 32]。没有任何操作能使余数为 1。
#
# 示例 3：
#
# 输入： nums = [1,1,2,1,1], k = 2, queries = [[2,1,0,1]]
#
# 输出： [5]
#
# 提示：
#
# - 1 <= nums[i] <= 10^9
#
# - 1 <= nums.length <= 10^5
#
# - 1 <= k <= 5
#
# - 1 <= queries.length <= 2 * 10^4
#
# - queries[i] == [index_i, value_i, start_i, x_i]
#
# - 0 <= index_i <= nums.length - 1
#
# - 1 <= value_i <= 10^9
#
# - 0 <= start_i <= nums.length - 1
#
# - 0 <= x_i <= k - 1
#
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
