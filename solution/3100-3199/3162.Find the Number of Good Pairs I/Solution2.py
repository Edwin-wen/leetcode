# ============================================================================
# 3162. 优质数对的总数 I - 方法二：哈希表 + 枚举倍数
#
# 【算法思路】
# 将整除条件 nums1[i] % (nums2[j] * k) == 0 转化为：nums1[i] 必须先被 k 整除，且商 nums1[i] / k 是 nums2[j] 的倍数。
# 用哈希表 cnt1 统计 nums1 中能被 k 整除的商 x / k 的频次，用 cnt2 统计 nums2 中各元素频次。
# 枚举 cnt2 中的每个键 x 及其所有不超过 max(cnt1) 的倍数 y，累加 cnt1[y] 后乘以 cnt2[x] 计入答案。
#
# 【图示推演】
# 以 nums1 = [1, 2, 4, 12], nums2 = [2, 4], k = 3 为例：
#   cnt1（除以 3 的商）= {4: 1}，mx = 4；cnt2 = {2: 1, 4: 1}
#   x = 2: 枚举倍数 y = 2, 4 -> s = cnt1[2] + cnt1[4] = 1 -> ans += 1 * 1
#   x = 4: 枚举倍数 y = 4    -> s = cnt1[4] = 1           -> ans += 1 * 1，总计 2。
#
# 【复杂度分析】
# 时间复杂度：O(n + m + (M / k) log(M / k))，其中 M 为 nums1 最大值，调和级数枚举倍数。
# 空间复杂度：O(n + m)，用于存储两个计数哈希表。
# ============================================================================

class Solution:
    def numberOfPairs(self, nums1: list[int], nums2: list[int], k: int) -> int:
        # 统计 nums1 中所有 k 的倍数除以 k 后的商频次
        cnt1 = Counter(x // k for x in nums1 if x % k == 0)
        if not cnt1:
            return 0
        cnt2 = Counter(nums2)
        ans = 0
        mx = max(cnt1)
        for x, v in cnt2.items():
            # 枚举 x 的所有倍数 y 并累加对应频次
            s = sum(cnt1[y] for y in range(x, mx + 1, x))
            ans += s * v
        return ans
