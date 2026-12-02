// clang-format off
// ============================================================================
// 1954. 收集足够苹果的最小花园周长 - 方法二：数学公式 + 二分查找
//
// 【算法思路】
// 右上角为 (x, x) 的正方形内苹果总数 f(x) = 2x(x + 1)(2x + 1) 随 x 严格单调递增，且当 x = 10^5 时 f(x) > 4 * 10^15 > 10^15。
// 因此在区间 [1, 100000] 上二分查找满足 2x(x + 1)(2x + 1) >= neededApples 的最小整数 x，最终返回周长 8x。
//
// 【图示推演】
// 以 neededApples = 13 为例，在 [1, 100000] 上二分：
//   不断收缩右边界直至区间落入 [1, 2]
//   mid = 1：f(1) = 12 < 13 → l = 2
// 循环结束 l = 2，返回周长 8 * 2 = 16。
//
// 【复杂度分析】
// 时间复杂度：O(log(neededApples^(1/3))) = O(log neededApples)，二分查找对数次迭代。
// 空间复杂度：O(1)，仅使用常数个整型变量。
// ============================================================================
// clang-format on

class Solution {
public:
    long long minimumPerimeter(long long neededApples) {
        long long l = 1, r = 100000;
        while (l < r) {
            long mid = (l + r) >> 1;
            // 苹果总数随 mid 单调递增，二分寻找满足 >= neededApples 的最小半边长
            if (2 * mid * (mid + 1) * (2 * mid + 1) >= neededApples) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }
        // 返回最小周长 8 * l
        return l * 8;
    }
};