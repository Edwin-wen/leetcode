// clang-format off
// ============================================================================
// 1801. 积压订单中的订单总数 - 方法一：优先队列（大小根堆） + 模拟
//
// 【算法思路】
// 采购订单需要匹配价格最低且不超过报价的积压销售订单，销售订单需要匹配价格最高且不低于报价的积压采购订单。
// 因此使用小根堆 sell 维护积压销售订单，大根堆 buy 维护积压采购订单，堆中存储 (价格, 数量) 二元组。
// 按顺序处理每笔订单：不断弹出堆顶最优对手盘抵消数量，若对手盘有剩余则重新放回堆中；
// 若当前订单仍有剩余则入对应堆。最后将两堆中所有剩余数量求和并对 10^9 + 7 取模。
//
// 【图示推演】
// 示例: orders = [[10,5,0], [15,2,1], [25,1,1], [30,4,0]]
//   [10,5,0](买): sell 空 -> buy={(10,5)}
//   [15,2,1](卖): buy 顶 10 < 15 -> sell={(15,2)}
//   [25,1,1](卖): buy 顶 10 < 25 -> sell={(15,2),(25,1)}
//   [30,4,0](买): 抵消 (15,2) 剩 2，抵消 (25,1) 剩 1 -> buy={(30,1),(10,5)}
// 最终积压总数 = 1 + 5 = 6。
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，每笔订单最多入堆出堆常数次。
// 空间复杂度：O(n)，两堆最多存储 O(n) 条积压记录。
// ============================================================================
// clang-format on

class Solution {
public:
    int getNumberOfBacklogOrders(vector<vector<int>>& orders) {
        using pii = pair<int, int>;
        // 小根堆维护积压销售订单，大根堆维护积压采购订单
        priority_queue<pii, vector<pii>, greater<pii>> sell;
        priority_queue<pii> buy;
        for (auto& e : orders) {
            int p = e[0], a = e[1], t = e[2];
            if (t == 0) {
                // 采购订单循环匹配价格不高于报价的最低卖单
                while (a && !sell.empty() && sell.top().first <= p) {
                    auto [x, y] = sell.top();
                    sell.pop();
                    if (a >= y) {
                        a -= y;
                    } else {
                        sell.push({x, y - a});
                        a = 0;
                    }
                }
                if (a) {
                    buy.push({p, a});
                }
            } else {
                // 销售订单循环匹配价格不低于报价的最高买单
                while (a && !buy.empty() && buy.top().first >= p) {
                    auto [x, y] = buy.top();
                    buy.pop();
                    if (a >= y) {
                        a -= y;
                    } else {
                        buy.push({x, y - a});
                        a = 0;
                    }
                }
                if (a) {
                    sell.push({p, a});
                }
            }
        }
        long ans = 0;
        // 累加两堆中剩余积压订单数量并取模
        while (!buy.empty()) {
            ans += buy.top().second;
            buy.pop();
        }
        while (!sell.empty()) {
            ans += sell.top().second;
            sell.pop();
        }
        const int mod = 1e9 + 7;
        return ans % mod;
    }
};