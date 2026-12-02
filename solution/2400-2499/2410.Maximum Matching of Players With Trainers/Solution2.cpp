// clang-format off
// ============================================================================
// 2410. 运动员和训练师的最大匹配数 - 方法二：排序 + 贪心双指针（遍历训练师）
// 【算法思路】
// 同样先将 players 和 trainers 升序排序，指针 j 指向当前尚未匹配的最弱运动员。
// 从小到大遍历每个训练师 t：若仍有未匹配运动员且 players[j] <= t，则完成配对并将 j 加 1；否则该训练师能力不足以匹配任何剩余运动员，直接跳过。最终 j 即最大匹配数。
// 【图示推演】
// 以 players = [4, 7, 9], trainers = [2, 5, 8, 8]（排序后）为例：
//   t=2: 4 <= 2 不成立，跳过 (j=0)
//   t=5: 4 <= 5 成立，配对 -> j=1
//   t=8: 7 <= 8 成立，配对 -> j=2
//   t=8: 9 <= 8 不成立，跳过 -> 返回 j = 2
// 【复杂度分析】
// 时间复杂度：O(m log m + n log n)，排序耗时占主导，遍历训练师为 O(n)。
// 空间复杂度：O(log m + log n)，排序所需栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int matchPlayersAndTrainers(vector<int>& players, vector<int>& trainers) {
        ranges::sort(players);
        ranges::sort(trainers);
        int j = 0, m = players.size();
        for (int t : trainers) {
            // 当前训练师能匹配最弱未匹配运动员时，配对并推进指针 j
            if (j < m && players[j] <= t) {
                ++j;
            }
        }
        // 最终指针 j 即为最大匹配数
        return j;
    }
};
