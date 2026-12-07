# ============================================================================
# 3896. 将数组转换为交替质数数组的最少操作次数 - 方法一：预处理 + 二分查找
# 【算法思路】
# 使用埃拉托斯特尼筛法预处理 200000 以内的质数标记数组 isPrime 与有序质数表 primes，确保 nums[i] <= 10^5 向上抬升后仍在表内。
# 遍历数组：偶数下标需要变为质数，在 primes 中二分查找首个 >= x 的质数并累加差值；奇数下标需要变为非质数，若 x 为质数，则 x == 2 需加 2 变为 4，其余奇质数只需加 1 即变为偶合数。
# 【图示推演】
# 以 nums = [1, 2, 3, 4] 为例：
#   i=0(偶), x=1: 首个 >=1 的质数是 2 -> 操作 +1
#   i=1(奇), x=2: 2 是质数且 2+1=3 仍为质数 -> 需加 2 变为 4，操作 +2
#   i=2(偶), x=3(质数) +0；i=3(奇), x=4(非质数) +0 -> 总操作数 3
# 【复杂度分析】
# 时间复杂度：预处理 O(M log log M)，单次查询 O(n log P)；空间复杂度：O(M)，其中 M = 200000，P 为质数个数。
# ============================================================================

MX = 200000
is_prime = [True] * (MX + 1)
is_prime[0] = is_prime[1] = False

for i in range(2, int(MX**0.5) + 1):
    if is_prime[i]:
        # 埃氏筛预处理 200000 以内的质数标记数组
        for j in range(i * i, MX + 1, i):
            is_prime[j] = False

primes = [i for i in range(2, MX + 1) if is_prime[i]]


class Solution:
    def minOperations(self, nums: list[int]) -> int:
        ans = 0
        for i, x in enumerate(nums):
            if i % 2 == 0:
                # 偶数下标二分查找首个不小于 x 的质数并累加增量
                j = bisect_left(primes, x)
                ans += primes[j] - x
            else:
                if is_prime[x]:
                    # 奇数下标若为质数，2 需加 2 变 4，其余质数加 1 即可变为合数
                    ans += 2 if x == 2 else 1
        return ans
