# ============================================================================
# 2827. 范围中美丽整数的数目 - 方法一：数位 DP
#
# 【算法思路】
# 将区间 [low, high] 的计数转化为 F(high) - F(low - 1)，其中 F(n) 表示 [1, n] 中美丽整数的个数。
# 使用记忆化搜索 dfs(pos, mod, diff, lead, limit)：pos 为当前数位下标，mod 为当前前缀对 k 的余数，
# diff 为奇数位与偶数位个数之差（加偏移量 10 防止负数），lead 标记是否处于前导零，limit 标记是否受上界约束。
# 前导零不计入奇偶差；仅当无前导零且不受上界约束时记忆化 f[pos][mod][diff]。
#
# 【图示推演】
# 以 low = 10, high = 20, k = 3 为例：
# F(20): s = 「20」
#   pos=0 选 1 (奇, diff=11, mod=1) -> pos=1 可选 0..9
#     选 2 (偶, diff=10, mod=(10+2)%3=0) -> 合法 (12)
#     选 8 (偶, diff=10, mod=(10+8)%3=0) -> 合法 (18)
#   F(20) = 2，F(9) = 0（一位数奇偶位不可能相等），答案 = 2 - 0 = 2
#
# 【复杂度分析】
# 时间复杂度：O(D * k * D * 10)，其中 D <= 10 为数字位数，k <= 20。
# 空间复杂度：O(D * k * D)，用于记忆化三维状态数组。
# ============================================================================

class Solution:
    def numberOfBeautifulIntegers(self, low: int, high: int, k: int) -> int:
        @cache
        def dfs(pos: int, mod: int, diff: int, lead: int, limit: int) -> int:
            if pos >= len(s):
                # 所有数位填完后，余数为 0 且奇偶位数量相等(diff==10)才计数
                return mod == 0 and diff == 10
            up = int(s[pos]) if limit else 9
            ans = 0
            for i in range(up + 1):
                # 仍处于前导零时填 0 不计入奇偶差
                if i == 0 and lead:
                    ans += dfs(pos + 1, mod, diff, 1, limit and i == up)
                else:
                    # 奇数位 +1，偶数位 -1，并更新模 k 余数
                    nxt = diff + (1 if i % 2 == 1 else -1)
                    ans += dfs(pos + 1, (mod * 10 + i) % k, nxt, 0, limit and i == up)
            return ans

        s = str(high)
        a = dfs(0, 0, 10, 1, 1)
        # 切换上界字符串前清空记忆化缓存
        dfs.cache_clear()
        s = str(low - 1)
        b = dfs(0, 0, 10, 1, 1)
        return a - b
