# ============================================================================
# 3388. 统计数组中的美丽分割 - 方法一：LCP 预处理 + 枚举切点
# 【算法思路】
# 预处理二维数组 lcp[i][j] 表示后缀 nums[i:] 与 nums[j:] 的最长公共前缀长度：倒序枚举 i, j，若 nums[i] == nums[j] 则 lcp[i][j] = lcp[i+1][j+1] + 1。
# 枚举三段子数组的两个切点 (i, j)，三段长度分别为 i、j - i、n - j。借助 lcp 可在 O(1) 时间内判断：nums1 是 nums2 的前缀当且仅当 i <= j - i 且 lcp[0][i] >= i；nums2 是 nums3 的前缀当且仅当 j - i <= n - j 且 lcp[i][j] >= j - i。
# 【图示推演】
# 示例 1: nums = [1, 1, 2, 1], n = 4
# lcp[0][1] = 1 (nums[0]==nums[1]==1), lcp[0][3] = 1
# 切点 (i=1, j=2): [1] | [1] | [2,1] -> i=1 <= j-i=1 且 lcp[0][1]=1 >= 1 -> 合法 (ans=1)
# 切点 (i=1, j=3): [1] | [1,2] | [1] -> i=1 <= j-i=2 且 lcp[0][1]=1 >= 1 -> 合法 (ans=2)
# 切点 (i=2, j=3): [1,1] | [2] | [1] -> 两条件均不满足 -> 返回 2
# 【复杂度分析】
# 时间复杂度：O(n^2)，LCP 递推与切点枚举均为 O(n^2)。空间复杂度：O(n^2)。
# ============================================================================

class Solution:
    def beautifulSplits(self, nums: list[int]) -> int:
        n = len(nums)
        lcp = [[0] * (n + 1) for _ in range(n + 1)]
        for i in range(n - 1, -1, -1):
            for j in range(n - 1, i - 1, -1):
                if nums[i] == nums[j]:
                    # 倒序递推计算任意两后缀的最长公共前缀长度
                    lcp[i][j] = lcp[i + 1][j + 1] + 1
        ans = 0
        for i in range(1, n - 1):
            for j in range(i + 1, n):
                # O(1) 判断第一段是否为第二段前缀或第二段是否为第三段前缀
                a = i <= j - i and lcp[0][i] >= i
                b = j - i <= n - j and lcp[i][j] >= j - i
                ans += int(a or b)
        return ans
