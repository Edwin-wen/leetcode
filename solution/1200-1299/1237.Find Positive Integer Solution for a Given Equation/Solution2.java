// clang-format off
// ============================================================================
// 1237. 找出给定方程的正整数解 - 方法二：双指针
//
// 【算法思路】
// 利用 f(x, y) 对 x、y 同时严格单调递增的性质，初始化双指针 x = 1、y = 1000（从矩阵左下/右上角出发）。
// 计算 t = f(x, y)：若 t < z，因减小 y 只会让值更小，故只能增大 x（x++）；若 t > z，因增大 x 只会让值更大，故只能减小 y（y--）。
// 若 t == z，记录数对 [x, y] 并同时移动 x++ 与 y--（固定其一另一侧必不等），直至越界结束。
//
// 【图示推演】
// f(x, y) = x + y, z = 5 (假设从 x=1, y=5 开始)
// (1,5): f=6 > 5 -> y-- 变为 (1,4)
// (1,4): f=5 == 5 -> 记录 [1,4], x++, y-- 变为 (2,3)
// (2,3): f=5 == 5 -> 记录 [2,3], x++, y-- 变为 (3,2) ... 依次收集全部解
//
// 【复杂度分析】
// 时间复杂度：O(M)，其中 M 为坐标上界（1000），每次迭代至少移动一个指针。
// 空间复杂度：O(1)，不计返回值仅使用常数额外空间。
// ============================================================================
// clang-format on

/*
 * // This is the custom function interface.
 * // You should not implement it, or speculate about its implementation
 * class CustomFunction {
 *     // Returns f(x, y) for any given positive integers x and y.
 *     // Note that f(x, y) is increasing with respect to both x and y.
 *     // i.e. f(x, y) < f(x + 1, y), f(x, y) < f(x, y + 1)
 *     public int f(int x, int y);
 * };
 */

class Solution {
    public List<List<Integer>> findSolution(CustomFunction customfunction, int z) {
        List<List<Integer>> ans = new ArrayList<>();
        // 初始化双指针起点 (1, 1000)
        int x = 1, y = 1000;
        while (x <= 1000 && y > 0) {
            int t = customfunction.f(x, y);
            // 值小于 z 时增大 x，大于 z 时减小 y
            if (t < z) {
                x++;
            } else if (t > z) {
                y--;
            } else {
                // 相等时收集解并同步移动 x++、y--
                ans.add(Arrays.asList(x++, y--));
            }
        }
        return ans;
    }
}