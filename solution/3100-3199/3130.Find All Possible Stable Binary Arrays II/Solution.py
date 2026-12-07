# ============================================================================
# 3130. 找出所有稳定的二进制数组 II - 方法一：记忆化搜索
#
# 【算法思路】
# 本题与 3129 题题意相同但数据范围更大。定义 dfs(i, j, k) 表示还剩 i 个 0、j 个 1 且当前位填 k 的稳定数组方案数。
# 通过容斥原理，在累加前一位为 0 与 1 的方案后，减去末尾恰好连续出现 limit+1 个相同数字的非法分支（即倒数第 limit+1 位为另一种数字的状态），从而在 O(1) 时间内完成单次转移。
#
# 【图示推演】
# 示例：zero = 1, one = 2, limit = 1
#   dfs(1, 2, 0)：填 0 后剩 (0, 2)，因 2 > limit 返回 0
#   dfs(1, 2, 1)：
#     dfs(1, 1, 0) = 1 ([1,0])，dfs(1, 1, 1) = 1 ([0,1])
#     超限非法项：dfs(1, 0, 0) = 1 ([0,1,1])
#     dfs(1, 2, 1) = (1 + 1 - 1 + mod) % mod = 1  (对应 [1,0,1])
#   最终答案 = (0 + 1) % mod = 1
#
# 【复杂度分析】
# 时间复杂度：O(zero * one)，状态总数为 2 * (zero + 1) * (one + 1)，单次转移 O(1)。
# 空间复杂度：O(zero * one)，记忆化数组及递归栈空间。
# ============================================================================

class Solution:
    def numberOfStableArrays(self, zero: int, one: int, limit: int) -> int:
        @cache
        def dfs(i: int, j: int, k: int) -> int:
            # 边界：0 用尽时，仅当填 1 且剩余 1 不超过 limit 合法
            if i == 0:
                return int(k == 1 and j <= limit)
            if j == 0:
                return int(k == 0 and i <= limit)
            if k == 0:
                return (
                    dfs(i - 1, j, 0)
                    + dfs(i - 1, j, 1)
                    # 容斥减去连续 limit+1 个 0 的非法方案数
                    - (0 if i - limit - 1 < 0 else dfs(i - limit - 1, j, 1))
                )
            return (
                dfs(i, j - 1, 0)
                + dfs(i, j - 1, 1)
                - (0 if j - limit - 1 < 0 else dfs(i, j - limit - 1, 0))
            )

        mod = 10**9 + 7
        ans = (dfs(zero, one, 0) + dfs(zero, one, 1)) % mod
        # 及时清理 @cache 缓存，防止大数据量下内存超限
        dfs.cache_clear()
        return ans
