# ============================================================================
# 1711. 大餐计数 - 方法一：哈希表 + 枚举二的幂
# 【算法思路】
# 数组中元素最大值为 M <= 2^20，因此两数之和的最大值为 2M <= 2^21，可能的 2 的幂至多 22 个。
# 边遍历数组边用哈希表 cnt 记录已出现元素的频次：对当前元素 d，枚举不超过 2M 的所有 2 的幂 s，将 cnt[s - d] 累加到答案（仅与左侧配对避免重复），再将 cnt[d] 加 1。
# 【图示推演】
# 以 deliciousness = [1, 3, 5, 7] 为例，mx = 14：
# d=1: 查无 -> cnt={1:1}
# d=3: s=4 查 cnt[1]=1 -> ans=1, cnt={1:1, 3:1}
# d=5: s=8 查 cnt[3]=1 -> ans=2, cnt={1:1, 3:1, 5:1}
# d=7: s=8 查 cnt[1]=1 -> ans=3
# 【复杂度分析】
# 时间复杂度：O(n log M)；空间复杂度：O(n)，其中 n 为数组长度，M = max(deliciousness)。
# ============================================================================

class Solution:
    def countPairs(self, deliciousness: list[int]) -> int:
        mod = 10**9 + 7
        mx = max(deliciousness) << 1
        cnt = Counter()
        ans = 0
        for d in deliciousness:
            s = 1
            while s <= mx:
                # 累加左侧已出现的补数 s - d 的频次并取模
                ans = (ans + cnt[s - d]) % mod
                s <<= 1
            # 将当前元素 d 写入频次表供后续配对
            cnt[d] += 1
        return ans
