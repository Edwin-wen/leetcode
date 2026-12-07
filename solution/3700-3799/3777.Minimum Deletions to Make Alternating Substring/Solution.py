# ============================================================================
# 3777. 使子字符串变交替的最少删除次数 - 方法一：树状数组
# 【算法思路】
# 子串 s[l..r] 变为交替串所需的最少删除次数，等于区间内相邻字符相等的对数。
# 构造辅助数组 nums，其中 nums[i] = 1 表示 s[i] == s[i-1]（i >= 1），否则为 0；用树状数组维护 nums 的前缀和。
# 单点翻转 s[j] 时，仅会改变 j 与 j-1、j+1 与 j 的相等关系，因此翻转 nums[j] 和 nums[j+1] 并在树状数组中做单点增量更新；区间查询直接返回 [l+1, r] 的区间和。
# 【图示推演】
# 以 s = 「ABA」, queries = [[2,1,2], [1,1], [2,0,2]] 为例：
# 初始 nums = [0, 0, 0]（无相邻相等）
# 查询 [2, 1, 2]: sum(nums[2..2]) = 0
# 修改 [1, 1]: s 变为 「AAA」，翻转 nums[1] 和 nums[2] -> nums = [0, 1, 1]
# 查询 [2, 0, 2]: sum(nums[1..2]) = 1 + 1 = 2
# 【复杂度分析】
# 时间复杂度：O((n + q) log n)，建树和每次修改/查询均为 O(log n)，其中 n 为字符串长度，q 为查询次数。
# 空间复杂度：O(n)，用于存储辅助数组 nums 和树状数组。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    # 树状数组单点增量更新
    def update(self, x: int, delta: int) -> None:
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    def query(self, x: int) -> int:
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def minDeletions(self, s: str, queries: list[list[int]]) -> list[int]:
        n = len(s)
        nums = [0] * n
        bit = BinaryIndexedTree(n)
        for i in range(1, n):
            # 统计初始相邻相等位置并更新树状数组
            nums[i] = int(s[i] == s[i - 1])
            if nums[i]:
                bit.update(i + 1, 1)
        ans = []
        for q in queries:
            if q[0] == 1:
                j = q[1]
                # 翻转 s[j] 时翻转 nums[j] 并同步更新树状数组
                delta = (nums[j] ^ 1) - nums[j]
                nums[j] ^= 1
                bit.update(j + 1, delta)
                if j + 1 < n:
                    delta = (nums[j + 1] ^ 1) - nums[j + 1]
                    nums[j + 1] ^= 1
                    bit.update(j + 2, delta)
            else:
                _, l, r = q
                # 区间 [l+1, r] 的和即为变为交替子串的最少删除次数
                ans.append(bit.query(r + 1) - bit.query(l + 1))
        return ans
