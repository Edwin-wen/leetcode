# ============================================================================
# 2122. 还原原数组 - 方法一：排序 + 枚举 k + 双指针
# 【算法思路】
# 将 nums 升序排序后，最小元素 nums[0] 必然属于 lower 数组，其对应的 higher 元素为 nums[i] = nums[0] + 2k，因此只需枚举 i 并检查差值 d = nums[i] - nums[0] 是否为正偶数。
# 确定候选 d = 2k 后，使用双指针 l、r 配合访问标记数组 vis 在有序数组中贪心配对：每次为最小的未配对元素 nums[l] 寻找恰好等于 nums[l] + d 的 nums[r]，若成功配出 n / 2 对则返回各对中点。
# 【图示推演】
# 以 nums = [2, 10, 6, 4, 8, 12] 为例，排序后得 [2, 4, 6, 8, 10, 12]：
#   枚举 i = 1: d = 4 - 2 = 2 (k = 1), 首对 (2, 4) -> 均值 3, 标记 vis[1]
#   双指针配对: l = 2 (6) 匹配 r = 3 (8) -> 均值 7, 标记 vis[3]
#               l = 4 (10) 匹配 r = 5 (12) -> 均值 11, 标记 vis[5]
#   凑齐 3 对，返回原数组 [3, 7, 11]
# 【复杂度分析】
# 时间复杂度：O(n^2)，空间复杂度：O(n)，其中 n 为数组 nums 的长度。
# ============================================================================

class Solution:
    def recoverArray(self, nums: list[int]) -> list[int]:
        # 升序排序，保证 nums[0] 必属于 lower 数组
        nums.sort()
        n = len(nums)
        for i in range(1, n):
            d = nums[i] - nums[0]
            # d = 2k 必须为正偶数，否则跳过
            if d == 0 or d % 2 == 1:
                continue
            vis = [False] * n
            vis[i] = True
            ans = [(nums[0] + nums[i]) >> 1]
            l, r = 1, i + 1
            while r < n:
                while l < n and vis[l]:
                    l += 1
                while r < n and nums[r] - nums[l] < d:
                    r += 1
                if r == n or nums[r] - nums[l] > d:
                    break
                # 标记已配对的 higher 元素并记录还原出的原数组元素
                vis[r] = True
                ans.append((nums[l] + nums[r]) >> 1)
                l, r = l + 1, r + 1
            if len(ans) == (n >> 1):
                return ans
        return []
