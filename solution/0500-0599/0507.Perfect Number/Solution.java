// clang-format off
// ============================================================================
// 507. 完美数 - 方法一：平方根内枚举成对因子
//
// 【算法思路】
// 1 没有小于自身的正因子（真因子和为 0 != 1），首先特判返回 false。
// 对于 num > 1，由于因子总是成对出现 (i, num / i)，只需从 i = 2 枚举到 floor(sqrt(num))：若 i 整除 num，累加 i，并在 i != num / i 时同时累加配对因子 num / i（1 已预先计入和 s = 1）。
//
// 【图示推演】
// 以 num = 28 为例：
// 初值 s = 1（已包含真因子 1）
// i = 2：28 % 2 == 0 -> s += 2 + 14 -> s = 17
// i = 4：28 % 4 == 0 -> s += 4 + 7 -> s = 28，下轮 i=6 > 28/6 结束，返回 true
//
// 【复杂度分析】
// 时间复杂度 O(sqrt(num))，空间复杂度 O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean checkPerfectNumber(int num) {
        // 特判 num == 1 时无真因子，直接返回 false
        if (num == 1) {
            return false;
        }
        int s = 1;
        // 从 2 到 sqrt(num) 枚举因子对
        for (int i = 2; i <= num / i; ++i) {
            if (num % i == 0) {
                s += i;
                // 当 num 为完全平方数时防止 sqrt(num) 被加两次
                if (i != num / i) {
                    s += num / i;
                }
            }
        }
        return s == num;
    }
}
