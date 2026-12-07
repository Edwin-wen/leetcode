// clang-format off
// ============================================================================
// 2706. 购买两块巧克力 - 方法二：一次遍历
//
// 【算法思路】
// 不需要对整个数组排序，只需在一次线性扫描中维护当前最小值 a 和次小值 b。
// 遍历每个价格 x：若 x < a 则更新次小值 b = a、最小值 a = x；否则若 x < b 则更新 b = x。最后计算 cost = a + b 并判断余额。
//
// 【图示推演】
// 以 prices = [3, 2, 3], money = 3 为例：
//   初始: a = inf, b = inf
//   x = 3 -> a = 3, b = inf
//   x = 2 -> a = 2, b = 3
//   x = 3 -> a = 2, b = 3
//   cost = 2 + 3 = 5 > money(3) -> 返回 3
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅遍历数组一次。
// 空间复杂度：O(1)，仅使用常数个变量。
// ============================================================================
// clang-format on

class Solution {
public:
    int buyChoco(vector<int>& prices, int money) {
        // 初始化最小值 a 与次小值 b
        int a = 1000, b = 1000;
        for (int x : prices) {
            // 发现更小值时顺次更新 b 和 a
            if (x < a) {
                b = a;
                a = x;
            } else if (x < b) {
                b = x;
            }
        }
        // 计算最小两块的总花费并判断余额
        int cost = a + b;
        return money < cost ? money : money - cost;
    }
};