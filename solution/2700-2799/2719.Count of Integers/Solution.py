# ============================================================================
# 2719. 统计整数数目 - 方法一：数位 DP
#
# 【题目描述】
# 给你两个数字字符串 num1 和 num2 ，以及两个整数 max_sum 和 min_sum 。如果一个整数 x 满足以下条件，我们称它是一个好整数：
#
# - num1 <= x <= num2
#
# - min_sum <= digit_sum(x) <= max_sum.
#
# 请你返回好整数的数目。答案可能很大，请返回答案对 10^9 + 7 取余后的结果。
#
# 注意，digit_sum(x) 表示 x 各位数字之和。
#
# 示例 1：
#
# 输入：num1 = "1", num2 = "12", min_sum = 1, max_sum = 8
# 输出：11
# 解释：总共有 11 个整数的数位和在 1 到 8 之间，分别是 1,2,3,4,5,6,7,8,10,11 和 12 。所以我们返回 11 。
#
# 示例 2：
#
# 输入：num1 = "1", num2 = "5", min_sum = 1, max_sum = 5
# 输出：5
# 解释：数位和在 1 到 5 之间的 5 个整数分别为 1,2,3,4 和 5 。所以我们返回 5 。
#
# 提示：
#
# - 1 <= num1 <= num2 <= 10^22
#
# - 1 <= min_sum <= max_sum <= 400
#
# 【算法思路】
# 区间 [num1, num2] 内满足数位和在 [min_sum, max_sum] 的整数个数，可转化为前缀差分：count(num2) - count(num1 - 1)。
# 设计数位 DP 函数 dfs(pos, s, limit)：从高位向低位填数字，记录当前位置 pos、已累计的数位和 s、是否受上界约束 limit。在不受限 (!limit) 时记忆化状态 f[pos][s]，末位返回 s 是否落入 [min_sum, max_sum]。
#
# 【图示推演】
# 以 num1 = 「1」, num2 = 「12」, min_sum = 1, max_sum = 8 为例：
#   dfs(num=「12」): 填 0x(01..08共8个) + 填 1x(10,11,12共3个) -> a = 11
#   num1 - 1 = 「0」: dfs(num=「0」) -> 仅 0(数位和0不在[1,8]) -> b = 0
#   最终答案: (a - b + mod) % mod = 11
#
# 【复杂度分析】
# 时间复杂度：O(10 * n * max_sum)，其中 n 为数字字符串长度。
# 空间复杂度：O(n * max_sum)，记忆化搜索状态表空间。
# ============================================================================

class Solution:
    def count(self, num1: str, num2: str, min_sum: int, max_sum: int) -> int:
        @cache
        def dfs(pos: int, s: int, limit: bool) -> int:
            if pos >= len(num):
                # 递归到末位时判断数位和是否落在合法区间
                return int(min_sum <= s <= max_sum)
            # 受上界限制时当前位最大只能填 num[pos]，否则可填到 9
            up = int(num[pos]) if limit else 9
            return (
                sum(dfs(pos + 1, s + i, limit and i == up) for i in range(up + 1)) % mod
            )

        mod = 10**9 + 7
        num = num2
        a = dfs(0, 0, True)
        # 切换上界为 num1 - 1 前必须清空记忆化缓存
        dfs.cache_clear()
        num = str(int(num1) - 1)
        b = dfs(0, 0, True)
        return (a - b) % mod
