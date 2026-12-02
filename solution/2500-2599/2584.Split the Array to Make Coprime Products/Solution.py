# ============================================================================
# 2584. 分割数组使乘积互质 - 方法一：质因数分解
#
# 【算法思路】
# 1. 前缀乘积与后缀乘积互质，等价于左右两部分没有任何公共质因子，即每个质因子首次出现与末次出现必须位于分割点同侧。
# 2. 对每个 nums[i] 做试除质因数分解，用哈希表 first 记录每个质因子首次出现的下标，同时用数组 last[first[p]] 记录该起始位置必须延伸覆盖的最右下标。
# 3. 从左向右扫描 last 并维护当前区间覆盖的最右边界 mx；一旦出现 mx < i，说明 [0..mx] 内的所有质因子均未在右侧再出现，mx 即为最小有效分割下标。
#
# 【图示推演】
# 示例: nums = [4, 7, 8, 15, 3, 5]
# 质因子首末位置: 2->[0,2], 7->[1,1], 3->[3,4], 5->[3,5]
# last = [2, 1, 2, 5, 4, 5]
# i=0: mx=2 -> i=1: mx=2 -> i=2: mx=2 -> i=3: mx=2 < 3，返回 2
#
# 【复杂度分析】
# 时间复杂度：O(n * sqrt(M))，空间复杂度：O(n + M / log M)，其中 M = max(nums)。
# ============================================================================

class Solution:
    def findValidSplit(self, nums: list[int]) -> int:
        # 记录每个质因子首次出现的下标
        first = {}
        n = len(nums)
        # 初始化每个位置至少覆盖到自身
        last = list(range(n))
        for i, x in enumerate(nums):
            j = 2
            while j <= x // j:
                if x % j == 0:
                    if j in first:
                        # 更新该质因子首次出现位置对应的最右覆盖边界
                        last[first[j]] = i
                    else:
                        first[j] = i
                    while x % j == 0:
                        x //= j
                j += 1
            if x > 1:
                if x in first:
                    last[first[x]] = i
                else:
                    first[x] = i
        mx = last[0]
        for i, x in enumerate(last):
            # 当前覆盖最右边界小于 i，说明可在 mx 处切分
            if mx < i:
                return mx
            mx = max(mx, x)
        return -1
