// clang-format off
// ============================================================================
// 1237. 找出给定方程的正整数解 - 方法一：枚举 + 二分查找
//
// 【算法思路】
// 由于 f(x, y) 对两个自变量均严格单调递增，固定 x 后 f(x, y) 关于 y 严格递增。
// 外层枚举正整数 x，内层在 y 的取值范围内二分查找满足 f(x, y) >= z 的最小 y。
// 若二分收敛后恰好满足 f(x, y) == z，则将数对 [x, y] 加入结果列表。
//
// 【图示推演】
// f(x, y) = x + y, z = 5
// x=1: 在 y in [1..1000] 二分首个 1+y >= 5 -> y=4, f(1,4)=5 命中
// x=2: 二分首个 2+y >= 5 -> y=3, f(2,3)=5 命中
// x=3 -> y=2; x=4 -> y=1; x>=5 时 f(x,1) > 5 均不命中
//
// 【复杂度分析】
// 时间复杂度：O(M log M)，其中 M 为枚举上界（1000 或 z）。
// 空间复杂度：O(1)，不计返回值仅使用常数额外空间。
// ============================================================================
// clang-format on

/*
 * // This is the custom function interface.
 * // You should not implement it, or speculate about its implementation
 * class CustomFunction {
 * public:
 *     // Returns f(x, y) for any given positive integers x and y.
 *     // Note that f(x, y) is increasing with respect to both x and y.
 *     // i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
 *     int f(int x, int y);
 * };
 */

class Solution {
public:
    vector<vector<int>> findSolution(CustomFunction& customfunction, int z) {
        vector<vector<int>> ans;
        for (int x = 1; x <= 1000; ++x) {
            // 固定 x，在 [1, 1000] 区间内对 y 进行二分查找
            int l = 1, r = 1000;
            while (l < r) {
                int mid = (l + r) >> 1;
                // 寻找满足 f(x, mid) >= z 的最小 y
                if (customfunction.f(x, mid) >= z) {
                    r = mid;
                } else {
                    l = mid + 1;
                }
            }
            // 验证二分收敛位置是否恰好等于目标值 z
            if (customfunction.f(x, l) == z) {
                ans.push_back({x, l});
            }
        }
        return ans;
    }
};