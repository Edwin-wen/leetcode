// clang-format off
// ============================================================================
// 3387. 两天自由外汇交易后的最大货币数 - 方法一：双向建图 + DFS
// 【算法思路】
// 题目保证每天的汇率图无矛盾（任意环路乘积为 1，无套利机会），因此从 initialCurrency 出发做一次 DFS 即可唯一确定当天 1 单位 initialCurrency 能兑换到的每种可达货币数量 d[currency]。
// 分别对第 1 天和第 2 天建双向图（正向权 r、反向权 1/r）并 DFS 得到 d1 和 d2。第 2 天将 1 单位货币 c 换回 initialCurrency 的倍率为 1 / d2[c]，故枚举同时出现在 d1 和 d2 中的货币 c，取 d1[c] / d2[c] 的最大值即可。
// 【图示推演】
// 示例 1: init = EUR
// 第 1 天 DFS: d1 = {EUR: 1.0, USD: 2.0, JPY: 6.0}
// 第 2 天 DFS: d2 = {EUR: 1.0, CHF: 0.25, USD: 0.5, JPY: 1.0}
// 枚举中间货币 c: EUR->1/1=1, USD->2/0.5=4, JPY->6/1=6
// 取最大值 -> 返回 6.0
// 【复杂度分析】
// 时间复杂度：O(V + E)，其中 V 为货币种数，E 为汇率对数。空间复杂度：O(V + E)。
// ============================================================================
// clang-format on

class Solution {
public:
    double maxAmount(string initialCurrency, vector<vector<string>>& pairs1, vector<double>& rates1, vector<vector<string>>& pairs2, vector<double>& rates2) {
        unordered_map<string, double> d1 = build(pairs1, rates1, initialCurrency);
        unordered_map<string, double> d2 = build(pairs2, rates2, initialCurrency);
        double ans = 0;
        for (const auto& [currency, rate] : d2) {
            if (d1.find(currency) != d1.end()) {
                // 第 1 天换得 d1[c]，第 2 天换回初始货币倍率为 1/d2[c]
                ans = max(ans, d1[currency] / rate);
            }
        }
        return ans;
    }

private:
    unordered_map<string, double> build(vector<vector<string>>& pairs, vector<double>& rates, const string& init) {
        unordered_map<string, vector<pair<string, double>>> g;
        unordered_map<string, double> d;
        for (int i = 0; i < pairs.size(); ++i) {
            const string& a = pairs[i][0];
            const string& b = pairs[i][1];
            double r = rates[i];
            // 建双向汇率图：正向权 r，反向权 1/r
            g[a].push_back({b, r});
            g[b].push_back({a, 1 / r});
        }

        auto dfs = [&](this auto&& dfs, const string& a, double v) -> void {
            if (d.find(a) != d.end()) {
                return;
            }

            d[a] = v;
            for (const auto& [b, r] : g[a]) {
                if (d.find(b) == d.end()) {
                    // DFS 计算从初始货币出发兑换到各货币的倍率
                    dfs(b, v * r);
                }
            }
        };
        dfs(init, 1.0);
        return d;
    }
};
