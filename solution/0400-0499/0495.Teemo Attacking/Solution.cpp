// clang-format off
// ============================================================================
// 495. 提莫攻击 - 方法一：一次遍历
//
// 【算法思路】
// 最后一次攻击之后不会再被后续攻击覆盖，因此它一定贡献完整的 duration 秒中毒时间。
// 对于前 n - 1 次攻击，第 i - 1 次攻击的实际有效中毒时长受限于下一次攻击到来的间隔，即 min(duration, timeSeries[i] - timeSeries[i - 1])，累加即可。
//
// 【图示推演】
// 以 timeSeries = [1, 2, 5], duration = 2 为例：
// 初值 ans = duration = 2（计入最后一次 t=5 的完整 2 秒）
// i=1 (1->2 间隔 1)：贡献 min(2, 1) = 1，ans = 3
// i=2 (2->5 间隔 3)：贡献 min(2, 3) = 2，ans = 5
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int findPoisonedDuration(vector<int>& timeSeries, int duration) {
        // 先计入最后一次攻击必定提供的完整 duration 秒
        int ans = duration;
        int n = timeSeries.size();
        for (int i = 1; i < n; ++i) {
            // 前一次攻击实际贡献时长不超过相邻两次攻击的间隔
            ans += min(duration, timeSeries[i] - timeSeries[i - 1]);
        }
        return ans;
    }
};