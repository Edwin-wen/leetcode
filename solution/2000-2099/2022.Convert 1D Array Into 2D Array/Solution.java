// clang-format off
// ============================================================================
// 2022. 将一维数组转变成二维数组 - 方法一：模拟
//
// 【算法思路】
// 首先校验元素总数是否匹配：若 m * n != original.length，则无法构成 m x n 的二维数组，直接返回空数组。
// 否则按行主序将 original 每连续 n 个元素切分（或映射下标 i * n + j）填入第 i 行即可。
//
// 【图示推演】
// 以 original = [1, 2, 3, 4], m = 2, n = 2 为例：
//   校验：2 * 2 == 4 ✓
//   第 0 行：original[0..2) = [1, 2]
//   第 1 行：original[2..4) = [3, 4]  ==> [[1, 2], [3, 4]]
//
// 【复杂度分析】
// 时间复杂度：O(mn)，遍历并写入全部元素。
// 空间复杂度：O(1)（不计返回值所占空间）。
// ============================================================================
// clang-format on

class Solution {
    public int[][] construct2DArray(int[] original, int m, int n) {
        // 若元素总数不等于 m * n 则返回空二维数组
        if (m * n != original.length) {
            return new int[0][0];
        }
        int[][] ans = new int[m][n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 按行主序将一维元素映射填入二维数组
                ans[i][j] = original[i * n + j];
            }
        }
        return ans;
    }
}