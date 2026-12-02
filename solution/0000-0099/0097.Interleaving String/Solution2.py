# ============================================================================
# 97. 交错字符串 - 方法二：动态规划
#
# 【算法思路】
# 将方法一转为自底向上的二维动态规划：定义 f[i][j] 表示 s1 的前 i 个字符与 s2 的前 j 个字符能否交错构成 s3 的前 i + j 个字符，初始化 f[0][0] = true。
# 考察 s3 的第 i + j 个字符（下标 k = i + j - 1）：若 i > 0 且 s1[i-1] == s3[k]，则 f[i][j] 可由 f[i-1][j] 转移而来；若 j > 0 且 s2[j-1] == s3[k]，则 f[i][j] 还可由 f[i][j-1] 转移而来（取逻辑或）。最终返回 f[m][n]。
#
# 【图示推演】
# 示例：s1 = 「ab」, s2 = 「bc」, s3 = 「abbc」
# DP 表 f[i][j] (i 为行 0..2, j 为列 0..2):
#       j=0   j=1(b)  j=2(c)
# i=0:   T     F       F
# i=1(a):T     T(ab)   F
# i=2(b):F     T(abb)  T(abbc)
# 最终 f[2][2] = true
#
# 【复杂度分析】
# 时间复杂度：O(mn)；空间复杂度：O(mn)。
# ============================================================================

class Solution:
    def isInterleave(self, s1: str, s2: str, s3: str) -> bool:
        m, n = len(s1), len(s2)
        if m + n != len(s3):
            return False
        f = [[False] * (n + 1) for _ in range(m + 1)]
        f[0][0] = True
        for i in range(m + 1):
            for j in range(n + 1):
                k = i + j - 1
                # 若 s1[i-1] 匹配当前末尾字符，则从 f[i-1][j] 转移
                if i and s1[i - 1] == s3[k]:
                    f[i][j] = f[i - 1][j]
                # 若 s2[j-1] 匹配当前末尾字符，则或入 f[i][j-1]
                if j and s2[j - 1] == s3[k]:
                    f[i][j] |= f[i][j - 1]
        return f[m][n]
