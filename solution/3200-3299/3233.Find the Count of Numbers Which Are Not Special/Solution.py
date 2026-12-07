# ============================================================================
# 3233. 统计不是特殊数字的数字数量 - 方法一：数学
# 【算法思路】
# 恰有两个真因数等价于共有三个正因数，只有质数的平方 p^2 满足该性质（因数为 1, p, p^2）。
# 利用埃氏筛预处理 31623（即 ceil(sqrt(10^9))）以内的所有质数，统计区间 [ceil(sqrt(l)), floor(sqrt(r))] 内的质数个数 cnt，用区间总长度减去 cnt 即为答案。
# 【图示推演】
# 示例: l = 4, r = 16
# lo = ceil(sqrt(4)) = 2, hi = floor(sqrt(16)) = 4
# 区间 [2, 4] 内的质数: 2, 3 -> cnt = 2 (对应特殊数字 4, 9)
# 非特殊数字数量 = (16 - 4 + 1) - 2 = 11
# 【复杂度分析】
# 时间复杂度 O(sqrt(m) log log sqrt(m) + sqrt(r) - sqrt(l))，空间复杂度 O(sqrt(m))，其中 m = 10^9。
# ============================================================================

m = 31623
primes = [True] * (m + 1)
primes[0] = primes[1] = False
# 埃氏筛预处理 sqrt(10^9) 以内的质数标记表
for i in range(2, m + 1):
    if primes[i]:
        for j in range(i + i, m + 1, i):
            primes[j] = False


class Solution:
    def nonSpecialCount(self, l: int, r: int) -> int:
        lo = ceil(sqrt(l))
        hi = floor(sqrt(r))
        # 统计区间 [lo, hi] 内的质数个数并从总长度中扣除
        cnt = sum(primes[i] for i in range(lo, hi + 1))
        return r - l + 1 - cnt
