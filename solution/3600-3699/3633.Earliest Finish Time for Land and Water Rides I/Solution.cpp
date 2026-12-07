// clang-format off
// ============================================================================
// 3633. 最早完成陆地和水上游乐设施的时间 I - 方法一：枚举 + 贪心
// 【题目描述】
// 给你两种类别的游乐园项目：陆地游乐设施 和 水上游乐设施。
//
// - 陆地游乐设施
//
// - landStartTime[i] – 第 i 个陆地游乐设施最早可以开始的时间。
//
// - landDuration[i] – 第 i 个陆地游乐设施持续的时间。
//
// - 水上游乐设施
//
// - waterStartTime[j] – 第 j 个水上游乐设施最早可以开始的时间。
//
// - waterDuration[j] – 第 j 个水上游乐设施持续的时间。
//
// 一位游客必须从 每个 类别中体验 恰好一个 游乐设施，顺序 不限 。
//
// - 游乐设施可以在其开放时间开始，或 之后任意时间 开始。
//
// - 如果一个游乐设施在时间 t 开始，它将在时间 t + duration 结束。
//
// - 完成一个游乐设施后，游客可以立即乘坐另一个（如果它已经开放），或者等待它开放。
//
// 返回游客完成这两个游乐设施的 最早可能时间 。
//
// 示例 1:
//
// 输入：landStartTime = [2,8], landDuration = [4,1], waterStartTime = [6], waterDuration = [3]
//
// 输出：9
//
// 解释：
//
// - 方案 A（陆地游乐设施 0 → 水上游乐设施 0）：
//
// - 在时间 landStartTime[0] = 2 开始陆地游乐设施 0。在 2 + landDuration[0] = 6 结束。
//
// - 水上游乐设施 0 在时间 waterStartTime[0] = 6 开放。立即在时间 6 开始，在 6 + waterDuration[0] = 9 结束。
//
// - 方案 B（水上游乐设施 0 → 陆地游乐设施 1）：
//
// - 在时间 waterStartTime[0] = 6 开始水上游乐设施 0。在 6 + waterDuration[0] = 9 结束。
//
// - 陆地游乐设施 1 在 landStartTime[1] = 8 开放。在时间 9 开始，在 9 + landDuration[1] = 10 结束。
//
// - 方案 C（陆地游乐设施 1 → 水上游乐设施 0）：
//
// - 在时间 landStartTime[1] = 8 开始陆地游乐设施 1。在 8 + landDuration[1] = 9 结束。
//
// - 水上游乐设施 0 在 waterStartTime[0] = 6 开放。在时间 9 开始，在 9 + waterDuration[0] = 12 结束。
//
// - 方案 D（水上游乐设施 0 → 陆地游乐设施 0）：
//
// - 在时间 waterStartTime[0] = 6 开始水上游乐设施 0。在 6 + waterDuration[0] = 9 结束。
//
// - 陆地游乐设施 0 在 landStartTime[0] = 2 开放。在时间 9 开始，在 9 + landDuration[0] = 13 结束。
//
// 方案 A 提供了最早的结束时间 9。
//
// 示例 2:
//
// 输入：landStartTime = [5], landDuration = [3], waterStartTime = [1], waterDuration = [10]
//
// 输出：14
//
// 解释：
//
// - 方案 A（水上游乐设施 0 → 陆地游乐设施 0）：
//
// - 在时间 waterStartTime[0] = 1 开始水上游乐设施 0。在 1 + waterDuration[0] = 11 结束。
//
// - 陆地游乐设施 0 在 landStartTime[0] = 5 开放。立即在时间 11 开始，在 11 + landDuration[0] = 14 结束。
//
// - 方案 B（陆地游乐设施 0 → 水上游乐设施 0）：
//
// - 在时间 landStartTime[0] = 5 开始陆地游乐设施 0。在 5 + landDuration[0] = 8 结束。
//
// - 水上游乐设施 0 在 waterStartTime[0] = 1 开放。立即在时间 8 开始，在 8 + waterDuration[0] = 18 结束。
//
// 方案 A 提供了最早的结束时间 14。
//
// 提示:
//
// - 1 <= n, m <= 100
//
// - landStartTime.length == landDuration.length == n
//
// - waterStartTime.length == waterDuration.length == m
//
// - 1 <= landStartTime[i], landDuration[i], waterStartTime[j], waterDuration[j] <= 1000
//
// 【算法思路】
// 游客必须体验陆地和水上各一个项目，存在「先陆后水」和「先水后陆」两种顺序。对于确定的顺序，先玩的第一类项目只需选择结束时间最早的那一个（minEnd = min(a1[i] + t1[i])），这样能为第二类项目留出最早的可出发时刻。
// 随后枚举第二类项目的每个设施 j，其最早完成时间为 max(minEnd, a2[j]) + t2[j]，取最小值即为该顺序的最优解；对两种顺序分别计算后取较小值即可。
// 【图示推演】
// 示例 land=[(2,4),(8,1)], water=[(6,3)]：
//   先陆后水：陆地最早结束 minEnd = min(2+4, 8+1) = 6 -> 水上完成 max(6,6)+3 = 9
//   先水后陆：水上最早结束 minEnd = 6+3 = 9 -> 陆地完成 min(max(9,2)+4, max(9,8)+1) = 10
//   取两种顺序较小值：min(9, 10) = 9
// 【复杂度分析】
// 时间复杂度：O(n + m)，两种顺序各线性扫描两类设施一次；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int earliestFinishTime(vector<int>& landStartTime, vector<int>& landDuration, vector<int>& waterStartTime, vector<int>& waterDuration) {
        // 分别计算先陆后水与先水后陆的最早完成时间
        int x = calc(landStartTime, landDuration, waterStartTime, waterDuration);
        int y = calc(waterStartTime, waterDuration, landStartTime, landDuration);
        return min(x, y);
    }

    int calc(vector<int>& a1, vector<int>& t1, vector<int>& a2, vector<int>& t2) {
        int minEnd = INT_MAX;
        for (int i = 0; i < a1.size(); ++i) {
            // 贪心求第一类游乐设施的最早结束时间
            minEnd = min(minEnd, a1[i] + t1[i]);
        }
        int ans = INT_MAX;
        for (int i = 0; i < a2.size(); ++i) {
            // 枚举第二类游乐设施，最早开始时间为 max(minEnd, 开放时间)
            ans = min(ans, max(minEnd, a2[i]) + t2[i]);
        }
        return ans;
    }
};
