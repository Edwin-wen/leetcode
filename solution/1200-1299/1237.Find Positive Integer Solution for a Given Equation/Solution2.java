// clang-format off
// ============================================================================
// 1237. 找出给定方程的正整数解 - 方法二：双指针
//
// 【题目描述】
// 给你一个函数 f(x, y) 和一个目标结果 z，函数公式未知，请你计算方程 f(x,y) == z 所有可能的正整数 数对 x 和 y。满足条件的结果数对可以按任意顺序返回。
//
// 尽管函数的具体式子未知，但它是单调递增函数，也就是说：
//
// - f(x, y)
//
// - f(x, y)
//
// 函数接口定义如下：
//
// interface CustomFunction {
// public:
//  // Returns some positive integer f(x, y) for two positive integers x and y based on a formula.
// int f(int x, int y);
// };
//
// 你的解决方案将按如下规则进行评判：
//
// - 判题程序有一个由 CustomFunction 的 9 种实现组成的列表，以及一种为特定的 z 生成所有有效数对的答案的方法。
//
// - 判题程序接受两个输入：function_id（决定使用哪种实现测试你的代码）以及目标结果 z 。
//
// - 判题程序将会调用你实现的 findSolution 并将你的结果与答案进行比较。
//
// - 如果你的结果与答案相符，那么解决方案将被视作正确答案，即 Accepted 。
//
// 示例 1：
//
// 输入：function_id = 1, z = 5
// 输出：[[1,4],[2,3],[3,2],[4,1]]
// 解释：function_id = 1 暗含的函数式子为 f(x, y) = x + y
// 以下 x 和 y 满足 f(x, y) 等于 5：
// x=1, y=4 -> f(1, 4) = 1 + 4 = 5
// x=2, y=3 -> f(2, 3) = 2 + 3 = 5
// x=3, y=2 -> f(3, 2) = 3 + 2 = 5
// x=4, y=1 -> f(4, 1) = 4 + 1 = 5
//
// 示例 2：
//
// 输入：function_id = 2, z = 5
// 输出：[[1,5],[5,1]]
// 解释：function_id = 2 暗含的函数式子为 f(x, y) = x * y
// 以下 x 和 y 满足 f(x, y) 等于 5：
// x=1, y=5 -> f(1, 5) = 1 * 5 = 5
// x=5, y=1 -> f(5, 1) = 5 * 1 = 5
//
// 提示：
//
// - 1
//
// - 1
//
// - 题目保证 f(x, y) == z 的解处于 1 的范围内。
//
// - 在 1 的前提下，题目保证 f(x, y) 是一个 32 位有符号整数。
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