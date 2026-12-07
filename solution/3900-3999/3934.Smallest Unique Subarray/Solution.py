# ============================================================================
# 3934. 最短唯一子数组 - 方法一：滚动哈希 + 二分查找
#
# 【题目描述】
# 给你一个整数数组 nums 。
#
# 找出 nums 中与其他任何 子数组 均 不 相同 的 子数组 的 最小 长度。
#
# 返回一个整数，表示此类 子数组 的 最小可能长度 。
#
# 子数组 是数组中的一个连续的非空元素序列。
#
# 如果两个 子数组 具有相同的长度，并且对应位置的元素也相同，则认为这两个 子数组 是相同的。
#
# 示例 1：
#
# 输入： nums = [3,3,3]
#
# 输出： 3
#
# 解释：
#
# - 长度为 1 的子数组：[3] → 出现 3 次
#
# - 长度为 2 的子数组：[3, 3] → 出现 2 次
#
# - 长度为 3 的子数组：[3, 3, 3] → 出现 1 次
#
# 子数组 [3, 3, 3] 是唯一的，因此最小唯一子数组的长度为 3。
#
# 示例 2：
#
# 输入： nums = [2,1,2,3,3]
#
# 输出： 1
#
# 解释：
#
# 长度为 1 的子数组：
#
# - [2] → 出现 2 次
#
# - [1] → 出现 1 次
#
# - [3] → 出现 2 次
#
# 子数组 [1] 是唯一的，因此最小唯一子数组的长度为 1。
#
# 示例 3：
#
# 输入： nums = [1,1,2,2,1]
#
# 输出： 2
#
# 解释：
#
# 长度为 1 的子数组：
#
# - [1] → 出现 3 次
#
# - [2] → 出现 2 次
#
# 长度为 2 的子数组：
#
# - [1, 1] → 出现 1 次
#
# - [1, 2] → 出现 1 次
#
# - [2, 2] → 出现 1 次
#
# - [2, 1] → 出现 1 次
#
# 至少有一个长度为 2 的子数组是唯一的，因此最小唯一子数组的长度为 2。
#
# 提示：
#
# - 1 <= nums.length <= 10^5
#
# - 1 <= nums[i] <= 10^5
#
# 【算法思路】
# 若存在长度为 L 的唯一子数组，则将其向一侧扩展后必然仍存在唯一子数组，因此「是否存在长度为 L 的唯一子数组」关于 L 具有单调性，可在 [1, n] 上二分查找最小长度。
# 判定长度 mid 是否可行时，使用多项式滚动哈希在 O(n) 时间内滑窗计算所有长度为 mid 的子数组哈希值并统计频次，若存在频次为 1 的哈希值则可行。
#
# 【图示推演】
# 示例：nums = [1, 1, 2, 2, 1], n = 5
# 二分 [1, 5]: mid = 3 -> 长度 3 窗口 [1,1,2], [1,2,2], [2,2,1] 均唯一 -> 可行，收缩右界
# 二分 [1, 2]: mid = 1 -> [1] 出现 3 次, [2] 出现 2 次 -> 不可行，收缩左界
# 二分 [2, 2]: mid = 2 -> [1,1], [1,2], [2,2], [2,1] 均只出现 1 次 -> 可行，返回 2
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为数组长度，二分 O(log n) 次，每次滚动哈希判定耗时 O(n)。
# 空间复杂度：O(n)，用于存储幂次数组和哈希频次表。
# ============================================================================

class Solution:
    def smallestUniqueSubarray(self, nums: list[int]) -> int:
        self.nums = nums

        self.base = 19
        self.modulo = 10**9 + 7
        self.powers = [1] * (len(nums) + 1)

        self.hash_values: dict[int, int] = dict()

        min_possible_len = len(nums)  # Base case.

        min_len, max_len = 1, len(nums)  # For binary search usage.

        # 在 [1, n] 上二分查找最短唯一子数组长度
        while min_len <= max_len:
            mid_len = (min_len + max_len) // 2

            if self._check_uniqueness(mid_len):
                if mid_len < min_possible_len:
                    min_possible_len = mid_len
                max_len = mid_len - 1

            else:
                min_len = mid_len + 1

        return min_possible_len

    def _check_uniqueness(self, subarray_len: int) -> bool:
        # Only need to reset leftmost power to 1 before usage.
        self.powers[0] = 1  # Because powers are calculated by bottom-up.

        for idx in range(1, len(self.nums) + 1):
            self.powers[idx] = (self.powers[idx - 1] * self.base) % self.modulo

        current_hash = 0
        for idx in range(subarray_len):
            current_hash *= self.base
            current_hash += self.nums[idx]
            current_hash %= self.modulo

        self.hash_values.clear()  # Clear before usage.
        self.hash_values[current_hash] = 1

        for idx in range(1, len(self.nums) - subarray_len + 1):
            # Window shifts: deduct leftmost num's share from hash value.
            # 窗口右移：扣除滑出窗口最左端元素的哈希贡献
            current_hash -= self.powers[subarray_len - 1] * self.nums[idx - 1]

            # Integrate newly added num's share into hash value.
            current_hash *= self.base
            current_hash += self.nums[idx + subarray_len - 1]
            current_hash %= self.modulo

            if current_hash not in self.hash_values.keys():
                self.hash_values.update({current_hash: 0})
            self.hash_values[current_hash] += 1

        # 若存在某个哈希值仅出现一次，说明该长度可行
        return 1 in self.hash_values.values()
