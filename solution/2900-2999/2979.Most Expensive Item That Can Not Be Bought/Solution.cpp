// clang-format off
// ============================================================================
// 2979. 最贵的无法购买的商品 - 方法一：Chicken McNugget 定理
//
// 【题目描述】
// 给定两个 不同的质数 primeOne 和 primeTwo。
//
// Alice 和 Bob 正在逛市场。该市场有 无数种 商品，对于 任何 正整数 x，都存在一个价格为 x 的物品。Alice 想从市场里买一些东西送给 Bob。她有 无数个 面值为 primeOne 和 primeTwo 的硬币。她想知道她 无法 用她拥有的硬币购买的 最贵 商品的价格。
//
// 返回 Alice 无法买给 Bob 的 最贵 商品的价格。
//
// 示例 1:
//
// 输入：primeOne = 2, primeTwo = 5
// 输出：3
// 解释：无法购买的商品的价格有 [1,3]。所有价格大于 3 的商品都可以通过组合使用面额为 2 和 5 的硬币购买。
//
// 示例 2:
//
// 输入：primeOne = 5, primeTwo = 7
// 输出：23
// 解释：无法购买的商品的价格有 [1,2,3,4,6,8,9,11,13,16,18,23]。所有价格大于 23 的商品都可以购买。
//
// 提示：
//
// - 1 < primeOne, primeTwo < 10^4
//
// - primeOne, primeTwo 都是质数。
//
// - primeOne * primeTwo < 10^5
//
// 【算法思路】
// 题目给定两个不同的质数 primeOne 和 primeTwo，二者必然互质（gcd = 1）。
// 根据数论中的 Chicken McNugget 定理（Frobenius 硬币问题两元情形），两个互质正整数 a、b 无法通过非负整数组合 ax + by 表示的最大正整数为 a * b - a - b。
//
// 【图示推演】
// 以 primeOne = 2, primeTwo = 5 为例：
//   可表示金额：2, 4, 5, 6(2*3), 7(2+5), 8(2*4), 9(2*2+5), ...（>= 4 均可表示）
//   无法表示金额：1, 3 -> 最大值为 3
//   代入公式：2 * 5 - 2 - 5 = 3
//
// 【复杂度分析】
// 时间复杂度：O(1)，直接套用数学公式计算。
// 空间复杂度：O(1)，无额外空间开销。
// ============================================================================
// clang-format on

class Solution {
public:
    int mostExpensiveItem(int primeOne, int primeTwo) {
        // 由 Chicken McNugget 定理，两互质数最大不可表示值为 p1 * p2 - p1 - p2
        return primeOne * primeTwo - primeOne - primeTwo;
    }
};