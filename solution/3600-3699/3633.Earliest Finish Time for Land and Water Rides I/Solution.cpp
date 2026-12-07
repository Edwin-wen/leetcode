// clang-format off
// ============================================================================
// 3633. 最早完成陆地和水上游乐设施的时间 I - 方法一：枚举 + 贪心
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
