# ============================================================================
# 3439. 重新安排会议得到最多空余时间 I - 方法一：滑动窗口
#
# 【算法思路】
# n 个互不重叠的会议将 [0, eventTime] 划分出 n + 1 段空闲时间：首段 startTime[0]、中间各段 startTime[i] - endTime[i - 1] 以及末段 eventTime - endTime[n - 1]。
# 重新安排至多 k 个会议且保持相对顺序，等价于将连续 k 个会议推向一侧，从而合并连续的 k + 1 段空闲时间。
# 将所有空闲段存入数组 nums，用长度为 k + 1 的定长滑动窗口求最大窗口和即可。
#
# 【图示推演】
# 示例: eventTime = 10, k = 1, start = [0, 2, 9], end = [1, 4, 10]
# 空闲段 nums = [0-0, 2-1, 9-4, 10-10] = [0, 1, 5, 0]
# 窗口长度 k + 1 = 2:
#   [0, 1] -> 和为 1
#   [1, 5] -> 和为 6 (最大)
#   [5, 0] -> 和为 5 -> 返回 6
#
# 【复杂度分析】
# 时间复杂度：O(n)，构造空闲数组与滑动窗口扫描各需 O(n)。
# 空间复杂度：O(n)，用于存储长度为 n + 1 的空闲段数组。
# ============================================================================

class Solution:
    def maxFreeTime(
        self, eventTime: int, k: int, startTime: list[int], endTime: list[int]
    ) -> int:
        # 构造包含首、中、尾共 n + 1 段空闲时间的列表 nums
        nums = [startTime[0]]
        for i in range(1, len(endTime)):
            nums.append(startTime[i] - endTime[i - 1])
        nums.append(eventTime - endTime[-1])
        ans = s = 0
        for i, x in enumerate(nums):
            s += x
            # 维护长度为 k + 1 的滑动窗口，更新最大和并滑出左端
            if i >= k:
                ans = max(ans, s)
                s -= nums[i - k]
        return ans
