# ============================================================================
# 2818. 操作使得分最大 - 方法一：单调栈 + 排序贪心
#
# 【算法思路】
# 先通过试除法计算每个元素的质数分数（不同质因子的个数）。
# 使用单调栈求出每个位置 i 左侧第一个质数分数 >= f[i] 的位置 left[i]，以及右侧第一个质数分数 > f[i] 的位置 right[i]（保证质数分数相同时取最左下标）。
# 则 nums[i] 可作为最高质数分数被选中的子数组共有 cnt = (i - left[i]) * (right[i] - i) 个。将元素按数值降序排列，贪心地用快速幂累乘 nums[i]^min(cnt, k) 直至用完 k 次操作。
#
# 【图示推演】
# nums = [8, 3, 9, 3, 8], k = 2
# 质数分数均为 1 (8=2^3, 3=3, 9=3^2)
# 按数值降序首项为 nums[2] = 9: left[2]=1, right[2]=5 -> cnt = (2-1)*(5-2) = 3 >= k(2)
# 直接取 9^2 = 81 用尽 k=2 次操作，返回 81
#
# 【复杂度分析】
# 时间复杂度 O(n * sqrt(M) + n log n)，空间复杂度 O(n)，其中 n 为数组长度，M 为数组最大值。
# ============================================================================

def primeFactors(n):
    i = 2
    ans = set()
    while i * i <= n:
        while n % i == 0:
            ans.add(i)
            n //= i
        i += 1
    if n > 1:
        ans.add(n)
    return len(ans)


class Solution:
    def maximumScore(self, nums: list[int], k: int) -> int:
        mod = 10**9 + 7
        arr = [(i, primeFactors(x), x) for i, x in enumerate(nums)]
        n = len(nums)

        left = [-1] * n
        right = [n] * n
        stk = []
        for i, f, x in arr:
            # 单调栈寻找左侧第一个质数分数大于等于当前元素的位置
            while stk and stk[-1][0] < f:
                stk.pop()
            if stk:
                left[i] = stk[-1][1]
            stk.append((f, i))

        stk = []
        for i, f, x in arr[::-1]:
            # 单调栈寻找右侧第一个质数分数严格大于当前元素的位置
            while stk and stk[-1][0] <= f:
                stk.pop()
            if stk:
                right[i] = stk[-1][1]
            stk.append((f, i))

        # 按元素数值降序排序，优先使用数值更大的元素贡献乘积
        arr.sort(key=lambda x: -x[2])
        ans = 1
        for i, f, x in arr:
            l, r = left[i], right[i]
            # 计算 nums[i] 可主导的子数组总数 cnt，并用快速幂累乘
            cnt = (i - l) * (r - i)
            if cnt <= k:
                ans = ans * pow(x, cnt, mod) % mod
                k -= cnt
            else:
                ans = ans * pow(x, k, mod) % mod
                break
        return ans
