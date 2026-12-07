# ============================================================================
# 3149. 找出分数最低的排列 - 方法一：状态压缩 + 记忆化搜索
#
# 【题目描述】
# 给你一个数组 nums ，它是 [0, 1, 2, ..., n - 1] 的一个排列 。对于任意一个 [0, 1, 2, ..., n - 1] 的排列 perm ，其 分数 定义为：
#
# score(perm) = |perm[0] - nums[perm[1]]| + |perm[1] - nums[perm[2]]| + ... + |perm[n - 1] - nums[perm[0]]|
#
# 返回具有 最低 分数的排列 perm 。如果存在多个满足题意且分数相等的排列，则返回其中字典序最小的一个。
#
# 示例 1：
#
# 输入：nums = [1,0,2]
#
# 输出：[0,1,2]
#
# 解释：
#
# [图示见题面]
#
# 字典序最小且分数最低的排列是 [0,1,2]。这个排列的分数是 |0 - 0| + |1 - 2| + |2 - 1| = 2 。
#
# 示例 2：
#
# 输入：nums = [0,2,1]
#
# 输出：[0,2,1]
#
# 解释：
#
# [图示见题面]
#
# 字典序最小且分数最低的排列是 [0,2,1]。这个排列的分数是 |0 - 1| + |2 - 2| + |1 - 0| = 2 。
#
# 提示：
#
# - 2 <= n == nums.length <= 14
#
# - nums 是 [0, 1, 2, ..., n - 1] 的一个排列。
#
# 【算法思路】
# 排列的分数由相邻项 |perm[i] - nums[perm[i+1]]| 及首尾闭合项组成，循环移位不改变总分数。
# 由于要求返回字典序最小的排列，首位必然固定为 0；其余位置用二进制状态 mask 表示已选数字集合，pre 表示上一个数字。
# 定义 dfs(mask, pre) 为当前状态下补全剩余位置的最小代价，再通过 g(mask, pre) 按字典序从小到大回溯构造最优排列。
#
# 【图示推演】
# 以 nums = [1, 0, 2] 为例（固定 perm[0] = 0，初始 mask = 001₂, pre = 0）：
#   dfs(001₂, 0):
#     ├─ 选 cur=1: |0 - nums[1]| + dfs(011₂, 1) = |0-0| + |1-nums[2]| + |2-nums[0]| = 0 + 1 + 1 = 2
#     └─ 选 cur=2: |0 - nums[2]| + dfs(101₂, 2) = |0-2| + |2-nums[1]| + |1-nums[0]| = 2 + 2 + 0 = 4
#   最优值为 2，g(001₂, 0) 优先选择 cur=1 -> cur=2，构造出字典序最小排列 [0, 1, 2]。
#
# 【复杂度分析】
# 时间复杂度：O(n^2 * 2^n)，状态数为 O(n * 2^n)，每个状态枚举 O(n) 个转移。
# 空间复杂度：O(n * 2^n)，用于存储记忆化数组与递归栈。
# ============================================================================

class Solution:
    def findPermutation(self, nums: list[int]) -> list[int]:
        @cache
        def dfs(mask: int, pre: int) -> int:
            # 所有数字已选完，返回末位 pre 与 nums[0] 的差值绝对值
            if mask == (1 << n) - 1:
                return abs(pre - nums[0])
            res = inf
            for cur in range(1, n):
                # 枚举尚未选取的数字 cur，尝试将其接在 pre 之后
                if mask >> cur & 1 ^ 1:
                    res = min(res, abs(pre - nums[cur]) + dfs(mask | 1 << cur, cur))
            return res

        def g(mask: int, pre: int):
            ans.append(pre)
            if mask == (1 << n) - 1:
                return
            res = dfs(mask, pre)
            for cur in range(1, n):
                if mask >> cur & 1 ^ 1:
                    # 按 cur 升序匹配最优转移，保证还原出的排列字典序最小
                    if abs(pre - nums[cur]) + dfs(mask | 1 << cur, cur) == res:
                        g(mask | 1 << cur, cur)
                        break

        n = len(nums)
        ans = []
        g(1, 0)
        return ans
