# ============================================================================
# 2845. 统计趣味子数组的数目 - 方法一：哈希表 + 前缀和
#
# 【算法思路】
# 将原数组映射为 0-1 数组 arr：若 nums[i] % modulo == k 则 arr[i] = 1，否则为 0。
# 子数组 [l, r] 是趣味子数组等价于前缀和满足 (s[r] - s[l-1]) % modulo == k，即 s[l-1] % modulo == (s[r] - k + modulo) % modulo。
# 用哈希表 cnt 统计前缀和模 modulo 的出现次数（初始 cnt[0] = 1），遍历时累加匹配的前缀个数并更新 cnt[s % modulo]。
#
# 【图示推演】
# 以 nums = [3, 2, 4], modulo = 2, k = 1 为例：
#   arr = [1, 0, 0]，初始 cnt = {0: 1}, s = 0
#   x=1: s=1, 查 (1-1)%2=0 -> ans+=1, cnt={0:1, 1:1}
#   x=0: s=1, 查 (1-1)%2=0 -> ans+=1, cnt={0:1, 1:2}
#   x=0: s=1, 查 (1-1)%2=0 -> ans+=1, cnt={0:1, 1:3} => 返回 3
#
# 【复杂度分析】
# 时间复杂度：O(n)，单次遍历数组。
# 空间复杂度：O(n)，哈希表与辅助数组占用 O(n) 空间。
# ============================================================================

class Solution:
    def countInterestingSubarrays(self, nums: list[int], modulo: int, k: int) -> int:
        # 将原数组转为 0-1 标记数组
        arr = [int(x % modulo == k) for x in nums]
        cnt = Counter()
        cnt[0] = 1
        ans = s = 0
        for x in arr:
            s += x
            # 累加同余配对的历史前缀个数并更新计数
            ans += cnt[(s - k) % modulo]
            cnt[s % modulo] += 1
        return ans
