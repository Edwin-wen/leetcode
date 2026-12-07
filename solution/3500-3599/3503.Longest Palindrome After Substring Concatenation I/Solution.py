# ============================================================================
# 3503. 子字符串连接后的最长回文串 I - 方法一：枚举回文中点 + 动态规划
# 【算法思路】
# 将字符串 t 反转后，原问题中 「s 的某子串与 t 的某子串首尾对称匹配」 等价于 「s 与反转后的 t 存在相同的公共子串」。
# 先通过中心扩展法分别预处理 g1[i]（s 中以下标 i 开头的最长回文子串长度）和 g2[j]（反转 t 中以下标 j 开头的最长回文子串长度），并以两数组最大值初始化 ans（覆盖仅选单个字符串的情况）。
# 再用 DP 计算 f[i][j]（s 以 i-1 结尾、反转 t 以 j-1 结尾的最长公共后缀长度）：当 s[i-1] == t[j-1] 时 f[i][j] = f[i-1][j-1] + 1，此时两端对称部分总长为 2 * f[i][j]，中间还可在 s[i..] 或 t[j..] 紧接一个回文核（长度 g1[i] 或 g2[j]），据此更新 ans。
# 【图示推演】
# 以 s = 「abcde」, t = 「ecdba」 为例：
#   1. 反转 t 得 t_rev = 「abdce」
#   2. 预处理 g1 = [1,1,1,1,1], g2 = [1,1,1,1,1]
#   3. DP 求公共子串：s[0..1]=「ab」 与 t_rev[0..1]=「ab」 匹配 -> f[2][2] = 2
#      在 s[2] 接回文核 g1[2]=1（「c」） -> 拼出 「ab」 + 「c」 + 「ba」 = 「abcba」，总长 2*2 + 1 = 5。
# 【复杂度分析】
# 时间复杂度：O(m^2 + n^2 + m * n)，中心扩展预处理耗时 O(m^2 + n^2)，二维 DP 耗时 O(m * n)。
# 空间复杂度：O(m * n)，用于存储二维 DP 数组 f 及预处理数组 g1、g2。
# ============================================================================

class Solution:
    def longestPalindrome(self, s: str, t: str) -> int:
        def expand(s: str, g: list[int], l: int, r: int):
            while l >= 0 and r < len(s) and s[l] == s[r]:
                g[l] = max(g[l], r - l + 1)
                l, r = l - 1, r + 1

        def calc(s: str) -> list[int]:
            n = len(s)
            g = [0] * n
            for i in range(n):
                expand(s, g, i, i)
                expand(s, g, i, i + 1)
            return g

        m, n = len(s), len(t)
        # 将 t 反转，把首尾对称匹配转化为公共子串 DP
        t = t[::-1]
        # 预处理从每个下标开始的最长回文子串长度 g1 与 g2
        g1, g2 = calc(s), calc(t)
        ans = max(*g1, *g2)
        f = [[0] * (n + 1) for _ in range(m + 1)]
        for i, a in enumerate(s, 1):
            for j, b in enumerate(t, 1):
                if a == b:
                    f[i][j] = f[i - 1][j - 1] + 1
                    # 在对称匹配串 2*f[i][j] 中间拼接紧邻的回文核 g1[i] 或 g2[j] 更新答案
                    ans = max(ans, f[i][j] * 2 + (0 if i >= m else g1[i]))
                    ans = max(ans, f[i][j] * 2 + (0 if j >= n else g2[j]))
        return ans
