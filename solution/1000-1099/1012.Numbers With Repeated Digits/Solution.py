# ============================================================================
# 1012. 至少有 1 位重复的数字 - 方法一：状态压缩 + 数位 DP
#
# 【算法思路】
# 正向直接统计有重复数字的个数较繁琐，利用补集思想改为统计 [1, n] 中各位数字互不相同的正整数个数 f(n)，再用 n - f(n) 即得答案。
# 将 n 转为十进制字符串 s，使用数位 DP 记忆化搜索 dfs(i, mask, lead, limit)：i 表示当前填到第 i 位，二进制掩码 mask 记录 0~9 已用过的数字，lead 标记是否仍处于前导零状态，limit 标记当前位是否受 s[i] 上界约束。
# 若处于前导零且当前位填 0，则保持 lead = true 且不更新 mask；否则只能选择 mask 中尚未出现过的数字，并在边界 i == len(s) 时非前导零计 1。
#
# 【图示推演】
# 以 n = 20 为例，s = 「20」，统计无重复数字个数：
# i=0: 填 0 (lead=true, limit=false) -> i=1 可填 0(前导零, 计0) 或 1..9(9个: 1..9)
# i=0: 填 1 (mask=0010, limit=false) -> i=1 可填除 1 外的 0,2..9(9个: 10,12..19)
# i=0: 填 2 (mask=0100, limit=true)  -> i=1 受限只能填 0 (1个: 20)
# 无重复数字总数 f(20) = 9 + 9 + 1 = 19，故至少 1 位重复的数为 20 - 19 = 1（即 11）。
#
# 【复杂度分析】
# 时间复杂度：O(m * 2^10 * 10)，其中 m = O(log n) 为 n 的十进制位数，状态数为 m * 1024，每位枚举最多 10 种数字。
# 空间复杂度：O(m * 2^10)，用于记忆化搜索缓存与递归栈。
#
# 【语言实现说明】
# Python 版本使用 @cache 装饰器自动缓存全部四维参数 (i, mask, lead, limit)，无需手动管理二维数组。
# ============================================================================

class Solution:
    def numDupDigitsAtMostN(self, n: int) -> int:
        @cache
        def dfs(i: int, mask: int, lead: bool, limit: bool) -> int:
            # 到达数位末尾：若仍为前导零（数值 0）返回 0，否则计为 1 个合法数字
            if i >= len(s):
                return lead ^ 1
            up = int(s[i]) if limit else 9
            ans = 0
            for j in range(up + 1):
                # 保持前导零时填 0 不计入 mask，且后续位不再受 s[i] 上界限制
                if lead and j == 0:
                    ans += dfs(i + 1, mask, True, False)
                # 检查数字 j 是否未在 mask 中出现，更新 mask 后递归下一位
                elif mask >> j & 1 ^ 1:
                    ans += dfs(i + 1, mask | 1 << j, False, limit and j == up)
            return ans

        s = str(n)
        # 补集法求结果：n 减去 [1, n] 中无重复数字的正整数个数
        return n - dfs(0, 0, True, True)
