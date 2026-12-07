# ============================================================================
# 2659. 将数组清空 - 方法一：哈希表 + 排序 + 树状数组（或有序列表）
# 【算法思路】
# 由于每次只能删除当前最小值，元素的删除顺序严格按数值升序进行。用哈希表 pos 记录每个值在原数组中的下标，再将 nums 升序排序。
# 删除首个最小值需 ans = pos[nums[0]] + 1 步。此后从当前最小值下标 i 移动到下一个最小值下标 j 并删除时，
# 所需步数为两下标间隔 j - i 减去其间已删除元素的个数（用树状数组或有序列表 O(log n) 查询）；若 i > j 说明需要绕数组末尾回到前面，额外加上当前剩余元素数 n - k。
# 【图示推演】
# nums = [3, 4, -1] -> pos={3:0, 4:1, -1:2}，排序后 [-1, 3, 4]：
#   删 -1 (下标 2): 初始 ans = 2 + 1 = 3
#   k=0: i=2 -> j=0 (i>j): d = 0 - 2 - (0 - 0) + (3 - 0) = 1 -> ans = 4，标记 2 已删
#   k=1: i=0 -> j=1 (i<j): d = 1 - 0 - (0 - 0) = 1 -> ans = 5 -> 返回 5
# 【复杂度分析】
# 时间复杂度：O(n log n)，排序与树状数组/有序列表查询均为 O(n log n)。
# 空间复杂度：O(n)，用于位置哈希表与树状数组/有序列表。
# ============================================================================

class Solution:
    def countOperationsToEmptyArray(self, nums: list[int]) -> int:
        pos = {x: i for i, x in enumerate(nums)}
        nums.sort()
        sl = SortedList()
        ans = pos[nums[0]] + 1
        n = len(nums)
        for k, (a, b) in enumerate(pairwise(nums)):
            i, j = pos[a], pos[b]
            # 用 SortedList 二分查询两下标间已删元素数并扣除
            d = j - i - sl.bisect(j) + sl.bisect(i)
            # 若 i > j 则加上绕环剩余长度 n - k，随后记录 i 已删
            ans += d + (n - k) * int(i > j)
            sl.add(i)
        return ans
