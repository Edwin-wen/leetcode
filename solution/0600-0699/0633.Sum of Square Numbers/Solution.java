// clang-format off
// ============================================================================
// 633. 平方数之和 - 方法一：数学 + 双指针
//
// 【算法思路】
// 不失一般性设 a <= b，则必有 0 <= a <= b <= floor(sqrt(c))。
// 利用单调性使用相向双指针：初始 a = 0, b = floor(sqrt(c))，计算平方和 s = a^2 + b^2。若 s == c 则返回 true；若 s < c 说明和偏小，将 a 右移；若 s > c 说明和偏大，将 b 左移，直至 a > b。
//
// 【图示推演】
// c = 5, 初始 a = 0, b = floor(sqrt(5)) = 2:
//   第1步: s = 0^2 + 2^2 = 4 < 5  -> a++ (a=1)
//   第2步: s = 1^2 + 2^2 = 5 == 5 -> 返回 true
// c = 3, 初始 a = 0, b = 1: s=1<3 -> a=1, s=2<3 -> a=2>b -> false
//
// 【复杂度分析】
// 时间复杂度 O(sqrt(c))，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean judgeSquareSum(int c) {
        // 使用 long 类型避免 a*a + b*b 超出 32 位整数上限
        long a = 0, b = (long) Math.sqrt(c);
        while (a <= b) {
            long s = a * a + b * b;
            // 若两数平方和等于 c 则存在合法组合
            if (s == c) {
                return true;
            }
            // 和偏小右移 a，和偏大左移 b
            if (s < c) {
                ++a;
            } else {
                --b;
            }
        }
        return false;
    }
}