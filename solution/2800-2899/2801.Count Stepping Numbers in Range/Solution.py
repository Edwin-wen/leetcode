# ============================================================================
# 2801. 统计范围内的步进数字数目 - 方法一：数位 DP
#
# 【算法思路】
# 将闭区间 [low, high] 内的步进数计数转化为 F(high) - F(low - 1)，其中 F(num) 表示 [1, num] 内的步进数个数。
# 设计记忆化搜索 dfs(pos, pre, lead, limit)：pos 为当前处理数位，pre 为前一位数字，lead 标记是否仍处于前导零，limit 标记是否受上界约束。
# 若当前填 0 且处于前导零，则继续保持 lead = true；否则仅当尚无前一位（pre == -1）或 |i - pre| == 1 时转移，非前导零且无上界限制的状态记入 f[pos][pre]。
#
# 【图示推演】
# low = 「90」, high = 「101」 -> 计算 F(101) - F(89)
# 在 dfs 构造 3 位数 <= 101 时:
#   pos=0 填 0(lead=true) -> 退化为 1~2 位步进数 (1..9, 10, 12, ..., 98)
#   pos=0 填 1(limit=true) -> pos=1 只能填 0 -> pos=2 只能填 1 -> 得到 101
# 相减后仅保留 [90, 101] 内的 98 与 101，共 2 个。
#
# 【复杂度分析】
# 时间复杂度 O(m * D^2)，空间复杂度 O(m * D)，其中 m 为 high 的位数，D = 10 为进制基数。
# ============================================================================

class Solution:
    def countSteppingNumbers(self, low: str, high: str) -> int:
        @cache
        def dfs(pos: int, pre: int, lead: bool, limit: bool) -> int:
            if pos >= len(num):
                return int(not lead)
            up = int(num[pos]) if limit else 9
            ans = 0
            for i in range(up + 1):
                if i == 0 and lead:
                    ans += dfs(pos + 1, pre, True, limit and i == up)
                # 仅当为首个非零位或与前一位差值恰为 1 时允许转移
                elif pre == -1 or abs(i - pre) == 1:
                    ans += dfs(pos + 1, i, False, limit and i == up)
            return ans % mod

        mod = 10**9 + 7
        num = high
        a = dfs(0, -1, True, True)
        # 切换上界字符串前清空记忆化缓存
        dfs.cache_clear()
        num = str(int(low) - 1)
        b = dfs(0, -1, True, True)
        # 区间 [low, high] 的答案为 F(high) - F(low - 1) 取模
        return (a - b) % mod
