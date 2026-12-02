# ============================================================================
# 2369. 检查数组是否存在有效划分 - 方法一：记忆化搜索
#
# 【算法思路】
# 定义 dfs(i) 表示后缀 nums[i..] 是否存在有效划分，边界条件为 i >= n 时返回 true。
# 在位置 i 处尝试三种合法子数组：两相等（跳至 i+2）、三相等（跳至 i+3）、三连续递增（跳至 i+3），任一分支成功即可；使用记忆化数组 f[i] 缓存结果避免重复计算。
#
# 【图示推演】
# 示例：nums = [4, 4, 4, 5, 6]
#   dfs(0): 尝试 [4,4] -> dfs(2)
#   dfs(2): [4,5,6] 满足三连续递增 -> dfs(5) = true
#   回溯得 dfs(2)=true -> dfs(0)=true
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个状态 i 至多计算一次。
# 空间复杂度：O(n)，用于记忆化数组及递归栈。
# ============================================================================

class Solution:
    def validPartition(self, nums: list[int]) -> bool:
        @cache
        def dfs(i: int) -> bool:
            # 成功划分到数组末尾，返回 True
            if i >= n:
                return True
            # 判定长度 2 或 3 的三种合法子数组条件
            a = i + 1 < n and nums[i] == nums[i + 1]
            b = i + 2 < n and nums[i] == nums[i + 1] == nums[i + 2]
            c = (
                i + 2 < n
                and nums[i + 1] - nums[i] == 1
                and nums[i + 2] - nums[i + 1] == 1
            )
            # 尝试对应合法块并递归检查剩余后缀
            return (a and dfs(i + 2)) or ((b or c) and dfs(i + 3))

        n = len(nums)
        return dfs(0)
