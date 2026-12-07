// clang-format off
// ============================================================================
// 3387. 两天自由外汇交易后的最大货币数 - 方法一：双向建图 + DFS
// 【题目描述】
// 给你一个字符串 initialCurrency，表示初始货币类型，并且你一开始拥有 1.0 单位的 initialCurrency。
//
// 另给你四个数组，分别表示货币对（字符串）和汇率（实数）：
//
// - pairs1[i] = [startCurrency_i, targetCurrency_i] 表示在 第 1 天，可以按照汇率 rates1[i] 将 startCurrency_i 转换为 targetCurrency_i。
//
// - pairs2[i] = [startCurrency_i, targetCurrency_i] 表示在 第 2 天，可以按照汇率 rates2[i] 将 startCurrency_i 转换为 targetCurrency_i。
//
// - 此外，每种 targetCurrency 都可以以汇率 1 / rate 转换回对应的 startCurrency。
//
// 你可以在 第 1 天 使用 rates1 进行任意次数的兑换（包括 0 次），然后在 第 2 天 使用 rates2 再进行任意次数的兑换（包括 0 次）。
//
// 返回在两天兑换后，最大可能拥有的 initialCurrency 的数量。
//
// 注意：汇率是有效的，并且第 1 天和第 2 天的汇率之间相互独立，不会产生矛盾。
//
// 示例 1：
//
// 输入： initialCurrency = "EUR", pairs1 = [["EUR","USD"],["USD","JPY"]], rates1 = [2.0,3.0], pairs2 = [["JPY","USD"],["USD","CHF"],["CHF","EUR"]], rates2 = [4.0,5.0,6.0]
//
// 输出： 720.00000
//
// 解释：
//
// 根据题目要求，需要最大化最终的 EUR 数量，从 1.0 EUR 开始：
//
// - 第 1 天：
//
// - 将 EUR 换成 USD，得到 2.0 USD。
//
// - 将 USD 换成 JPY，得到 6.0 JPY。
//
// - 第 2 天：
//
// - 将 JPY 换成 USD，得到 24.0 USD。
//
// - 将 USD 换成 CHF，得到 120.0 CHF。
//
// - 最后将 CHF 换回 EUR，得到 720.0 EUR。
//
// 示例 2：
//
// 输入： initialCurrency = "NGN", pairs1 = [["NGN","EUR"]], rates1 = [9.0], pairs2 = [["NGN","EUR"]], rates2 = [6.0]
//
// 输出： 1.50000
//
// 解释：
//
// 在第 1 天将 NGN 换成 EUR，并在第 2 天用反向汇率将 EUR 换回 NGN，可以最大化最终的 NGN 数量。
//
// 示例 3：
//
// 输入： initialCurrency = "USD", pairs1 = [["USD","EUR"]], rates1 = [1.0], pairs2 = [["EUR","JPY"]], rates2 = [10.0]
//
// 输出： 1.00000
//
// 解释：
//
// 在这个例子中，不需要在任何一天进行任何兑换。
//
// 提示：
//
// - 1 <= initialCurrency.length <= 3
//
// - initialCurrency 仅由大写英文字母组成。
//
// - 1 <= n == pairs1.length <= 10
//
// - 1 <= m == pairs2.length <= 10
//
// - pairs1[i] == [startCurrency_i, targetCurrency_i]
//
// - pairs2[i] == [startCurrency_i, targetCurrency_i]
//
// - 1 <= startCurrency_i.length, targetCurrency_i.length <= 3
//
// - startCurrency_i 和 targetCurrency_i 仅由大写英文字母组成。
//
// - rates1.length == n
//
// - rates2.length == m
//
// - 1.0 <= rates1[i], rates2[i] <= 10.0
//
// - 输入保证两个转换图在各自的天数中没有矛盾或循环。
//
// - 输入保证输出 最大 为 5 * 10^10。
//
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
