# ============================================================================
# 3312. 查询排序后的最大公约数 - 方法一：预处理 + 前缀和 + 二分查找
# 【算法思路】
# 令 mx = max(nums)，先统计每个数的频次 cnt[x]。倒序枚举公约数 i（从 mx 到 1）：累加所有 i 的倍数的总频次 v，则最大公约数为 i 的倍数的数对共有 v * (v - 1) / 2 对；再容斥减去 cntG[2i], cntG[3i], ...，即得最大公约数恰好为 i 的数对个数 cntG[i]。
# 对 cntG 求前缀和后，cntG[i] 表示所有 GCD <= i 的数对总数。对每个查询 q，二分查找第一个严格大于 q 的位置（upper_bound / bisect_right）即为排序后第 q 个数对的 GCD。
# 【图示推演】
# nums = [2, 3, 4], mx = 4, cnt = {2:1, 3:1, 4:1}
# 倒序容斥: i=4 -> v=1, cntG[4]=0; i=3 -> v=1, cntG[3]=0; i=2 -> v=2, cntG[2]=1; i=1 -> v=3, cntG[1]=3-1=2
# 前缀和 cntG = [0, 2, 3, 3, 3]
# queries = [0, 2, 2] -> upper_bound(0)=1, upper_bound(2)=2, upper_bound(2)=2 => [1, 2, 2]
# 【复杂度分析】
# 时间复杂度：O(n + (M + q) log M)，其中 n = len(nums)，M = max(nums)，q = len(queries)，调和级数枚举为 O(M log M)。
# 空间复杂度：O(M)，用于存储频次数组 cnt 和 GCD 计数数组 cntG。
# ============================================================================

class Solution:
    def gcdValues(self, nums: list[int], queries: list[int]) -> list[int]:
        mx = max(nums)
        cnt = Counter(nums)
        cnt_g = [0] * (mx + 1)
        # 倒序枚举 i，用倍数对数 C(v, 2) 减去 2i, 3i, ... 的计数得到恰好为 i 的对数
        for i in range(mx, 0, -1):
            v = 0
            for j in range(i, mx + 1, i):
                v += cnt[j]
                cnt_g[i] -= cnt_g[j]
            cnt_g[i] += v * (v - 1) // 2
        s = list(accumulate(cnt_g))
        # 对前缀和数组二分查找第一个 > q 的下标即为答案
        return [bisect_right(s, q) for q in queries]
