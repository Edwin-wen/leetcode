# ============================================================================
# 3430. 最多 K 个元素的子数组的最值之和 - 方法一：单调栈（贡献计数）
#
# 【题目描述】
# 给你一个整数数组 nums 和一个 正 整数 k 。 返回 最多 有 k 个元素的所有子数组的 最大 和 最小 元素之和。
#
# 子数组 是数组中的一个连续、非空 的元素序列。
#
# 示例 1：
#
# 输入：nums = [1,2,3], k = 2
#
# 输出：20
#
# 解释：
#
# 最多 2 个元素的 nums 的子数组：
#
# | 子数组 |
# | 最小 |
# | 最大 |
# | 和 |
#
# | [1] |
# | 1 |
# | 1 |
# | 2 |
#
# | [2] |
# | 2 |
# | 2 |
# | 4 |
#
# | [3] |
# | 3 |
# | 3 |
# | 6 |
#
# | [1, 2] |
# | 1 |
# | 2 |
# | 3 |
#
# | [2, 3] |
# | 2 |
# | 3 |
# | 5 |
#
# | 总和 |
# | |
# | |
# | 20 |
#
# 输出为 20 。
#
# 示例 2：
#
# 输入：nums = [1,-3,1], k = 2
#
# 输出：-6
#
# 解释：
#
# 最多 2 个元素的 nums 的子数组：
#
# | 子数组 |
# | 最小 |
# | 最大 |
# | 和 |
#
# | [1] |
# | 1 |
# | 1 |
# | 2 |
#
# | [-3] |
# | -3 |
# | -3 |
# | -6 |
#
# | [1] |
# | 1 |
# | 1 |
# | 2 |
#
# | [1, -3] |
# | -3 |
# | 1 |
# | -2 |
#
# | [-3, 1] |
# | -3 |
# | 1 |
# | -2 |
#
# | 总和 |
# | |
# | |
# | -6 |
#
# 输出为 -6 。
#
# 提示：
#
# - 1 <= nums.length <= 80000
#
# - 1 <= k <= nums.length
#
# - -10^6 <= nums[i] <= 10^6
#
# 【算法思路】
# 枚举子数组右端点 endIdx，维护所有以 endIdx 结尾且长度不超过 k 的合法子数组的最大值之和 windowMaxSum 与最小值之和 windowMinSum。
# 用两个双端队列 maxStack、minStack 分别存三元组 (idx, val, shares)，记录元素在当前窗口内作为最值的贡献次数。
# 窗口左边界 startIdx 右移时，先扣减队首元素的 1 次贡献并在其越界时出队；再按单调性从队尾合并被新元素覆盖的旧段，同步更新 windowMaxSum / windowMinSum，最后累加两者之和。
#
# 【图示推演】
# 示例: nums = [1, 2, 3], k = 2
#   end=0(1): maxStack=[(0,1,1)] maxSum=1, minStack=[(0,1,1)] minSum=1 -> total=2
#   end=1(2): 2覆盖1的max -> maxStack=[(1,2,2)] maxSum=4; minSum=1+2=3 -> total=9
#   end=2(3): start=1滑出0，再合并2 -> maxSum=6, minSum=5 -> total=20
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个元素至多入队和出队各一次。
# 空间复杂度：O(k)，两个双端队列长度均不超过 k。
# ============================================================================

class Solution:
    def minMaxSubarraySum(self, nums: list[int], k: int) -> int:
        subarrays_max_min_sum = 0

        max_stack: deque[list[int]] = deque([])  # Format: [idx, num, shares].
        subarrays_max_sum = 0

        min_stack: deque[list[int]] = deque([])  # Format: [idx, num, shares].
        subarrays_min_sum = 0

        for end_idx, num in enumerate(nums):
            start_idx = max(0, end_idx - k + 1)

            # Window start idx slides by 1: must update stacks' info.
            # 窗口左端右移：扣减队首 1 次最值贡献，若队首已离开窗口则出队
            if start_idx > 0:
                max_stack[0][2] -= 1  # Decrement stack's front num shares.
                subarrays_max_sum -= max_stack[0][1]

                if max_stack[0][0] < start_idx:  # Front num out of window.
                    max_stack.popleft()

                min_stack[0][2] -= 1  # Decrement stack's front num shares.
                subarrays_min_sum -= min_stack[0][1]

                if min_stack[0][0] < start_idx:  # Front num out of window.
                    min_stack.popleft()

            max_shares = 1  # Base case.
            subarrays_max_sum += num

            # 维护单调递减栈，合并旧最大值贡献并更新 subarrays_max_sum
            while max_stack and max_stack[-1][1] <= num:
                _, prev_num, prev_shares = max_stack.pop()

                max_shares += prev_shares  # Max shares transition.

                # Reflect transition in max sum.
                subarrays_max_sum += (num - prev_num) * prev_shares

            max_stack.append([end_idx, num, max_shares])

            min_shares = 1  # Base case.
            subarrays_min_sum += num

            # 维护单调递增栈，合并旧最小值贡献并更新 subarrays_min_sum
            while min_stack and min_stack[-1][1] >= num:
                _, prev_num, prev_shares = min_stack.pop()

                min_shares += prev_shares  # Min shares transition.

                # Reflect transition in min sum.
                subarrays_min_sum += (num - prev_num) * prev_shares

            min_stack.append([end_idx, num, min_shares])

            # 累加当前右端点对应的所有合法子数组最值之和
            subarrays_max_min_sum += subarrays_max_sum + subarrays_min_sum

        return subarrays_max_min_sum
