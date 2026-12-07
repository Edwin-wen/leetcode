# ============================================================================
# 2836. 在传球游戏中最大化函数值 - 方法一：动态规划 + 倍增
#
# 【算法思路】
# 每个玩家只有唯一的下一跳 receiver[i]，构成内向基环树（函数图），而 k 高达 10^10，适合用倍增求解。
# 定义 f[i][j] 为从玩家 i 出发传球 2^j 次到达的玩家编号，g[i][j] 为这 2^j 步路径上不含终点的玩家编号之和。
# 初始化 f[i][0] = receiver[i], g[i][0] = i；倍增转移 f[i][j] = f[f[i][j-1]][j-1]，g[i][j] = g[i][j-1] + g[f[i][j-1]][j-1]。
# 对每个起点 i，按 k 的二进制位累加 g[p][j] 并跳转 p = f[p][j]，最后加上终点编号 p 即为 f(i)。
#
# 【图示推演】
# 以 receiver = [2, 0, 1], k = 4 (二进制 100) 为例：
#   j=0 (1步): f=[2,0,1], g=[0,1,2]
#   j=1 (2步): f=[1,2,0], g=[2,1,3]
#   j=2 (4步): f=[2,0,1], g=[3,4,5]
#   起点 i=2 走 k=4 步：t = g[2][2] = 5, 终点 p = f[2][2] = 1 -> 总和 5 + 1 = 6
#
# 【复杂度分析】
# 时间复杂度：O(n log k)，预处理倍增表与枚举起点查询均为 O(n log k)。
# 空间复杂度：O(n log k)，存储倍增表 f 与 g。
# ============================================================================

class Solution:
    def getMaxFunctionValue(self, receiver: list[int], k: int) -> int:
        # m 为 k 的二进制位数，决定倍增层数
        n, m = len(receiver), k.bit_length()
        f = [[0] * m for _ in range(n)]
        g = [[0] * m for _ in range(n)]
        for i, x in enumerate(receiver):
            f[i][0] = x
            g[i][0] = i
        for j in range(1, m):
            for i in range(n):
                # 倍增转移：合并两段 2^(j-1) 步的目标与路径和
                f[i][j] = f[f[i][j - 1]][j - 1]
                g[i][j] = g[i][j - 1] + g[f[i][j - 1]][j - 1]
        ans = 0
        for i in range(n):
            p, t = i, 0
            for j in range(m):
                # 按 k 的二进制位累加路径和并跳转
                if k >> j & 1:
                    t += g[p][j]
                    p = f[p][j]
            # 加上最终落点 p 的编号，更新最大值
            ans = max(ans, t + p)
        return ans
