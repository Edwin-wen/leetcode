// clang-format off
// ============================================================================
// 1921. 消灭怪物的最大数量 - 方法一：排序 + 贪心
//
// 【算法思路】
// 武器从第 0 分钟开始每分钟可消灭一只怪物，怪物到达城市（距离为 0）即输掉游戏。
// 每只怪物 i 最晚必须被消灭的时刻为 floor((dist[i] - 1) / speed[i])。
// 贪心策略是按最晚消灭时刻升序排序并依次击杀；若第 i 只怪物的最晚时刻 times[i] < i，说明第 i 分钟时该怪物已到达，直接返回 i。
//
// 【图示推演】
// 以 dist = [1, 1, 2, 3], speed = [1, 1, 1, 1] 为例：
//   最晚击杀时刻 times = [0, 0, 1, 2]（已升序）
//   i = 0: times[0] = 0 >= 0，第 0 分钟击杀第 0 只
//   i = 1: times[1] = 0 < 1，第 1 分钟时该怪物已进城，游戏结束，返回 1。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，主要开销为对 times 数组排序。
// 空间复杂度：O(n)，用于存储每只怪物的最晚可消灭时刻。
// ============================================================================
// clang-format on

class Solution {
public:
    int eliminateMaximum(vector<int>& dist, vector<int>& speed) {
        int n = dist.size();
        vector<int> times;
        for (int i = 0; i < n; ++i) {
            // 计算每只怪物到达前的最晚可消灭时刻 floor((dist - 1) / speed)
            times.push_back((dist[i] - 1) / speed[i]);
        }
        // 按最晚可消灭时刻升序排序，优先消灭最紧迫的怪物
        sort(times.begin(), times.end());
        for (int i = 0; i < n; ++i) {
            // 若第 i 只怪物的最晚消灭时刻早于当前第 i 分钟，则无法击杀
            if (times[i] < i) {
                return i;
            }
        }
        return n;
    }
};