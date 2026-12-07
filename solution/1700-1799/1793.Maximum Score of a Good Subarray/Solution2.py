# ============================================================================
# 1793. 好子数组的最大分数 - 方法二：双指针
#
# 【题目描述】
# 给你一个整数数组 nums （下标从 0 开始）和一个整数 k 。
#
# 一个子数组 (i, j) 的 分数 定义为 min(nums[i], nums[i+1], ..., nums[j]) * (j - i + 1) 。一个 好 子数组的两个端点下标需要满足 i <= k <= j 。
#
# 请你返回 好 子数组的最大可能 分数 。
#
# 示例 1：
#
# 输入：nums = [1,4,3,7,4,5], k = 3
# 输出：15
# 解释：最优子数组的左右端点下标是 (1, 5) ，分数为 min(4,3,7,4,5) * (5-1+1) = 3 * 5 = 15 。
#
# 示例 2：
#
# 输入：nums = [5,5,4,5,4,1,1,1], k = 0
# 输出：20
# 解释：最优子数组的左右端点下标是 (0, 4) ，分数为 min(5,5,4,5,4) * (4-0+1) = 4 * 5 = 20 。
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - 1 <= nums[i] <= 2 * 10^4
#
# - 0 <= k < nums.length
#
# 【算法思路】
# 好子数组必须包含下标 k，因此可从初始区间 [k, k] 出发，用双指针 leftIdx、rightIdx 向左右贪心扩展。
# 每次扩展使区间长度加 1，为让区间最小值 minNum 下降得尽可能慢，比较左邻 nums[leftIdx - 1] 与右邻 nums[rightIdx + 1]，优先向值较大的一侧扩展。
# 每扩展一步同步更新 minNum 与当前区间分数 minNum * (rightIdx - leftIdx + 1)，取全局最大值。
#
# 【图示推演】
# 以 nums = [1, 4, 3, 7, 4, 5], k = 3 为例：
#   初始 [3,3]: min=7, score=7
#   比较左邻 3 与右邻 4 -> 向右扩至 [3,4]: min=4, score=8
#   比较左邻 3 与右邻 5 -> 向右扩至 [3,5]: min=4, score=12
#   右边界到头，向左扩至 [2,5]: min=3, score=12 -> 再扩至 [1,5]: min=3, score=15
#
# 【复杂度分析】
# 时间复杂度：O(n)，双指针合计最多移动 n - 1 次。
# 空间复杂度：O(1)，仅使用常数级指针与统计变量。
# ============================================================================

class Solution:
    def maximumScore(self, nums: list[int], k: int) -> int:
        max_score = nums[k]  # Base case.
        min_num = nums[k]

        left_idx, right_idx = k, k

        # 从核心下标 k 出发，双指针逐步向两端扩展
        while 0 < left_idx or right_idx < len(nums) - 1:
            if left_idx == 0:  # Can only go right.
                right_idx += 1
                min_num = min(min_num, nums[right_idx])

            elif right_idx == len(nums) - 1:  # Can only go left.
                left_idx -= 1
                min_num = min(min_num, nums[left_idx])

            else:  # Can go bidirectional.
                # 贪心选择左右相邻值更大的一侧扩展以保持较大的窗口最小值
                if nums[left_idx - 1] >= nums[right_idx + 1]:
                    left_idx -= 1
                    min_num = min(min_num, nums[left_idx])

                else:
                    right_idx += 1
                    min_num = min(min_num, nums[right_idx])

            # 更新当前好子数组得分与历史最大值
            score = min_num * (right_idx + 1 - left_idx)
            max_score = max(max_score, score)

        return max_score
