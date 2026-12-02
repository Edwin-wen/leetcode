# ============================================================================
# 2279. 装满石头的背包的最大数量 - 方法一：排序 + 贪心
#
# 【算法思路】
# 每个背包距离装满还需要的石头数为缺口 d[i] = capacity[i] - rocks[i]（可原地存回 capacity）。
# 为使装满的背包数量最多，贪心地优先填补缺口最小的背包：将缺口数组升序排序后依次扣除 additionalRocks，一旦剩余石头不足以填满当前背包即返回已装满个数 i。
#
# 【图示推演】
# 以 capacity = [2,3,4,5], rocks = [1,2,4,4], additionalRocks = 2 为例：
#   计算缺口：[1, 1, 0, 1] -> 排序后：[0, 1, 1, 1]
#   i=0 (缺口 0): 剩余石头 2 - 0 = 2
#   i=1 (缺口 1): 剩余石头 2 - 1 = 1
#   i=2 (缺口 1): 剩余石头 1 - 1 = 0
#   i=3 (缺口 1): 剩余石头 0 - 1 = -1 < 0 -> 返回 3
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要为对缺口数组排序的开销，其中 n 为背包数量。
# 空间复杂度：O(log n)，为排序所需的栈空间。
# ============================================================================

class Solution:
    def maximumBags(
        self, capacity: list[int], rocks: list[int], additionalRocks: int
    ) -> int:
        for i, x in enumerate(rocks):
            # 原地计算每个背包的剩余容量缺口
            capacity[i] -= x
        capacity.sort()
        for i, x in enumerate(capacity):
            additionalRocks -= x
            # 额外石头不足时，直接返回已装满的背包数 i
            if additionalRocks < 0:
                return i
        return len(capacity)
