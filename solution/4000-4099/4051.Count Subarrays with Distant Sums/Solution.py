# ============================================================================
# 4051. 统计遥远子数组的数目 - 方法一：前缀和 + 树状数组
# 【算法思路】
# 利用补集思想：总非空子数组数为 n*(n+1)/2，统计不满足遥远条件的子数组，即 |s[R] - s[L] - goal| < k，等价于 s[L] 落在闭区间 [s[R] - goal - k + 1, s[R] - goal + k - 1]。
# 将前缀和数组排序用于离散化，从左到右枚举前缀和 v = s[R]：先用二分定位区间边界 [l, r]，在树状数组中查询已插入前缀和落在该区间内的数量并从答案中减去，再将 v 插入树状数组。
# 【图示推演】
# 示例: nums = [1, 2, 1], goal = 4, k = 1, 总子数组数 = 3*4/2 = 6
# 前缀和 s = [0, 1, 3, 4], 排序离散化 st = [0, 1, 3, 4]
# v=0: 查 [-4,-4] 得0, 插入0 | v=1: 查 [-3,-3] 得0, 插入1
# v=3: 查 [-1,-1] 得0, 插入3 | v=4: 查 [0,0] 得1 (s[0]=0), ans=6-1=5, 插入4
# 不遥远子数组仅 [1,2,1] (和为4, |4-4|=0<1), 最终返回 5
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
# ============================================================================

class BinaryIndexedTree:
    __slots__ = "n", "c"

    def __init__(self, n: int):
        self.n = n
        self.c = [0] * (n + 1)

    # 树状数组单点更新：沿 lowbit 向上累加
    def update(self, x: int, delta: int) -> None:
        while x <= self.n:
            self.c[x] += delta
            x += x & -x

    # 树状数组前缀查询：统计下标 1..x 的频次和
    def query(self, x: int) -> int:
        s = 0
        while x:
            s += self.c[x]
            x -= x & -x
        return s


class Solution:
    def distantSubarrays(self, nums: list[int], goal: int, k: int) -> int:
        s = list(accumulate(nums, initial=0))
        st = sorted(s)
        n = len(nums)
        # 初始化答案为全部非空子数组总数，采用补集计数
        ans = (1 + n) * n // 2
        bit = BinaryIndexedTree(len(st) + 1)
        for v in s:
            a = v - goal - k + 1
            b = v - goal + k - 1

            # 二分定位闭区间 [a, b] 在排序数组 st 中的树状数组范围
            l = bisect_left(st, a) + 1
            r = bisect_left(st, b + 1)
            if l <= r:
                # 减去已出现且落入不遥远区间的前缀和个数
                ans -= bit.query(r) - bit.query(l - 1)
            # 将当前前缀和 v 插入树状数组
            bit.update(bisect_left(st, v) + 1, 1)
        return ans
