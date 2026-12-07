// clang-format off
// ============================================================================
// 3155. 可升级服务器的最大数量 - 方法一：数学推导
//
// 【算法思路】
// 各数据中心资金独立，可分别求解。设第 i 个数据中心最终升级 x 台服务器，则最多可出售 count[i] - x 台服务器筹资。
// 资金充足的条件为：x * upgrade[i] <= (count[i] - x) * sell[i] + money[i]。
// 移项整理得 x <= (count[i] * sell[i] + money[i]) / (upgrade[i] + sell[i])，同时升级台数不能超过总台数 count[i]，取两者最小值即可。
//
// 【图示推演】
// 以示例 1 中第 1 个数据中心为例：count=4, upgrade=3, sell=4, money=8：
//   总筹资上限 = count * sell + money = 4 * 4 + 8 = 24
//   单台等效成本 = upgrade + sell = 3 + 4 = 7
//   x <= floor(24 / 7) = 3，且 min(4, 3) = 3（卖 1 台得 4，共 12 元升级 3 台）。
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数据中心数量，每个中心 O(1) 计算。
// 空间复杂度：O(1)，不计返回结果数组，仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> maxUpgrades(vector<int>& count, vector<int>& upgrade, vector<int>& sell, vector<int>& money) {
        int n = count.size();
        vector<int> ans;
        for (int i = 0; i < n; ++i) {
            // 根据不等式直接计算可升级上限（用 1LL 防溢出），并与总台数取较小值
            ans.push_back(min(count[i], (int) ((1LL * count[i] * sell[i] + money[i]) / (upgrade[i] + sell[i]))));
        }
        // 返回所有数据中心的最大可升级服务器数量
        return ans;
    }
};