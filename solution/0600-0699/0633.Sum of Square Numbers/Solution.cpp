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
public:
    bool judgeSquareSum(int c) {
        // 双指针分别从 0 和 sqrt(c) 相向逼近，使用 long long 防平方溢出
        long long a = 0, b = sqrt(c);
        while (a <= b) {
            long long s = a * a + b * b;
            // 平方和恰好等于 c 时找到合法解
            if (s == c) {
                return true;
            }
            // 平方和偏小时增大左指针 a，偏大时减小右指针 b
            if (s < c) {
                ++a;
            } else {
                --b;
            }
        }
        return false;
    }
};