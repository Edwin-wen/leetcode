# ============================================================================
# 1710. 卡车上的最大单元数 - 方法二：计数排序
# 【算法思路】
# 题目中每箱单元数 b <= 1000，可用长度为 1001 的桶数组 cnt 统计每种单元数对应的箱子总数，省去比较排序。
# 从 b = 1000 倒序枚举到 1，若 cnt[b] > 0 则贪心装入 min(truckSize, cnt[b]) 个箱子并累加单元数，直到容量耗尽。
# 【图示推演】
# 以 boxTypes = [[1, 3], [2, 2], [3, 1]], truckSize = 4 为例：
# 桶统计：cnt[3]=1, cnt[2]=2, cnt[1]=3
# 倒序装车：b=3 装 1 箱 (+3) -> b=2 装 2 箱 (+4) -> b=1 装 1 箱 (+1) -> 共 8 单元
# 【复杂度分析】
# 时间复杂度：O(n + M)；空间复杂度：O(M)，其中 M = 1000 为最大单元数。
# ============================================================================

class Solution:
    def maximumUnits(self, boxTypes: list[list[int]], truckSize: int) -> int:
        cnt = [0] * 1001
        for a, b in boxTypes:
            # 按单元数统计对应箱子总数
            cnt[b] += a
        ans = 0
        for b in range(1000, 0, -1):
            a = cnt[b]
            if a:
                # 倒序贪心装入尽可能多的箱子
                ans += b * min(truckSize, a)
                truckSize -= a
                if truckSize <= 0:
                    break
        return ans
