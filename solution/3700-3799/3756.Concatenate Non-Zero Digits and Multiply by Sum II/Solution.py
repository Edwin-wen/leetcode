# ============================================================================
# 3756. 连接非零数字并乘以其数字和 II - 方法一：前缀和
#
# 【算法思路】
# 预处理三个长度为 n + 1 的前缀数组：sumD[i] 记录前 i 个字符的数字和，cntN0[i] 记录前 i 个字符中非零数字个数，p[i] 记录前 i 个字符中非零数字按顺序拼接后的整数（对 10^9 + 7 取模），同时预处理 10 的幂次表 pow10。
# 对于每次查询 [l, r]，区间非零数字个数 n0 = cntN0[r+1] - cntN0[l]，区间数字和 sd = sumD[r+1] - sumD[l]。
# 由拼接关系 p[r+1] = p[l] * 10^n0 + x (mod M)，可在 O(1) 时间内求出 x = (p[r+1] - p[l] * pow10[n0]) mod M，再计算 x * sd mod M 即可。
#
# 【图示推演】
# 以 s = 「10203004」, 查询 [l=1, r=3]（子串 「020」）为例：
# 索引 i :  0  1  2  3  4
# 字符   :     1  0  2  0
# sumD   :  0  1  1  3  3  -> sd = sumD[4] - sumD[1] = 3 - 1 = 2
# cntN0  :  0  1  1  2  2  -> n0 = cntN0[4] - cntN0[1] = 2 - 1 = 1
# p      :  0  1  1 12 12  -> x = p[4] - p[1] * 10^1 = 12 - 10 = 2
# 查询结果：x * sd = 2 * 2 = 4。
#
# 【复杂度分析】
# 时间复杂度：O(n + q)，预处理前缀数组需 O(n)，每次查询 O(1)。
# 空间复杂度：O(n)，用于存储三个前缀数组（pow10 为常量级静态预处理表）。
# ============================================================================

mx = 10**5 + 1
mod = 10**9 + 7
pow10 = [1] * mx
for i in range(1, mx):
    # 预处理 10^i 对 mod 取模的结果
    pow10[i] = pow10[i - 1] * 10 % mod


class Solution:
    def sumAndMultiply(self, s: str, queries: list[list[int]]) -> list[int]:
        n = len(s)
        sum_d = [0] * (n + 1)
        cnt_n0 = [0] * (n + 1)
        p = [0] * (n + 1)
        for i, d in enumerate(map(int, s), 1):
            sum_d[i] = sum_d[i - 1] + d
            cnt_n0[i] = cnt_n0[i - 1] + int(d > 0)
            # 当前数字非零时追加到前缀拼接数末尾，否则保持不变
            p[i] = (p[i - 1] * 10 + d) % mod if d else p[i - 1]

        ans = []
        for l, r in queries:
            n0 = cnt_n0[r + 1] - cnt_n0[l]
            sd = sum_d[r + 1] - sum_d[l]
            # 消去前 l 位拼接数的贡献，得到区间拼接数 x
            x = p[r + 1] - p[l] * pow10[n0] % mod
            ans.append(x * sd % mod)
        return ans
