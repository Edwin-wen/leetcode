# ============================================================================
# 2410. 运动员和训练师的最大匹配数 - 方法一：排序 + 贪心双指针（遍历运动员）
# 【算法思路】
# 将 players 和 trainers 均按能力值升序排序。贪心策略：为当前能力最弱的运动员分配能力刚好足够（>= players[i]）的最弱训练师，以保留更强的训练师给后续更强的运动员。
# 外层遍历运动员 i，内层单调右移训练师指针 j 跳过能力不足的训练师；若 j 到达末尾说明无法继续匹配，直接返回已匹配数 i；否则配对成功，双指针同时前进。
# 【图示推演】
# 以 players = [4, 7, 9], trainers = [8, 2, 5, 8] 为例：
#   排序后：players = [4, 7, 9], trainers = [2, 5, 8, 8]
#   i=0 (4): 跳过 2，匹配 5 (j=1) -> 匹配数 1
#   i=1 (7): 匹配 8 (j=2)         -> 匹配数 2
#   i=2 (9): 跳过 8，j 越界 -> 返回 2
# 【复杂度分析】
# 时间复杂度：O(m log m + n log n)，排序占主导，双指针扫描为 O(m + n)。
# 空间复杂度：O(log m + log n)，排序所需栈空间。
# ============================================================================

class Solution:
    def matchPlayersAndTrainers(self, players: list[int], trainers: list[int]) -> int:
        players.sort()
        trainers.sort()
        j, n = 0, len(trainers)
        for i, p in enumerate(players):
            # 右移 j 跳过能力小于当前运动员 p 的训练师
            while j < n and trainers[j] < p:
                j += 1
            # 若训练师耗尽则直接返回已匹配数量 i
            if j == n:
                return i
            j += 1
        return len(players)
