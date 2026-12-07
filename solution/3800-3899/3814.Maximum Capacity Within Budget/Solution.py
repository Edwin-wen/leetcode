# ============================================================================
# 3814. 预算下的最大总容量 - 方法一：排序 + 有序集合
# 【算法思路】
# 先过滤掉单台成本不低于 budget 的机器（永远无法选择），将剩余机器按成本升序排序；若为空直接返回 0，否则用单台最大容量初始化答案 ans。
# 用有序集合 remain 维护当前仍可与左指针 i 配对的所有机器容量，左指针 i 从小到大遍历、右指针 j 从大到小收缩。
# 每轮先将当前机器 i 从 remain 中移除（避免自己配自己），再不断移除满足 cost[i] + cost[j] >= budget 的右侧机器 j；若 remain 非空，则用 capacity[i] + max(remain) 更新 ans。
# 【图示推演】
# 示例：costs = [4, 8, 5, 3], capacity = [1, 5, 2, 7], budget = 8
# 过滤并按成本排序：arr = [(3,7), (4,1), (5,2)]，初始 ans = 7，remain = {(7,0),(2,2),(1,1)}
#   i=0 (3,7): 移除 (7,0)；j=2 (5,2) 满足 3+5>=8 移除 (2,2)，j=1 (4,1) 满足 3+4<8 -> ans=max(7, 7+1)=8
#   i=1 (4,1): i < j 不成立，循环结束 -> 返回 ans = 8
# 【复杂度分析】
# 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为机器数量。
# ============================================================================

class Solution:
    def maxCapacity(self, costs: list[int], capacity: list[int], budget: int) -> int:
        arr = []
        for a, b in zip(costs, capacity):
            # 过滤单台成本不小于 budget 的机器
            if a < budget:
                arr.append((a, b))
        if not arr:
            return 0
        arr.sort()
        remain = SortedList()
        for i, (_, b) in enumerate(arr):
            remain.add((b, i))
        i, j = 0, len(arr) - 1
        ans = remain[-1][0]
        while i < j:
            # 移出当前机器 i，避免同一台机器被选两次
            remain.discard((arr[i][1], i))
            # 收缩右指针 j，从有序集合中删除超预算的机器
            while i < j and arr[i][0] + arr[j][0] >= budget:
                remain.discard((arr[j][1], j))
                j -= 1
            if remain:
                # 取有序集合末尾最大容量与当前机器容量求和更新答案
                ans = max(ans, arr[i][1] + remain[-1][0])
            i += 1
        return ans
