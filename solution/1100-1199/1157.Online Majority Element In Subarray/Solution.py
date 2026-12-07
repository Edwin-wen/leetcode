# ============================================================================
# 1157. 子数组中占绝大多数的元素 - 方法一：线段树 + 摩尔投票 + 二分查找
# 【题目描述】
# 设计一个数据结构，有效地找到给定子数组的 多数元素 。
#
# 子数组的 多数元素 是在子数组中出现 threshold 次数或次数以上的元素。
#
# 实现 MajorityChecker 类:
#
# - MajorityChecker(int[] arr) 会用给定的数组 arr 对 MajorityChecker 初始化。
#
# - int query(int left, int right, int threshold) 返回子数组中的元素 arr[left...right] 至少出现 threshold 次数，如果不存在这样的元素则返回 -1。
#
# 示例 1：
#
# 输入:
# ["MajorityChecker", "query", "query", "query"]
# [[[1, 1, 2, 2, 1, 1]], [0, 5, 4], [0, 3, 3], [2, 3, 2]]
# 输出：
# [null, 1, -1, 2]
#
# 解释：
# MajorityChecker majorityChecker = new MajorityChecker([1,1,2,2,1,1]);
# majorityChecker.query(0,5,4); // 返回 1
# majorityChecker.query(0,3,3); // 返回 -1
# majorityChecker.query(2,3,2); // 返回 2
#
# 提示：
#
# - 1 <= arr.length <= 2 * 10^4
#
# - 1 <= arr[i] <= 2 * 10^4
#
# - 0 <= left <= right < arr.length
#
# - threshold <= right - left + 1
#
# - 2 * threshold > right - left + 1
#
# - 调用 query 的次数最多为 10^4
#
# 【算法思路】
# 摩尔投票满足结合律：若两子区间的候选众数相同则票数相加，不同则票数相减并保留票数较大者。因此可用线段树维护任意区间的摩尔投票候选众数 x。
# 同时用哈希表 d 记录每个值的所有有序下标；查询 [left, right] 时，先在线段树中查出唯一可能的候选众数 x，再在 d[x] 上二分统计其在 [left, right] 内的真实出现次数并与 threshold 比较。
# 【图示推演】
# 以 arr = [1, 1, 2, 2, 1, 1], query(0, 5, 4) 为例：
#   线段树左半 [1,1,2] -> (1, 1)，右半 [2,1,1] -> (1, 1)
#   合并得候选众数 x = 1（票数 2）
#   在 d[1] = [0, 1, 4, 5] 中二分 [0, 5] 范围内下标个数 = 4 >= 4 -> 返回 1。
# 【复杂度分析】
# 时间复杂度：初始化 O(n)，单次查询 O(log n)；空间复杂度：O(n)。
# ============================================================================

class Node:
    __slots__ = ("l", "r", "x", "cnt")

    def __init__(self):
        self.l = self.r = 0
        self.x = self.cnt = 0


class SegmentTree:
    def __init__(self, nums):
        self.nums = nums
        n = len(nums)
        self.tr = [Node() for _ in range(n << 2)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l, self.tr[u].r = l, r
        if l == r:
            self.tr[u].x = self.nums[l - 1]
            self.tr[u].cnt = 1
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)
        self.pushup(u)

    def query(self, u, l, r):
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].x, self.tr[u].cnt
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if r <= mid:
            return self.query(u << 1, l, r)
        if l > mid:
            return self.query(u << 1 | 1, l, r)
        x1, cnt1 = self.query(u << 1, l, r)
        x2, cnt2 = self.query(u << 1 | 1, l, r)
        # 跨区间查询时按摩尔投票规则合并候选众数
        if x1 == x2:
            return x1, cnt1 + cnt2
        if cnt1 >= cnt2:
            return x1, cnt1 - cnt2
        else:
            return x2, cnt2 - cnt1

    def pushup(self, u):
        # pushup 合并左右子区间的候选众数与净票数
        if self.tr[u << 1].x == self.tr[u << 1 | 1].x:
            self.tr[u].x = self.tr[u << 1].x
            self.tr[u].cnt = self.tr[u << 1].cnt + self.tr[u << 1 | 1].cnt
        elif self.tr[u << 1].cnt >= self.tr[u << 1 | 1].cnt:
            self.tr[u].x = self.tr[u << 1].x
            self.tr[u].cnt = self.tr[u << 1].cnt - self.tr[u << 1 | 1].cnt
        else:
            self.tr[u].x = self.tr[u << 1 | 1].x
            self.tr[u].cnt = self.tr[u << 1 | 1].cnt - self.tr[u << 1].cnt


class MajorityChecker:
    def __init__(self, arr: list[int]):
        self.tree = SegmentTree(arr)
        self.d = defaultdict(list)
        for i, x in enumerate(arr):
            self.d[x].append(i)

    def query(self, left: int, right: int, threshold: int) -> int:
        # 线段树查询候选众数 x
        x, _ = self.tree.query(1, left + 1, right + 1)
        # 在 d[x] 中二分统计 [left, right] 区间内的出现次数
        l = bisect_left(self.d[x], left)
        r = bisect_left(self.d[x], right + 1)
        return x if r - l >= threshold else -1


# Your MajorityChecker object will be instantiated and called as such:
# obj = MajorityChecker(arr)
# param_1 = obj.query(left,right,threshold)
