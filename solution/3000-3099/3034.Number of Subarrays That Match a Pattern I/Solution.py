# ============================================================================
# 3034. 匹配模式数组的子数组数目 I - 方法一：枚举
#
# 【算法思路】
# 长度为 m + 1 的子数组匹配 pattern，当且仅当其相邻元素的大小关系（< 为 1，== 为 0，> 为 -1）
# 与 pattern 逐位一致。定义比较函数 f(a, b) 将相邻关系映射为 1 / 0 / -1。
# 枚举所有长度为 m + 1 的子数组起点 i（0 <= i < n - m），逐位检查 m 个相邻关系是否全部匹配，
# 若全部匹配则答案加一。
#
# 【图示推演】
# 以 nums = [1, 4, 4, 1, 3, 5, 5, 3], pattern = [1, 0, -1] 为例：
#   相邻关系序列：[1, 0, -1, 1, 1, 0, -1]
#   i=0: [1, 0, -1] == pattern -> 匹配 (ans = 1)
#   i=1..3: 均不匹配
#   i=4: [1, 0, -1] == pattern -> 匹配 (ans = 2)
# 最终返回 2。
#
# 【复杂度分析】
# 时间复杂度：O(nm)，其中 n 为 nums 长度，m 为 pattern 长度。
# 空间复杂度：O(1)，仅使用常数额外空间。
# ============================================================================

class Solution:
    def countMatchingSubarrays(self, nums: list[int], pattern: list[int]) -> int:
        def f(a: int, b: int) -> int:
            # 将相邻两元素的大小关系映射为 1（升）、0（等）、-1（降）
            return 0 if a == b else (1 if a < b else -1)

        ans = 0
        for i in range(len(nums) - len(pattern)):
            # 判断以 i 为起点的子数组是否逐位匹配 pattern
            ans += all(
                f(nums[i + k], nums[i + k + 1]) == p for k, p in enumerate(pattern)
            )
        return ans
