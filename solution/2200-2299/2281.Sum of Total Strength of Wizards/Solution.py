# ============================================================================
# 2281. 巫师的总力量和 - 方法一：单调栈 + 前缀和
#
# 【算法思路】
# 按「贡献法」拆解：枚举每个元素 strength[i] 作为子数组最小值的贡献。为避免重复计算相等元素的贡献，规定左侧找第一个严格小于 strength[i] 的位置 left[i]，右侧找第一个小于等于 strength[i] 的位置 right[i]（使用单调递增栈求得），则 i 管辖区间为 [l, r] = [left[i]+1, right[i]-1]。
# 所有包含 i 且落在 [l, r] 内的子数组 [p, q]（l <= p <= i <= q <= r）的元素和之和为：sum(s[q+1] - s[p]) = (i - l + 1) * sum(s[i+1..r+1]) - (r - i + 1) * sum(s[l..i])。
# 再对前缀和 s 求一次前缀和 ss，即可在 O(1) 时间内算出上式，乘以 strength[i] 累加并对 10^9 + 7 取模。
#
# 【图示推演】
# 以 strength = [1, 3, 1, 2] 为例：
#   单调栈求管辖区间：
#     i=0 (v=1): left=-1, right=2 -> [l,r]=[0,1]
#     i=1 (v=3): left=0,  right=2 -> [l,r]=[1,1]
#     i=2 (v=1): left=-1, right=4 -> [l,r]=[0,3]
#     i=3 (v=2): left=2,  right=4 -> [l,r]=[3,3]
#   前缀和 s = [0, 1, 4, 5, 7]，前缀和的前缀和 ss = [0, 0, 1, 5, 10, 17]
#   各位置贡献相加得 1*(1+4) + 3*(3) + 1*(1+4+5+3+6+7) + 2*(2) = 5 + 9 + 26 + 4 = 44。
#
# 【复杂度分析】
# 时间复杂度：O(n)，单调栈、两次前缀和与贡献累加均为线性时间。
# 空间复杂度：O(n)，用于存储 left、right、s、ss 及单调栈。
# ============================================================================

class Solution:
    def totalStrength(self, strength: list[int]) -> int:
        n = len(strength)
        left = [-1] * n
        right = [n] * n
        stk = []
        for i, v in enumerate(strength):
            # 单调栈求左侧首个严格小于 strength[i] 的下标 left[i]
            while stk and strength[stk[-1]] >= v:
                stk.pop()
            if stk:
                left[i] = stk[-1]
            stk.append(i)
        stk = []
        for i in range(n - 1, -1, -1):
            # 单调栈求右侧首个小于等于 strength[i] 的下标 right[i]
            while stk and strength[stk[-1]] > strength[i]:
                stk.pop()
            if stk:
                right[i] = stk[-1]
            stk.append(i)

        # 两次 accumulate 得到前缀和的前缀和 ss
        ss = list(accumulate(list(accumulate(strength, initial=0)), initial=0))
        mod = int(1e9) + 7
        ans = 0
        for i, v in enumerate(strength):
            l, r = left[i] + 1, right[i] - 1
            # O(1) 计算以 i 为最小值的所有合法子数组元素和之总和
            a = (ss[r + 2] - ss[i + 1]) * (i - l + 1)
            b = (ss[i + 1] - ss[l]) * (r - i + 1)
            ans = (ans + (a - b) * v) % mod
        return ans
