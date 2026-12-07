// clang-format off
// ============================================================================
// 1201. 丑数 III - 方法一：二分查找 + 容斥原理
// 【题目描述】
// 丑数是可以被 a 或 b 或 c 整除的 正整数 。
//
// 给你四个整数：n 、a 、b 、c ，请你设计一个算法来找出第 n 个丑数。
//
// 示例 1：
//
// 输入：n = 3, a = 2, b = 3, c = 5
// 输出：4
// 解释：丑数序列为 2, 3, 4, 5, 6, 8, 9, 10... 其中第 3 个是 4。
//
// 示例 2：
//
// 输入：n = 4, a = 2, b = 3, c = 4
// 输出：6
// 解释：丑数序列为 2, 3, 4, 6, 8, 9, 10, 12... 其中第 4 个是 6。
//
// 示例 3：
//
// 输入：n = 5, a = 2, b = 11, c = 13
// 输出：10
// 解释：丑数序列为 2, 4, 6, 8, 10, 11, 12, 13... 其中第 5 个是 10。
//
// 提示：
//
// - 1 <= n, a, b, c <= 10^9
//
// - 1 <= a * b * c <= 10^18
//
// - 本题结果在 [1, 2 * 10^9] 的范围内
//
// 【算法思路】
// 1. 记 f(x) 为 [1, x] 内能被 a、b 或 c 整除的正整数个数，由容斥原理可得 f(x) = x/a + x/b + x/c - x/lcm(a,b) - x/lcm(b,c) - x/lcm(a,c) + x/lcm(a,b,c)。
// 2. f(x) 随 x 单调不减，第 n 个丑数即为满足 f(x) >= n 的最小正整数 x；在 [1, 2*10^9] 上二分查找即可。
// 【图示推演】
// n = 3, a = 2, b = 3, c = 5 -> lcm: ab=6, bc=15, ac=10, abc=30
// 检验 x = 4: f(4) = 4/2 + 4/3 + 4/5 - 0 - 0 - 0 + 0 = 2 + 1 + 0 = 3 >= 3
// 检验 x = 3: f(3) = 1 + 1 + 0 = 2 < 3 -> 最小满足条件的 x = 4
// 【复杂度分析】
// 时间复杂度：O(log U + log(max(a,b,c)))，U = 2 * 10^9 为二分上界；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
public:
    int nthUglyNumber(int n, int a, int b, int c) {
        // 预处理两两及三者的最小公倍数，供容斥计数使用
        long long ab = lcm(a, b);
        long long bc = lcm(b, c);
        long long ac = lcm(a, c);
        long long abc = lcm(ab, c);
        long long l = 1, r = 2000000000;
        while (l < r) {
            long long mid = (l + r) >> 1;
            // 容斥原理计算 [1, mid] 内的丑数个数并判断是否 >= n
            if (mid / a + mid / b + mid / c - mid / ab - mid / bc - mid / ac + mid / abc >= n) {
                r = mid;
            } else {
                // 丑数不足 n 个，向右收缩左边界
                l = mid + 1;
            }
        }
        return l;
    }

    long long lcm(long long a, long long b) {
        return a * b / gcd(a, b);
    }

    long long gcd(long long a, long long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
};