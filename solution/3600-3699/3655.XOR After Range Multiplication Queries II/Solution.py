# ============================================================================
# 3655. 区间乘法查询后的异或 II - 方法一：根号分治 + 乘法差分
# 【算法思路】
# 设阈值 B = floor(sqrt(n)) + 1，对查询按步长 k 根号分治：当 k > B 时，单次查询最多涉及 n / B = O(sqrt(n)) 个元素，直接暴力模拟更新。
# 当 k <= B 时，同一 (k, res = l % k) 对应的下标构成等差数列，在离散位置 t1 = (l - res) / k 处记录乘 v 事件，在 t2 + 1 处记录乘 v 的模逆元（费马小定理快速幂）事件形成乘法差分；最后对每个 (k, res) 排序合并同位置事件，扫描等差数列将前缀乘积施加到 nums，最后求全数组异或和。
# 【图示推演】
# 根号分治（B = sqrt(n) + 1）：
#   k > B  -> 直接步长 k 暴力乘 v，单次 O(sqrt(n))
#   k <= B -> 按 (k, res=l%k) 写入乘法差分事件：(t1, *v) 与 (t2+1, *inv(v))
#   合并排序后扫等差数列 idx = res + t*k，维护前缀积 cur 更新 nums[idx]，最后求异或
# 【复杂度分析】
# 时间复杂度：O((n + q) * sqrt(n) + q log q)，其中 n 为数组长度、q 为查询数；空间复杂度：O(n + q)。
# ============================================================================

class Solution:
    def xorAfterQueries(self, nums: list[int], queries: list[list[int]]) -> int:
        MOD = 1_000_000_007
        n = len(nums)
        # 设定根号分治阈值 B = isqrt(n) + 1
        B = int(math.isqrt(n)) + 1

        # events[k][res] = list of (t, v)
        events = [[[] for _ in range(k)] for k in range(B + 1)]

        for l, r, k, v in queries:
            # 大步长 k > B 直接暴力模拟，单次至多操作 O(sqrt(n)) 个元素
            if k > B:
                for idx in range(l, r + 1, k):
                    nums[idx] = nums[idx] * v % MOD
            else:
                res = l % k
                t1 = (l - res) // k
                t2 = (r - res) // k
                events[k][res].append((t1, v))

                if t2 + 1 <= (n - 1 - res) // k:
                    # 小步长在右端之后乘以 v 的模逆元，构成区间乘法差分
                    invv = pow(v, MOD - 2, MOD)
                    events[k][res].append((t2 + 1, invv))

        for k in range(1, B + 1):
            for res in range(k):
                ev = events[k][res]
                if not ev:
                    continue

                ev.sort()
                comp = []
                for t, val in ev:
                    if comp and comp[-1][0] == t:
                        comp[-1] = (t, comp[-1][1] * val % MOD)
                    else:
                        comp.append([t, val])

                cur = 1
                ptr = 0
                t = 0
                idx = res
                while idx < n:
                    # 沿等差数列扫描并维护前缀乘积 cur，批量更新 nums[idx]
                    while ptr < len(comp) and comp[ptr][0] == t:
                        cur = cur * comp[ptr][1] % MOD
                        ptr += 1
                    nums[idx] = nums[idx] * cur % MOD
                    idx += k
                    t += 1

        xr = 0
        for x in nums:
            xr ^= x
        return xr
