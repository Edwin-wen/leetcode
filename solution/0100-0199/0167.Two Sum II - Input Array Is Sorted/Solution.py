# ============================================================================
# 167. 两数之和 II - 输入有序数组 - 方法一：二分查找
#
# 【算法思路】
# 数组按非递减顺序排列，且题目保证存在唯一解、不能重复使用同一元素、需 1-based 下标返回。
# 从小到大枚举第一个数的下标 i，目标差值为 x = target - numbers[i]。
# 在右侧有序子数组 [i + 1, n - 1] 中二分查找首个大于等于 x 的位置 j（lower_bound）：
# 若 j < n 且 numbers[j] == x，则找到了唯一解，返回 [i + 1, j + 1]。
#
# 【图示推演】
# numbers = [2, 7, 11, 15], target = 9
#   i=0: numbers[0]=2 -> 需在 [1..3] 二分查找 x = 9 - 2 = 7
#   二分过程: l=1, r=3 -> mid=2 (11>=7 -> r=2) -> mid=1 (7>=7 -> r=1)
#   检验: numbers[1] == 7 命中 -> 返回 1-based 下标 [0+1, 1+1] = [1, 2]
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，外层枚举 O(n) 次，内层在有序区间二分耗时 O(log n)。
# 空间复杂度：O(1)，满足题目常数级额外空间要求。
# ============================================================================

class Solution:
    def twoSum(self, numbers: list[int], target: int) -> list[int]:
        n = len(numbers)
        for i in range(n - 1):
            x = target - numbers[i]
            # 在 [i+1, n) 范围内调用 bisect_left 定位首个 >= x 的下标
            j = bisect_left(numbers, x, lo=i + 1)
            # 确认未越界且值相等，返回从 1 计数的下标
            if j < n and numbers[j] == x:
                return [i + 1, j + 1]
