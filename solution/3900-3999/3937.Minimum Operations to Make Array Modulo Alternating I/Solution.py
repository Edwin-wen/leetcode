# ============================================================================
# 3937. 使数组变为模交替数组的最少操作次数 I - 方法一：枚举
#
# 【算法思路】
# 先将数组所有元素对 k 取模，转化为环 [0, k-1] 上的余数问题。由于 n <= 100 且 k <= 100，可以直接枚举偶数下标的目标余数 x 和奇数下标的目标余数 y（满足 x != y）。
# 对于每个元素，将其从当前余数变为目标余数 target 的最少加减 1 次数为环上最短距离 min(|target - v|, k - |target - v|)，累加所有元素的代价并取全局最小值。
#
# 【图示推演】
# 示例：nums = [1, 4, 2, 8], k = 3
# 取模后：nums = [1, 1, 2, 2]
# 枚举 (x=1, y=2)：
#   i=0(偶,1->1): 0; i=1(奇,1->2): 1; i=2(偶,2->1): 1; i=3(奇,2->2): 0 => cnt = 2
# 其余 (x, y) 组合代价均 >= 2，故返回 2
#
# 【复杂度分析】
# 时间复杂度：O(n * k^2)，枚举 O(k^2) 对余数，每对遍历长度 n 的数组。
# 空间复杂度：O(1)，原地取模，仅使用常数额外空间。
# ============================================================================

class Solution:
    def minOperations(self, nums: list[int], k: int) -> int:
        # 原地对 k 取模，转化为余数调整问题
        for i, v in enumerate(nums):
            nums[i] = v % k
        ans = inf
        for x in range(k):
            for y in range(k):
                if x != y:
                    cnt = 0
                    for i, v in enumerate(nums):
                        target = x if i % 2 == 0 else y
                        diff = abs(target - v)
                        # 累加环上最短调整距离 min(diff, k - diff)
                        cnt += min(diff, k - diff)
                    ans = min(ans, cnt)
        return ans
