# ============================================================================
# 1092. 最短公共超序列 - 方法一：动态规划 + 构造
#
# 【算法思路】
# 最短公共超序列的长度等于 |str1| + |str2| - LCS(str1, str2)，其中公共子序列只需保留一次，其余字符按相对顺序插入。
# 先用二维动态规划求出两串前缀的最长公共子序列长度表 f[i][j]，再从右下角 (m, n) 逆向回溯转移路径，收集字符后反转即可。
#
# 【图示推演】
# str1 = 「abac」(m=4), str2 = 「cab」(n=3), LCS = 「ab」(长度 2)
# 从 (i=4, j=3) 回溯：
#   (4,3) f[4][3]=2 == f[3][3] -> 取 str1[3]='c', i->3
#   (3,3) f[3][3]=2 == f[2][3] -> 取 str1[2]='a', i->2
#   (2,3) f[2][3]=2 != f[1][3], f[2][2] -> str1[1]==str2[2]='b', 取 'b', i->1, j->2
#   (1,2) str1[0]==str2[1]='a', 取 'a', i->0, j->1
#   (0,1) i==0 -> 取 str2[0]='c', j->0
# 逆序收集 「cabac」 反转后得 「cabac」
#
# 【复杂度分析】
# 时间复杂度 O(mn)，空间复杂度 O(mn)，其中 m、n 分别为两字符串长度。
# ============================================================================

class Solution:
    def shortestCommonSupersequence(self, str1: str, str2: str) -> str:
        m, n = len(str1), len(str2)
        f = [[0] * (n + 1) for _ in range(m + 1)]
        # 预处理二维 LCS 状态数组 f
        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if str1[i - 1] == str2[j - 1]:
                    f[i][j] = f[i - 1][j - 1] + 1
                else:
                    f[i][j] = max(f[i - 1][j], f[i][j - 1])
        ans = []
        i, j = m, n
        # 从终点 (m, n) 回溯还原最短公共超序列的逆序序列
        while i or j:
            if i == 0:
                j -= 1
                ans.append(str2[j])
            elif j == 0:
                i -= 1
                ans.append(str1[i])
            else:
                # 优先沿未匹配方向输出独立字符，否则取公共字符并同步回退 i、j
                if f[i][j] == f[i - 1][j]:
                    i -= 1
                    ans.append(str1[i])
                elif f[i][j] == f[i][j - 1]:
                    j -= 1
                    ans.append(str2[j])
                else:
                    i, j = i - 1, j - 1
                    ans.append(str1[i])
        return ''.join(ans[::-1])
