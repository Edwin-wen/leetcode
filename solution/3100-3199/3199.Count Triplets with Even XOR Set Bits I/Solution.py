# ============================================================================
# 3199. 用偶数异或设置位计数三元组 I - 方法一：位运算
#
# 【算法思路】
# 任意两个数按位异或时，每消除一对同为 1 的位都会减少 2 个 1，因此 popcount(x ^ y) ≡ popcount(x) + popcount(y) (mod 2)。
# 同理，a[i] ^ b[j] ^ c[k] 有偶数个 1，当且仅当三者二进制中 1 的个数奇偶性之和为偶数。
# 分别统计数组 a、b、c 中 1 的个数为偶数和奇数的元素数量 cnt1、cnt2、cnt3，再枚举 (i, j, k) ∈ {0, 1}^3，若 (i + j + k) % 2 == 0 则累加 cnt1[i] * cnt2[j] * cnt3[k]。
#
# 【图示推演】
# 以 a = [1, 1], b = [2, 3], c = [1, 5] 为例：
#   popcount 奇偶统计: cnt1=[0, 2], cnt2=[1, 1], cnt3=[1, 1]
#   满足 i+j+k 为偶数的奇偶组合 (i,j,k) 有 (0,0,0), (0,1,1), (1,0,1), (1,1,0)
#   累加: 0*1*1 + 0*1*1 + 2*1*1 + 2*1*1 = 4
#
# 【复杂度分析】
# 时间复杂度：O(|a| + |b| + |c|)，空间复杂度：O(1)。
# ============================================================================

class Solution:
    def tripletCount(self, a: list[int], b: list[int], c: list[int]) -> int:
        # 分别统计三个数组中元素二进制 1 个数的奇偶频次
        cnt1 = Counter(x.bit_count() & 1 for x in a)
        cnt2 = Counter(x.bit_count() & 1 for x in b)
        cnt3 = Counter(x.bit_count() & 1 for x in c)
        ans = 0
        for i in range(2):
            for j in range(2):
                for k in range(2):
                    if (i + j + k) & 1 ^ 1:
                        # 奇偶性之和为偶数时累加三个桶的乘积
                        ans += cnt1[i] * cnt2[j] * cnt3[k]
        return ans
