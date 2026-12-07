# ============================================================================
# 3747. 统计移除零后不同整数的数目 - 方法一：数位 DP
#
# 【算法思路】
# 任意 x in [1, n] 移除十进制中的所有 0 后，得到的数 y 不含数字 0 且满足 1 <= y <= x <= n；
# 反之，[1, n] 中任何不含 0 的整数 y 去零后仍为自身。因此问题等价于统计 [1, n] 中不含数字 0 的整数个数。
# 使用数位 DP：dfs(i, zero, lead, limit) 表示处理到第 i 位、是否已出现非前导 0、是否仍处前导零、是否贴合上界时的合法方案数。
# 仅在非贴上界（!limit）状态下进行记忆化，最终返回 dfs(0, 0, 1, 1)。
#
# 【图示推演】
# 以 n = 10 为例（s = 「10」）：
# 第 0 位 d = 0（lead=1, limit=0）：第 1 位可填 1..9 -> 贡献 9 个无零数 (1..9)。
# 第 0 位 d = 1（lead=0, limit=1）：第 1 位仅可填 0（触发 zero=1）-> 贡献 0。
# 总计返回 9。
#
# 【复杂度分析】
# 时间复杂度：O(D * log10(n))，其中 D = 10 为数位枚举个数。
# 空间复杂度：O(log10(n))，用于记忆化数组与递归栈。
# ============================================================================

class Solution:
    def countDistinct(self, n: int) -> int:
        @cache
        def dfs(i: int, zero: bool, lead: bool, lim: bool) -> int:
            if i >= len(s):
                # 到达末尾且不含非法 0、非全前导零时返回 1
                return 1 if (not zero and not lead) else 0
            # 受上界约束时枚举至 int(s[i])，否则至 9
            up = int(s[i]) if lim else 9
            ans = 0
            for j in range(up + 1):
                # 已开始填数后若遇到 0，标记 zero 为 True
                nxt_zero = zero or (j == 0 and not lead)
                nxt_lead = lead and j == 0
                nxt_lim = lim and j == up
                ans += dfs(i + 1, nxt_zero, nxt_lead, nxt_lim)
            return ans

        s = str(n)
        return dfs(0, False, True, True)
