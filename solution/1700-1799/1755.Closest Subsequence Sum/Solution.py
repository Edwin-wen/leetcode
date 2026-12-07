# ============================================================================
# 1755. 最接近目标值的子序列和 - 方法一：折半枚举 + 二分查找
#
# 【题目描述】
# 给你一个整数数组 nums 和一个目标值 goal 。
#
# 你需要从 nums 中选出一个子序列，使子序列元素总和最接近 goal 。也就是说，如果子序列元素和为 sum ，你需要 最小化绝对差 abs(sum - goal) 。
#
# 返回 abs(sum - goal) 可能的 最小值 。
#
# 注意，数组的子序列是通过移除原始数组中的某些元素（可能全部或无）而形成的数组。
#
# 示例 1：
#
# 输入：nums = [5,-7,3,5], goal = 6
# 输出：0
# 解释：选择整个数组作为选出的子序列，元素和为 6 。
# 子序列和与目标值相等，所以绝对差为 0 。
#
# 示例 2：
#
# 输入：nums = [7,-9,15,-2], goal = -5
# 输出：1
# 解释：选出子序列 [7,-9,-2] ，元素和为 -4 。
# 绝对差为 abs(-4 - (-5)) = abs(1) = 1 ，是可能的最小值。
#
# 示例 3：
#
# 输入：nums = [1,2,3], goal = -7
# 输出：7
#
# 提示：
#
# - 1 <= nums.length <= 40
#
# - -10^7 <= nums[i] <= 10^7
#
# - -10^9 <= goal <= 10^9
#
# 【算法思路】
# 数组长度 n <= 40，直接枚举所有 2^n 个子序列会超时，因此采用折半搜索（Meet in the Middle）。
# 将数组均分为左右两半，分别通过 DFS 枚举所有可能的子序列和，得到 lsum 与 rsum（规模均不超过 2^(n/2)）。
# 对 rsum 排序后，遍历每个左半部分和 x，在 rsum 中二分查找最接近 goal - x 的值，比较左右相邻元素更新最小绝对差。
#
# 【图示推演】
# 以 nums = [5, -7, 3, 5], goal = 6 为例：
#   左半 [5, -7] -> lsum = {0, 5, -7, -2}
#   右半 [3, 5]  -> rsum 排序后 = [0, 3, 5, 8]
#   遍历 x = -2 -> target = 6 - (-2) = 8 -> 二分命中 rsum[3]=8 -> 差值 |8-8|=0
#   遍历其余 x 均不小于 0 -> 最终最小绝对差为 0
#
# 【复杂度分析】
# 时间复杂度：O(n * 2^(n/2))，枚举子序列和耗时 O(2^(n/2))，排序与二分查找耗时 O(n * 2^(n/2))。
# 空间复杂度：O(2^(n/2))，用于存储左右两半的所有子序列和。
#
# 【语言实现说明】
# 使用集合 set 存储子序列和以自动去重，减少后续排序与二分规模。
# ============================================================================

class Solution:
    def minAbsDifference(self, nums: list[int], goal: int) -> int:
        n = len(nums)
        left = set()
        right = set()

        # 折半 DFS 枚举左右两半的子序列和并存入集合去重
        self.getSubSeqSum(0, 0, nums[: n // 2], left)
        self.getSubSeqSum(0, 0, nums[n // 2 :], right)

        result = inf
        right = sorted(right)
        rl = len(right)

        for l in left:
            remaining = goal - l
            # 在有序 right 中二分查找第一个 >= goal - l 的位置
            idx = bisect_left(right, remaining)

            # 比较 idx 与 idx - 1 两处候选值，更新最小绝对差
            if idx < rl:
                result = min(result, abs(remaining - right[idx]))

            if idx > 0:
                result = min(result, abs(remaining - right[idx - 1]))

        return result

    def getSubSeqSum(self, i: int, curr: int, arr: list[int], result: Set[int]):
        if i == len(arr):
            result.add(curr)
            return

        # 递归枚举当前元素不选与选入子序列的两种分支
        self.getSubSeqSum(i + 1, curr, arr, result)
        self.getSubSeqSum(i + 1, curr + arr[i], arr, result)
