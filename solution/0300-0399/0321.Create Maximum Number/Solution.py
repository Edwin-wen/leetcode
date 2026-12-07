# ============================================================================
# 321. 拼接最大数 - 方法一：枚举 + 单调栈
#
# 【题目描述】
# 给你两个整数数组 nums1 和 nums2，它们的长度分别为 m 和 n。数组 nums1 和 nums2 分别代表两个数各位上的数字。同时你也会得到一个整数 k。
#
# 请你利用这两个数组中的数字创建一个长度为 k <= m + n 的最大数。同一数组中数字的相对顺序必须保持不变。
#
# 返回代表答案的长度为 k 的数组。
#
# 示例 1：
#
# 输入：nums1 = [3,4,6,5], nums2 = [9,1,2,5,8,3], k = 5
# 输出：[9,8,6,5,3]
#
# 示例 2：
#
# 输入：nums1 = [6,7], nums2 = [6,0,4], k = 5
# 输出：[6,7,6,0,4]
#
# 示例 3：
#
# 输入：nums1 = [3,9], nums2 = [8,9], k = 3
# 输出：[9,8,9]
#
# 提示：
#
# - m == nums1.length
#
# - n == nums2.length
#
# - 1 <= m, n <= 500
#
# - 0 <= nums1[i], nums2[i] <= 9
#
# - 1 <= k <= m + n
#
# - nums1 和 nums2 没有前导 0。
#
# 【算法思路】
# 需要从两个数组中各自按相对顺序选出共 k 个数字，拼接成字典序最大的数组。
# 枚举从 nums1 中选取 x 个数字，则从 nums2 中选取 k - x 个数字，其中 max(0, k - n) <= x <= min(k, m)。
# 对于每组长度分配，分别用单调递减栈求出 nums1 长度为 x、nums2 长度为 k - x 的最大子序列；
# 随后按字典序归并两个子序列（遇到相同数字时需向后比较整个后缀大小，避免短视选择导致后续吃亏），取所有方案中的最大值。
#
# 【图示推演】
# 以 nums1 = [3, 4, 6, 5], nums2 = [9, 1, 2, 5, 8, 3], k = 5 为例：
#   x = 2: f(nums1, 2) = [6, 5]     f(nums2, 3) = [9, 8, 3]
#   归并过程：比较 [6,5] 与 [9,8,3] -> 取 9 -> 取 8 -> 取 6 -> 取 5 -> 取 3
#   合并结果：[9, 8, 6, 5, 3]  (在所有合法 x 中字典序最大)
#
# 【复杂度分析】
# 时间复杂度：O(k * (m + n + k^2))，枚举 O(k) 次分配，单调栈耗时 O(m + n)，最坏情况归并比较耗时 O(k^2)。
# 空间复杂度：O(k)，用于存储单调栈和归并后的候选子序列。
# ============================================================================

class Solution:
    def maxNumber(self, nums1: list[int], nums2: list[int], k: int) -> list[int]:
        # 单调栈抽取数组 nums 中长度为 k 的最大子序列
        def f(nums: list[int], k: int) -> list[int]:
            n = len(nums)
            stk = [0] * k
            top = -1
            remain = n - k
            for x in nums:
                # 若栈顶小于当前元素且仍有淘汰额度，则出栈
                while top >= 0 and stk[top] < x and remain > 0:
                    top -= 1
                    remain -= 1
                if top + 1 < k:
                    top += 1
                    stk[top] = x
                else:
                    remain -= 1
            return stk

        # 递归比较两子序列当前后缀的字典序大小
        def compare(nums1: list[int], nums2: list[int], i: int, j: int) -> bool:
            if i >= len(nums1):
                return False
            if j >= len(nums2):
                return True
            if nums1[i] > nums2[j]:
                return True
            if nums1[i] < nums2[j]:
                return False
            return compare(nums1, nums2, i + 1, j + 1)

        def merge(nums1: list[int], nums2: list[int]) -> list[int]:
            m, n = len(nums1), len(nums2)
            i = j = 0
            ans = [0] * (m + n)
            # 按后缀字典序贪心归并两个最大子序列
            for k in range(m + n):
                if compare(nums1, nums2, i, j):
                    ans[k] = nums1[i]
                    i += 1
                else:
                    ans[k] = nums2[j]
                    j += 1
            return ans

        m, n = len(nums1), len(nums2)
        l, r = max(0, k - n), min(k, m)
        ans = [0] * k
        # 枚举从 nums1 选取的位数 x，更新全局最大列表
        for x in range(l, r + 1):
            arr1 = f(nums1, x)
            arr2 = f(nums2, k - x)
            arr = merge(arr1, arr2)
            if ans < arr:
                ans = arr
        return ans
