// clang-format off
// ============================================================================
// 2410. 运动员和训练师的最大匹配数 - 方法一：排序 + 贪心双指针（遍历运动员）
// 【算法思路】
// 将 players 和 trainers 均按能力值升序排序。贪心策略：为当前能力最弱的运动员分配能力刚好足够（>= players[i]）的最弱训练师，以保留更强的训练师给后续更强的运动员。
// 外层遍历运动员 i，内层单调右移训练师指针 j 跳过能力不足的训练师；若 j 到达末尾说明无法继续匹配，直接返回已匹配数 i；否则配对成功，双指针同时前进。
// 【图示推演】
// 以 players = [4, 7, 9], trainers = [8, 2, 5, 8] 为例：
//   排序后：players = [4, 7, 9], trainers = [2, 5, 8, 8]
//   i=0 (4): 跳过 2，匹配 5 (j=1) -> 匹配数 1
//   i=1 (7): 匹配 8 (j=2)         -> 匹配数 2
//   i=2 (9): 跳过 8，j 越界 -> 返回 2
// 【复杂度分析】
// 时间复杂度：O(m log m + n log n)，排序占主导，双指针扫描为 O(m + n)。
// 空间复杂度：O(log m + log n)，排序所需栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int matchPlayersAndTrainers(vector<int>& players, vector<int>& trainers) {
        // 将运动员与训练师均按能力值升序排序
        ranges::sort(players);
        ranges::sort(trainers);
        int m = players.size(), n = trainers.size();
        for (int i = 0, j = 0; i < m; ++i, ++j) {
            // 跳过能力不足以匹配当前运动员的训练师
            while (j < n && trainers[j] < players[i]) {
                ++j;
            }
            // 训练师已耗尽，已成功匹配的人数即为 i
            if (j == n) {
                return i;
            }
        }
        return m;
    }
};
