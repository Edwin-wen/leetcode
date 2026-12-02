// clang-format off
// ============================================================================
// 970. 强整数 - 方法一：哈希表 + 枚举
//
// 【算法思路】
// 强整数形如 x^i + y^j <= bound（i, j >= 0）。由于 bound <= 10^6 且 2^20 = 1048576 > 10^6，当底数 >= 2 时幂次最多不超过 20 步。
// 直接用两层循环分别累乘枚举 a = x^i 与 b = y^j（满足 a <= bound 且 a + b <= bound），将合法和 a + b 存入哈希集合自动去重。
// 特别地，若 x == 1 或 y == 1，对应幂值恒为 1，必须在首轮结束后立即 break，防止死循环。
//
// 【图示推演】
// 以 x = 2, y = 3, bound = 10 为例枚举 (a=2^i, b=3^j)：
//   a = 1：b = 1 -> 2, b = 3 -> 4, b = 9 -> 10（下一轮 b=27 超界）
//   a = 2：b = 1 -> 3, b = 3 -> 5, b = 9 -> 11 > 10（停止）
//   a = 4：b = 1 -> 5, b = 3 -> 7
//   a = 8：b = 1 -> 9
//   集合去重得 {2, 3, 4, 5, 7, 9, 10}。
//
// 【复杂度分析】
// 时间复杂度 O(log^2(bound))，空间复杂度 O(log^2(bound))（底数 >= 2 时各自至多枚举 O(log(bound)) 项）。
// ============================================================================
// clang-format on

class Solution {
public:
    vector<int> powerfulIntegers(int x, int y, int bound) {
        unordered_set<int> ans;
        // 外层累乘枚举 x^i，不超过 bound
        for (int a = 1; a <= bound; a *= x) {
            // 内层累乘枚举 y^j，保持两项之和不超过 bound
            for (int b = 1; a + b <= bound; b *= y) {
                ans.insert(a + b);
                // 底数 y 为 1 时 y^j 恒为 1，直接跳出防死循环
                if (y == 1) {
                    break;
                }
            }
            // 底数 x 为 1 时 x^i 恒为 1，执行一轮后即退出外层循环
            if (x == 1) {
                break;
            }
        }
        return vector<int>(ans.begin(), ans.end());
    }
};