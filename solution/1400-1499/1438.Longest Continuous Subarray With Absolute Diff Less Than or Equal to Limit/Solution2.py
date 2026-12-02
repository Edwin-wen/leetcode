# ============================================================================
# 1438. 绝对差不超过限制的最长连续子数组 - 方法二：二分查找 + 单调队列
# 【算法思路】
# 合法子数组长度具有单调性：若存在长度为 k 的合法子数组，则必存在更短的合法子数组，因此可二分答案长度 k。
# 判定函数 check(k) 使用两个单调双端队列分别维护定长 k 滑动窗口的最大值与最小值下标，检查是否存在某窗口满足 max - min <= limit。
# 【图示推演】
# nums = [10, 1, 2, 4, 7, 2], limit = 5, 二分区间 [1, 6]
# mid = 4: 检查长 4 窗口 -> [2, 4, 7, 2] 极差 7 - 2 = 5 <= 5 -> check(4) = true, l = 4
# mid = 5: 检查长 5 窗口 -> [10,1,2,4,7](9), [1,2,4,7,2](6) 均 > 5 -> check(5) = false, r = 4
# 最终返回 l = 4
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为数组长度。
# ============================================================================

class Solution:
    def longestSubarray(self, nums: list[int], limit: int) -> int:
        def check(k: int) -> bool:
            min_q = deque()
            max_q = deque()
            for i, x in enumerate(nums):
                # 弹出滑出长度 k 窗口的队首下标
                if min_q and i - min_q[0] + 1 > k:
                    min_q.popleft()
                if max_q and i - max_q[0] + 1 > k:
                    max_q.popleft()
                # 维护单调递增队列 min_q 与单调递减队列 max_q
                while min_q and nums[min_q[-1]] >= x:
                    min_q.pop()
                while max_q and nums[max_q[-1]] <= x:
                    max_q.pop()
                min_q.append(i)
                max_q.append(i)
                # 存在长度为 k 且极差不超过 limit 的窗口则返回 True
                if i >= k - 1 and nums[max_q[0]] - nums[min_q[0]] <= limit:
                    return True
            return False

        l, r = 1, len(nums)
        while l < r:
            # 上取整二分查找最大可行长度
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l
