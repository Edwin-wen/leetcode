# ============================================================================
# 233. 数字 1 的个数 - 方法一：数位 DP
#
# 【算法思路】
# 题目要求统计 [0, n] 内所有整数中数字 「1」 出现的总次数，直接枚举 0..n 会超时。将 n 转为长度为 m 的十进制数字串 s，按从高位到低位的顺序使用数位 DP 记忆化搜索。
# 设计状态 dfs(i, cnt, limit)：表示当前构造到第 i 位、前面已累计填入了 cnt 个 「1」、且当前前缀是否贴合 n 的上界（limit）。若 i >= m 直接返回 cnt；否则枚举当前位 j ∈ [0, up]（limit 为真时 up = s[i]，否则 up = 9），并向状态 (i+1, cnt+(j==1), limit && j==up) 转移累加结果。
#
# 【图示推演】
# 以 n = 13 (s=「13」, m=2) 为例：
#   dfs(0, 0, true): 第 0 位可选 0 或 1
#     ├─ j=0 (limit=false) -> dfs(1, 0, false): 第 1 位选 0..9
#     │     其中 j=1 贡献 1 个「1」，其余贡献 0 => 共 1
#     └─ j=1 (limit=true)  -> dfs(1, 1, true): 第 1 位受限可选 0..3
#           j=0 -> 1, j=1 -> 2, j=2 -> 1, j=3 -> 1 => 共 5
#   总计 = 1 + 5 = 6。
#
# 【复杂度分析】
# 时间复杂度：O(m^2 * D)，其中 m = O(log10 n) 为位数、D = 10 为十进制基数，状态数 O(m^2) 每个枚举 D 个数字。
# 空间复杂度：O(m^2)，用于存储记忆化表格 f[m][m] 及递归栈。
# ============================================================================

class Solution:
    def countDigitOne(self, n: int) -> int:
        # 利用 @cache 对 (i, cnt, limit) 三元组自动记忆化
        @cache
        def dfs(i: int, cnt: int, limit: bool) -> int:
            if i >= len(s):
                return cnt
            # 根据是否受 n 对应高位前缀限制确定当前位可填数字上界
            up = int(s[i]) if limit else 9
            ans = 0
            for j in range(up + 1):
                # 枚举当前位数字并向下一位累加所有合法整数中包含的「1」个数
                ans += dfs(i + 1, cnt + (j == 1), limit and j == up)
            return ans

        s = str(n)
        return dfs(0, 0, True)
