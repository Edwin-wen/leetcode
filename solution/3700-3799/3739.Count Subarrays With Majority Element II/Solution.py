# ============================================================================
# 3739. 统计主要元素子数组数目 II - 方法一：树状数组
#
# 【算法思路】
# 将等于 target 的元素映射为 +1，其余元素映射为 -1，则 target 是子数组主要元素等价于该子数组元素和 > 0。
# 设前缀和为 s[i]，以右端点 i 结尾的合法子数组数量，等于此前出现过且满足 s[j] < s[i] 的前缀和个数。
# 由于前缀和范围在 [-n, n]，将其整体右移 n + 1 映射到 [1, 2n + 1]，
# 使用树状数组动态维护各前缀和的出现次数，每次先查询 query(s - 1) 累加答案，再 update(s, 1)。
#
# 【图示推演】
# 以 nums = [1, 2, 2, 3], target = 2 (n = 4, 偏移 +5) 为例：
# 初始: s = 5, BIT 插入 5
# x=1(-1): s = 4, query(3)=0, 插入 4
# x=2(+1): s = 5, query(4)=1, 插入 5  (ans=1)
# x=2(+1): s = 6, query(5)=3, 插入 6  (ans=4)
# x=3(-1): s = 5, query(4)=1, 插入 5  (ans=5) -> 返回 5。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，遍历数组 n 次，每次树状数组查询与更新均为 O(log n)。
# 空间复杂度：O(n)，树状数组长度为 2n + 2。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    def update(self, x: int, delta: int) -> None:
        # 沿 lowbit 向上更新树状数组节点
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        # 沿 lowbit 向下累加前缀频次
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def countMajoritySubarrays(self, nums: list[int], target: int) -> int:
        n = len(nums)
        tree = BinaryIndexedTree(n * 2 + 1)
        # 前缀和偏移 n + 1，使最小前缀和 -n 对应下标 1
        s = n + 1
        tree.update(s, 1)
        ans = 0
        for x in nums:
            s += 1 if x == target else -1
            # 查询严格小于当前前缀和 s 的个数并累加到答案
            ans += tree.query(s - 1)
            tree.update(s, 1)
        return ans
