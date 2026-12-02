# ============================================================================
# 583. 两个字符串的删除操作 - 方法一：动态规划
#
# 【算法思路】
# 设 f[i][j] 表示使 word1 前 i 个字符与 word2 前 j 个字符相同所需的最少删除步数。
# 边界为空串与长度为 k 的前缀匹配需删 k 次；若 word1[i-1] == word2[j-1] 则无需删除直接继承 f[i-1][j-1]，
# 否则从删去 word1[i-1] 或删去 word2[j-1] 两种决策中取最小值加 1。
#
# 【图示推演】
#   word1 = 「sea」, word2 = 「eat」
#       ''  e  a  t
#   ''   0  1  2  3
#   s    1  2  3  4
#   e    2 [1] 2  3   (e==e -> f[1][1]=0+1? f[2][1]=f[1][0]=1)
#   a    3  2 [1][2]  (a==a -> f[3][2]=1, 最后 f[3][3]=min(2,1)+1=2)
#
# 【复杂度分析】
# 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为 word1 和 word2 的长度。
# ============================================================================

class Solution:
    def minDistance(self, word1: str, word2: str) -> int:
        m, n = len(word1), len(word2)
        f = [[0] * (n + 1) for _ in range(m + 1)]
        # 初始化有一侧为空前缀时的删除步数边界
        for i in range(1, m + 1):
            f[i][0] = i
        for j in range(1, n + 1):
            f[0][j] = j
        for i, a in enumerate(word1, 1):
            for j, b in enumerate(word2, 1):
                # 相等继承对角线状态，不等则尝试删去任一侧字符
                if a == b:
                    f[i][j] = f[i - 1][j - 1]
                else:
                    f[i][j] = min(f[i - 1][j], f[i][j - 1]) + 1
        return f[m][n]
