// clang-format off
// ============================================================================
// 3765. 完全质数 - 方法一：数学（试除法检验前后缀）
//
// 【算法思路】
// 完全质数要求 num 的每一个十进制前缀和每一个十进制后缀均为质数。
// 实现试除法质数判定函数 isPrime(x)：x < 2 返回 false，否则枚举 2 到 sqrt(x) 检查是否存在因子。
// 将 num 转为字符串 s：第一遍从左到右逐位累加 x = x * 10 + d 构造所有前缀并判质；第二遍从右到左按十进制位权 p 构造所有后缀 x = p * d + x 并判质，任意一个非质数立即返回 false。
//
// 【图示推演】
// 以 num = 23 为例（s = 「23」）：
// 前缀检查: i=0 -> x = 2 (质数); i=1 -> x = 23 (质数)
// 后缀检查: i=1 -> x = 3, p=10 (质数); i=0 -> x = 23, p=100 (质数)
// 所有前缀与后缀均为质数，返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(sqrt(num) * log num)，共有 O(log num) 个前后缀，每次试除判质需 O(sqrt(num))。
// 空间复杂度：O(log num)，用于存储 num 的十进制字符串表示。
// ============================================================================
// clang-format on

class Solution {
public:
    bool completePrime(int num) {
        auto isPrime = [&](int x) {
            if (x < 2) {
                return false;
            }
            // 试除法判断 x 是否为质数，枚举因子至 sqrt(x)
            for (int i = 2; i * i <= x; ++i) {
                if (x % i == 0) {
                    return false;
                }
            }
            return true;
        };

        string s = to_string(num);

        int x = 0;
        for (char c : s) {
            // 从左到右逐位构造十进制前缀并检验是否为质数
            x = x * 10 + (c - '0');
            if (!isPrime(x)) {
                return false;
            }
        }

        x = 0;
        int p = 1;
        for (int i = (int) s.size() - 1; i >= 0; --i) {
            // 从右到左按位权 p 构造十进制后缀并检验是否为质数
            x = p * (s[i] - '0') + x;
            p *= 10;
            if (!isPrime(x)) {
                return false;
            }
        }

        return true;
    }
};
