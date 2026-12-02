# ============================================================================
# 384. 打乱数组 - 方法一：Fisher–Yates 洗牌算法
#
# 【算法思路】
# 构造时保存原始数组序列以便 reset() 恢复。
# 在 shuffle() 中使用经典 Fisher–Yates（Knuth）洗牌算法：
# 从 i = 0 到 n - 1 依次处理每个位置，每次从尚未确定位置的后缀区间 [i, n - 1] 中等概率随机选取下标 j，
# 并交换第 i 个与第 j 个元素。第 i 步有 n - i 种选择，总共有 n! 种等概率路径，恰好对应全排列的均匀分布。
#
# 【图示推演】
# 示例 nums = [1, 2, 3]：
#   i = 0：从 [0, 2] 随机选 j = 2，交换位置 0 与 2 -> [3, 2, 1]
#   i = 1：从 [1, 2] 随机选 j = 2，交换位置 1 与 2 -> [3, 1, 2]
#   i = 2：从 [2, 2] 随机选 j = 2，不变 -> 输出 [3, 1, 2]
#   调用 reset()：从初始副本恢复并返回 [1, 2, 3]。
#
# 【复杂度分析】
# 时间复杂度：初始化、reset、shuffle 均为 O(n)；空间复杂度：O(n)，用于保存原数组副本。
# ============================================================================

class Solution:
    def __init__(self, nums: list[int]):
        self.nums = nums
        # 保存原数组的浅拷贝 original，以便 reset 恢复
        self.original = nums.copy()

    def reset(self) -> list[int]:
        # 从 original 拷贝还原当前工作列表 nums
        self.nums = self.original.copy()
        return self.nums

    def shuffle(self) -> list[int]:
        for i in range(len(self.nums)):
            # 从 [i, len) 均匀随机选择下标 j 并与 i 位置交换
            j = random.randrange(i, len(self.nums))
            self.nums[i], self.nums[j] = self.nums[j], self.nums[i]
        return self.nums


# Your Solution object will be instantiated and called as such:
# obj = Solution(nums)
# param_1 = obj.reset()
# param_2 = obj.shuffle()
