# ============================================================================
# 1755. 最接近目标值的子序列和 - 方法二：折半枚举 + 二分查找（简洁实现）
#
# 【算法思路】
# 与方法一核心思想相同，将数组从中间拆分为左右两半，分别用 DFS 收集所有子序列和（部分语言用哈希集合去重）。
# 将右半部分子序列和排序后，枚举每个左半部分和 x，利用二分查找定位第一个 >= goal - x 的位置。
# 检查该位置及其前一个位置与目标值 goal - x 的绝对差，取所有候选中的最小值。
#
# 【图示推演】
# 以 nums = [7, -9, 15, -2], goal = -5 为例：
#   左半 [7, -9]  -> left = {0, 7, -9, -2}
#   右半 [15, -2] -> right 排序后 = [-2, 0, 13, 15]
#   x = -2 -> target = -5 - (-2) = -3 -> 二分定位 idx=0 (值 -2) -> 差值 |-3 - (-2)| = 1
#   全局最小绝对差为 1
#
# 【复杂度分析】
# 时间复杂度：O(n * 2^(n/2))，折半枚举后排序与二分查找决定主导复杂度。
# 空间复杂度：O(2^(n/2))，用于存储两半的子序列和集合。
# ============================================================================

class Solution:
    def minAbsDifference(self, nums: list[int], goal: int) -> int:
        def dfs(arr, res, i, s):
            if i == len(arr):
                res.add(s)
                return
            # 递归枚举不选与选择当前元素 arr[i] 两种情况
            dfs(arr, res, i + 1, s)
            dfs(arr, res, i + 1, s + arr[i])

        n = len(nums)
        left, right = set(), set()
        # 折半收集左右两半子序列和集合并对右半排序
        dfs(nums[: n >> 1], left, 0, 0)
        dfs(nums[n >> 1 :], right, 0, 0)
        right = sorted(right)
        ans = inf
        for l in left:
            x = goal - l
            # 二分定位 right 中首个 >= goal - l 的下标
            i = bisect_left(right, x)
            # 分别尝试用 right[i] 和 right[i - 1] 更新最小绝对差
            if i < len(right):
                ans = min(ans, abs(x - right[i]))
            if i:
                ans = min(ans, abs(x - right[i - 1]))
        return ans
