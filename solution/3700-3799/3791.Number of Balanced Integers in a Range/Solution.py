# ============================================================================
# 3791. 给定范围内平衡整数的数目 - 方法一：数位 DP
# 【算法思路】
# 平衡整数至少有两位且奇偶位数字和相等，因此最小的平衡整数为 11；若 high < 11 直接返回 0，否则将 low 提升至 max(low, 11)。
# 采用前缀相减 calc(high) - calc(low - 1) 求解，其中 calc(x) 用记忆化数位 DP dfs(pos, diff, lim) 统计 [0, x] 内奇偶位数字和之差 diff == 0 的数字个数。
# 由于前导零不会改变奇偶位数字和之差（0 贡献为 0），且 low - 1 >= 10 已自动将 0（唯一的一位 diff==0 的数）在 b - a 中抵消，因此无需额外维护前导零状态。
# 【图示推演】
# 以 low = 120, high = 129 为例：
# 计算 calc(129) 与 calc(119) 之差：
# pos=0(偶索引, +): 选 1 -> diff = +1
# pos=1(奇索引, -): 选 2 -> diff = 1 - 2 = -1
# pos=2(偶索引, +): 选 1 -> diff = -1 + 1 = 0（平衡数 121）
# 在 [120, 129] 内仅有 121 满足 diff == 0 -> 返回 1
# 【复杂度分析】
# 时间复杂度：O(D^2 * log^2 M)，其中 M = high，D = 10，状态数约为位数乘以差值范围。
# 空间复杂度：O(D * log^2 M)，用于记忆化数组存储状态。
# ============================================================================

class Solution:
    def countBalanced(self, low: int, high: int) -> int:
        @cache
        # 数位 DP：pos 为当前位，diff 为奇偶位数字和之差，lim 为贴上界标记
        def dfs(pos: int, diff: int, lim: int) -> int:
            if pos >= len(num):
                return 1 if diff == 0 else 0
            res = 0
            up = int(num[pos]) if lim else 9
            for i in range(up + 1):
                # 偶数位加 i、奇数位减 i，递归统计合法方案数
                res += dfs(
                    pos + 1, diff + i * (1 if pos % 2 == 0 else -1), lim and i == up
                )
            return res

        if high < 11:
            return 0
        low = max(low, 11)
        num = str(low - 1)
        a = dfs(0, 0, True)
        # 切换上界字符串前清空记忆化缓存，最后返回前缀差值
        dfs.cache_clear()
        num = str(high)
        b = dfs(0, 0, True)
        return b - a
