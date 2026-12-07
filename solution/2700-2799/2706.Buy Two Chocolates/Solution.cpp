// clang-format off
// ============================================================================
// 2706. 购买两块巧克力 - 方法一：排序
//
// 【算法思路】
// 为了在恰好购买两块巧克力后剩余最多钱，最优策略是选择最便宜的两块巧克力。
// 将价格数组升序排序后，前两项之和即为最小总花费 cost；若 cost > money 则无法购买返回 money，否则返回 money - cost。
//
// 【图示推演】
// 以 prices = [1, 2, 2], money = 3 为例：
//   排序后: [1, 2, 2]
//   最小两项之和: cost = 1 + 2 = 3
//   判断: cost <= money (3 <= 3) -> 剩余 3 - 3 = 0
//
// 【复杂度分析】
// 时间复杂度：O(n log n)，排序的时间开销。
// 空间复杂度：O(log n)，排序递归栈空间。
// ============================================================================
// clang-format on

class Solution {
public:
    int buyChoco(vector<int>& prices, int money) {
        // 将价格按升序排序
        sort(prices.begin(), prices.end());
        // 取最便宜的两块巧克力计算最小总花费
        int cost = prices[0] + prices[1];
        return money < cost ? money : money - cost;
    }
};