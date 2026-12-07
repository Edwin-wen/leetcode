// clang-format off
// ============================================================================
// 4014. 应用折扣后的最低总价 - 方法一：贪心 + 排序
// 【算法思路】
// 折扣 d% 作用在价格 p 的商品上可节省 p * d / 100。由排序不等式，将越大的折扣分配给越贵的商品，节省总金额越大、最终总价越低。
// 将 prices 和 discounts 均按升序排序，双指针从末尾倒序配对累加折后价；折扣用尽后，剩余商品按原价累加。
// 【图示推演】
// prices = [10, 30, 21] -> 排序 [10, 21, 30]
// discounts = [50, 60]  -> 排序 [50, 60]
// 配对 30 与 60%: 30 * 0.4 = 12.0
// 配对 21 与 50%: 21 * 0.5 = 10.5
// 剩余商品 10 按原价计入 -> 总价 12.0 + 10.5 + 10 = 32.5
// 【复杂度分析】
// 时间复杂度 O(n log n + m log m)，空间复杂度 O(log n + log m)，n、m 为两数组长度。
// ============================================================================
// clang-format on

class Solution {
public:
    double minPrice(vector<int>& prices, vector<int>& discounts) {
        // 升序排序价格与折扣，便于从大到小贪心配对
        sort(prices.begin(), prices.end());
        sort(discounts.begin(), discounts.end());

        int i = prices.size() - 1;
        int j = discounts.size() - 1;

        double ans = 0;

        while (i >= 0 && j >= 0) {
            // 将当前最大折扣用于当前最贵商品并累加折后价
            ans += prices[i] * (100 - discounts[j]) / 100.0;
            i--;
            j--;
        }

        while (i >= 0) {
            // 折扣已用尽，剩余商品按原价累加
            ans += prices[i];
            i--;
        }

        return ans;
    }
};