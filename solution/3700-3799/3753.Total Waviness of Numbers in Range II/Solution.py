# ============================================================================
# 3753. 范围内总波动值 II - 方法一：数位 DP
#
# 【算法思路】
# 数据范围增至 10^15，将区间和转化为前缀相减：calc(num2) - calc(num1 - 1)。
# 用数位 DP 从高位到低位填数，dfs(pos, prev2, prev1, started, limit) 同时返回两个值：
# (后续能构成的有效数字个数 cnt, 这些数字在后续产生的总波动值 wav)。
# 当已至少填过两位（prev2 != 10）且 prev1 严格大于或小于 prev2 与当前位 d 时，prev1 形成峰或谷（add = 1），
# 该峰/谷会对后续全部 tc 个合法数字各贡献 1 点波动值，故总波动值累加 tw + tc * add。
#
# 【图示推演】
# 以 calc(121) 为例，当高位已填 「12」(prev2=1, prev1=2) 来到个位 pos=2：
# d = 0: 2 > 1 且 2 > 0 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
# d = 1: 2 > 1 且 2 > 1 (峰, add=1)，后续 tc=1, tw=0 -> 贡献 wav += 0 + 1*1 = 1
# 其余前缀同理累加，最终 calc(num2) - calc(num1 - 1) 即为区间总波动值。
#
# 【复杂度分析】
# 时间复杂度：O(L * 11 * 11 * 2 * 10)，其中 L = log10(num2) <= 16 为十进制位数。
# 空间复杂度：O(L * 11 * 11 * 2)，用于存储记忆化计数表与波动值表。
# ============================================================================

class Solution:
    def totalWaviness(self, num1: int, num2: int) -> int:
        def calc(x: int) -> int:
            if x < 0:
                return 0
            s = str(x)

            @cache
            def dfs(
                pos: int, prev2: int, prev1: int, started: int, limit: bool
            ) -> tuple:
                if pos == len(s):
                    return (started, 0)
                up = int(s[pos]) if limit else 9
                cnt = wav = 0
                for d in range(up + 1):
                    nlimit = limit and d == up
                    add = 0
                    if started == 0:
                        if d == 0:
                            ns, np2, np1 = 0, 10, 10
                        else:
                            ns, np2, np1 = 1, 10, d
                    else:
                        ns, np2, np1 = 1, prev1, d
                        # 已填至少两位时判定 prev1 是否为峰或谷
                        if prev2 != 10 and (
                            (prev1 > prev2 and prev1 > d)
                            or (prev1 < prev2 and prev1 < d)
                        ):
                            add = 1
                    c, w = dfs(pos + 1, np2, np1, ns, nlimit)
                    cnt += c
                    # 将当前峰/谷的贡献乘以后续合法数字个数 c 累加到波动值
                    wav += w + c * add
                return cnt, wav

            return dfs(0, 10, 10, 0, True)[1]

        # 通过前缀差分求区间 [num1, num2] 总波动值
        return calc(num2) - calc(num1 - 1)
