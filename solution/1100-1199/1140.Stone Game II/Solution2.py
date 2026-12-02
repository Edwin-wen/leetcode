# ============================================================================
# 1140. 石子游戏 II - 方法二：统一边界的记忆化搜索
# 【算法思路】
# 与方法一状态定义相同，但将边界统一为 i >= n 时返回 0，不再单独特判 2m >= n - i。
# 每次枚举 x ∈ [1, 2m]，求对手在下一状态 dfs(i + x, max(m, x)) 能拿到的最小值 t，用剩余总和 s[-1] - s[i] 减去 t 即为当前玩家的最大收益。
# 【图示推演】
# dfs(i, m)：
#   若 i >= n -> 返回 0（无剩余石子）
#   否则 t = min_{x=1..2m} dfs(i+x, max(m, x))
#   返回 (剩余总数 s[-1] - s[i]) - t
# 【复杂度分析】
# 时间复杂度：O(n^3)，状态数 O(n^2)，单状态转移 O(n)。
# 空间复杂度：O(n^2)，用于记忆化缓存。
# ============================================================================

class Solution:
    def stoneGameII(self, piles: list[int]) -> int:
        @cache
        def dfs(i: int, m: int = 1) -> int:
            # 下标越界表示石子已取完，返回 0
            if i >= len(piles):
                return 0
            t = inf
            for x in range(1, m << 1 | 1):
                # 枚举 x 求对手能获得的最小石子数 t，再用后缀和相减
                t = min(t, dfs(i + x, max(m, x)))
            return s[-1] - s[i] - t

        s = list(accumulate(piles, initial=0))
        return dfs(0)
