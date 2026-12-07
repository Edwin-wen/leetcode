# ============================================================================
# 805. 数组的均值分割 - 方法一：折半搜索 + 二进制枚举
# 【题目描述】
# 给定你一个整数数组 nums
#
# 我们要将 nums 数组中的每个元素移动到 A 数组 或者 B 数组中，使得 A 数组和 B 数组不为空，并且 average(A) == average(B) 。
#
# 如果可以完成则返回true ， 否则返回 false 。
#
# 注意：对于数组 arr , average(arr) 是 arr 的所有元素的和除以 arr 长度。
#
# 示例 1:
#
# 输入: nums = [1,2,3,4,5,6,7,8]
# 输出: true
# 解释: 我们可以将数组分割为 [1,4,5,8] 和 [2,3,6,7], 他们的平均值都是4.5。
#
# 示例 2:
#
# 输入: nums = [3,1]
# 输出: false
#
# 提示:
#
# - 1 <= nums.length <= 30
#
# - 0 <= nums[i] <= 10^4
#
# 【算法思路】
# 设数组总和为 s、长度为 n。若能拆成两个平均值相同的非空子集，则必存在非空真子集 A 满足 sum(A)/|A| = s/n。
# 为避免浮点精度误差，将每个元素变换为 nums[i] = nums[i] * n - s，此时总和为 0，问题等价于：是否存在非空真子集的元素和为 0。
# 由于 n <= 30，采用折半搜索（Meet in the Middle）：先二进制枚举左半部分 [0, m) 的所有非空子集和，若为 0 直接返回 true，否则存入哈希集合 vis；再枚举右半部分 [m, n) 的所有非空子集和 t，若 t == 0 或（非右半全集且 -t 在 vis 中），则找到合法真子集返回 true。
# 【图示推演】
# 以 nums = [1, 2, 3, 4], n = 4, s = 10 为例：
#   变换 v*4 - 10: [-6, -2, 2, 6]，拆分为左半 [-6, -2] 与右半 [2, 6]
#   左半非空子集和: vis = {-6, -2, -8}
#   右半枚举: 子集 {2} 和 t=2，非右半全集且 -2 在 vis 中 -> 组合 {-2, 2} 和为 0，返回 true。
# 【复杂度分析】
# 时间复杂度：O(n * 2^(n/2))，左右两半各枚举 2^(n/2) 个子集，每个子集求和 O(n)。
# 空间复杂度：O(2^(n/2))，哈希集合 vis 最多存储左半部分的 2^(n/2) - 1 个子集和。
# ============================================================================

class Solution:
    def splitArraySameAverage(self, nums: list[int]) -> bool:
        n = len(nums)
        if n == 1:
            return False
        s = sum(nums)
        for i, v in enumerate(nums):
            # 线性变换 v*n - s，转化为判断是否存在和为 0 的非空真子集
            nums[i] = v * n - s
        m = n >> 1
        vis = set()
        for i in range(1, 1 << m):
            t = sum(v for j, v in enumerate(nums[:m]) if i >> j & 1)
            if t == 0:
                return True
            # 将左半部分所有非空子集和加入集合 vis
            vis.add(t)
        for i in range(1, 1 << (n - m)):
            t = sum(v for j, v in enumerate(nums[m:]) if i >> j & 1)
            # 检查右半子集和是否为 0，或非右半全集且 -t 在 vis 中
            if t == 0 or (i != (1 << (n - m)) - 1 and -t in vis):
                return True
        return False
