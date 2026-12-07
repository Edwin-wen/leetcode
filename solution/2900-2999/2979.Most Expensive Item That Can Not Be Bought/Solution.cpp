// clang-format off
// ============================================================================
// 2979. 最贵的无法购买的商品 - 方法一：Chicken McNugget 定理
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