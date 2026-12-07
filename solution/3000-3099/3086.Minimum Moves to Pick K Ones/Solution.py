# ============================================================================
# 3086. 拾起 K 个 1 需要的最少行动次数 - 方法一：贪心 + 前缀和 + 二分查找
#
# 【算法思路】
# 1. 预处理 1 的个数前缀和 cnt 和 1 的下标前缀和 s，枚举 Alice 的站立位置 i（1-based）。
# 2. 贪心按代价从小到大拾取 1：先免费拿走位置 i 的 1（代价 0），再拿相邻位置 i-1、i+1 的 1（每个代价 1），再尽可能用 maxChanges 在邻位造 1 并移过来（每个代价 2）。
# 3. 若仍需 need 个 1，则必从距离 >= 2 的位置移动而来；二分搜索最小半径 mid，使区间 [i-mid, i-2] 与 [i+2, i+mid] 内 1 的总数 >= need，用前缀和 O(1) 算出移动总步数并更新答案。
#
# 【图示推演】
# 以 nums = [1,1,0,0,0,1,1,0,0,1], k = 3, maxChanges = 1 为例：
# 枚举站立位置 i = 2（0-based 下标 1，nums[1]=1）：
# 自身免费拿 1 个（need=2, t=0）；左邻 i=1 为 1，花 1 步拿走（need=1, t=1）
# 剩余 need=1 <= maxChanges=1，用 1 次造 1 + 1 次移动花 2 步拿走（need=0, t=3）
# 遍历所有 i 后最小行动次数为 3。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为数组长度，枚举站立位置 O(n)，每次二分半径 O(log n)。
# 空间复杂度：O(n)，用于存储个数前缀和 cnt 与下标前缀和 s。
# ============================================================================

class Solution:
    def minimumMoves(self, nums: list[int], k: int, maxChanges: int) -> int:
        n = len(nums)
        cnt = [0] * (n + 1)
        s = [0] * (n + 1)
        for i, x in enumerate(nums, 1):
            # 预处理 1 的个数前缀和 cnt 与下标前缀和 s
            cnt[i] = cnt[i - 1] + x
            s[i] = s[i - 1] + i * x
        ans = inf
        max = lambda x, y: x if x > y else y
        min = lambda x, y: x if x < y else y
        for i, x in enumerate(nums, 1):
            t = 0
            need = k - x
            # 优先拿取左右相邻格的 1（单次代价 1）
            for j in (i - 1, i + 1):
                if need > 0 and 1 <= j <= n and nums[j - 1] == 1:
                    need -= 1
                    t += 1
            # 其次贪心使用 maxChanges（单次代价 2）
            c = min(need, maxChanges)
            need -= c
            t += c * 2
            if need <= 0:
                ans = min(ans, t)
                continue
            l, r = 2, max(i - 1, n - i)
            # 二分半径 mid，结合前缀和 O(1) 计算远端 1 移至 i 的代价
            while l <= r:
                mid = (l + r) >> 1
                l1, r1 = max(1, i - mid), max(0, i - 2)
                l2, r2 = min(n + 1, i + 2), min(n, i + mid)
                c1 = cnt[r1] - cnt[l1 - 1]
                c2 = cnt[r2] - cnt[l2 - 1]
                if c1 + c2 >= need:
                    t1 = c1 * i - (s[r1] - s[l1 - 1])
                    t2 = s[r2] - s[l2 - 1] - c2 * i
                    ans = min(ans, t + t1 + t2)
                    r = mid - 1
                else:
                    l = mid + 1
        return ans
