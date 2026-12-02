# ============================================================================
# 719. 找出第 K 小的数对距离 - 方法一：排序 + 二分答案
#
# 【算法思路】
# 第 k 小的数对距离必然落在区间 [0, max(nums) - min(nums)] 内，且「距离不超过 d 的数对总数 count(d)」随 d 单调非减。
# 因此先将 nums 升序排序（不改变无序数对集合），再对距离 d 执行二分查找，寻找满足 count(d) >= k 的最小距离 d。
# 对于给定的候选距离 dist，统计满足 nums[i] - nums[j] <= dist（j < i）的数对个数：
# - 可以对每个右端点 i，在区间 [0, i) 内二分查找第一个 >= nums[i] - dist 的左端点 j，累加 i - j；
# - 也可以利用双指针（滑动窗口）在 O(n) 时间内完成计数。
#
# 【图示推演】
# 示例：nums = [1, 3, 1], k = 1 -> 排序得 [1, 1, 3]
# 距离范围：[0, 3 - 1] = [0, 2]
# 1) mid = 1: count(1) 统计 <= 1 的对数：(1,1) 距离 0 <= 1 -> 1 对 >= k(1) -> right = 1
# 2) mid = 0: count(0) 统计 <= 0 的对数：(1,1) 距离 0 <= 0 -> 1 对 >= k(1) -> right = 0
# left == right == 0 结束 -> 返回 0
#
# 【复杂度分析】
# - 时间复杂度：排序 O(n log n)，二分值域 O(log M) 轮，每轮内层二分计数 O(n log n)（或双指针 O(n)），总计 O(n log n * log M) 或 O(n log n + n log M)，其中 M = max(nums) - min(nums)。
# - 空间复杂度：O(log n)（排序栈空间），仅使用常数额外变量。
# ============================================================================

class Solution:
    def smallestDistancePair(self, nums: list[int], k: int) -> int:
        def count(dist):
            cnt = 0
            for i, b in enumerate(nums):
                a = b - dist
                # 利用 bisect_left 在 [0, i) 中找到满足差值 <= dist 的最小左下标
                j = bisect_left(nums, a, 0, i)
                cnt += i - j
            return cnt

        nums.sort()
        # 在值域 [0, max - min) 上通过 key=count 二分定位第 k 小的距离
        return bisect_left(range(nums[-1] - nums[0]), k, key=count)
