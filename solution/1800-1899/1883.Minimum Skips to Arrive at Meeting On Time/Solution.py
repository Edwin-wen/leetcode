# ============================================================================
# 1883. 准时抵达会议现场的最小跳过休息次数 - 方法一：动态规划
#
# 【算法思路】
# 定义 f[i][j] 表示走完前 i 条道路且恰好跳过 j 次休息的最短用时（初始 f[0][0] = 0，其余为无穷大）。
# 对于第 i 条路：若不跳过休息（需 j < i），则由 f[i-1][j] + dist[i-1]/speed 向上取整转移；若跳过休息（需 j > 0），则直接由 f[i-1][j-1] + dist[i-1]/speed 转移。
# 为消除浮点除法带来的微小精度误差，引入 eps = 1e-8，在向上取整前减去 eps，最终比较时判断是否 <= hoursBefore + eps，返回最小的满足条件的 j。
#
# 【图示推演】
# 示例: dist = [1, 3, 2], speed = 4, hoursBefore = 2
# i=1 (d/s=0.25): f[1][0]=ceil(0.25)=1, f[1][1]=0.25
# i=2 (d/s=0.75): f[2][0]=ceil(1.75)=2, f[2][1]=min(ceil(1.0), 1.75)=1, f[2][2]=1.0
# i=3 (d/s=0.50): f[3][0]=3, f[3][1]=min(ceil(1.5)=2, 2.5)=2 <= 2 -> 返回 j=1
#
# 【复杂度分析】
# - 时间复杂度：O(n^2)，其中 n 为道路数量。
# - 空间复杂度：O(n^2)，用于存储二维 DP 数组 f。
# ============================================================================

class Solution:
    def minSkips(self, dist: list[int], speed: int, hoursBefore: int) -> int:
        n = len(dist)
        f = [[inf] * (n + 1) for _ in range(n + 1)]
        f[0][0] = 0
        eps = 1e-8
        for i, x in enumerate(dist, 1):
            for j in range(i + 1):
                if j < i:
                    # 不跳过休息：累加耗时并减去 eps 后向上取整
                    f[i][j] = min(f[i][j], ceil(f[i - 1][j] + x / speed - eps))
                if j:
                    # 跳过休息：从 j-1 次跳过直接累加当前路段耗时
                    f[i][j] = min(f[i][j], f[i - 1][j - 1] + x / speed)
        for j in range(n + 1):
            # 枚举跳过次数 j，返回首个满足时限的最小值
            if f[n][j] <= hoursBefore + eps:
                return j
        return -1
