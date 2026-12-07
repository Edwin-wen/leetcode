# ============================================================================
# 2410. 运动员和训练师的最大匹配数 - 方法一：排序 + 贪心双指针（遍历运动员）
# 【题目描述】
# 给你一个下标从 0 开始的整数数组 players ，其中 players[i] 表示第 i 名运动员的 能力 值，同时给你一个下标从 0 开始的整数数组 trainers ，其中 trainers[j] 表示第 j 名训练师的 训练能力值 。
#
# 如果第 i 名运动员的能力值 小于等于 第 j 名训练师的能力值，那么第 i 名运动员可以 匹配 第 j 名训练师。除此以外，每名运动员至多可以匹配一位训练师，每位训练师最多可以匹配一位运动员。
#
# 请你返回满足上述要求 players 和 trainers 的 最大 匹配数。
#
# 示例 1：
#
# 输入：players = [4,7,9], trainers = [8,2,5,8]
# 输出：2
# 解释：
# 得到两个匹配的一种方案是：
# - players[0] 与 trainers[0] 匹配，因为 4 <= 8 。
# - players[1] 与 trainers[3] 匹配，因为 7 <= 8 。
# 可以证明 2 是可以形成的最大匹配数。
#
# 示例 2：
#
# 输入：players = [1,1,1], trainers = [10]
# 输出：1
# 解释：
# 训练师可以匹配所有 3 个运动员
# 每个运动员至多只能匹配一个训练师，所以最大答案是 1 。
#
# 提示：
#
# - 1 <= players.length, trainers.length <= 10^5
#
# - 1 <= players[i], trainers[j] <= 10^9
#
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
