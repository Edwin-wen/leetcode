# ============================================================================
# 2594. 修车的最少时间 - 方法一：二分查找
#
# 【算法思路】
# 1. 修车总时间 t 越长，所有机械工并行能修好的汽车总数越多，满足单调性，因此可对最短修车时间进行二分查找。
# 2. 在给定时间 mid 内，能力值为 r 的机械工最多能修 floor(sqrt(mid / r)) 辆车，累加所有机械工的修车数 cnt。
# 3. 若 cnt >= cars，说明 mid 可行，收缩右边界 right = mid；否则收缩左边界 left = mid + 1，最终 left 即为答案。
#
# 【图示推演】
# 示例: ranks = [4, 2, 3, 1], cars = 10
# 区间 [0, 400]，二分检验 t=16:
# 各机械工修车数: floor(sqrt(16/4))=2, floor(sqrt(16/2))=2, floor(sqrt(16/3))=2, floor(sqrt(16/1))=4
# 总数 = 2+2+2+4 = 10 >= 10 (可行)；检验 t=15: 1+2+2+3 = 8 < 10 (不可行)
# 故最小时间为 16
#
# 【复杂度分析】
# 时间复杂度：O(n log(ranks[0] * cars^2))，空间复杂度：O(1)。
# ============================================================================

class Solution:
    def repairCars(self, ranks: list[int], cars: int) -> int:
        def check(t: int) -> bool:
            # 判断时间 t 内所有机械工并行能否修完至少 cars 辆车
            return sum(int(sqrt(t // r)) for r in ranks) >= cars

        return bisect_left(range(ranks[0] * cars * cars), True, key=check)
