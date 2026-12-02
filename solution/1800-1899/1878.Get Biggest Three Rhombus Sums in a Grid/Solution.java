// clang-format off
// ============================================================================
// 1878. 矩阵中最大的三个菱形和 - 方法一：对角线前缀和 + 枚举中心点 + 有序集合
//
// 【算法思路】
// 预处理两条对角线方向的前缀和：s1[i][j] 为左上到右下对角线前缀和，s2[i][j] 为右上到左下对角线前缀和（1-indexed）。
// 枚举每个格子 (i, j) 作为菱形中心及合法半径 k，利用 s1、s2 在 O(1) 时间内求出四条边之和并修正上下顶点的重复/遗漏计算。
// 用有序集合去重并只保留最大的 3 个菱形和，最后降序返回。
//
// 【图示推演】
// 中心 (i, j)，半径 k 的菱形四个顶点: 上(i-k,j) 下(i+k,j) 左(i,j-k) 右(i,j+k)
//       上(i-k,j)
//     c ╱       ╲ b      a = s1[i+k][j] - s1[i][j-k] (左下边)
// 左(i,j-k)   右(i,j+k)  b = s1[i][j+k] - s1[i-k][j] (右上边)
//     a ╲       ╱ d      c = s2[i][j-k] - s2[i-k][j] (左上边)
//       下(i+k,j)        d = s2[i+k][j] - s2[i][j+k] (右下边)
// 总和 = a + b + c + d - grid[下] + grid[上] (消除下顶点重复、补回上顶点)
//
// 【复杂度分析】
// 时间复杂度：O(m * n * min(m, n))，空间复杂度：O(m * n)，其中 m、n 为矩阵行列数。
// ============================================================================
// clang-format on

class Solution {
    public int[] getBiggestThree(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] s1 = new int[m + 1][n + 2];
        int[][] s2 = new int[m + 1][n + 2];
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                // 预处理左上到右下对角线前缀和 s1
                s1[i][j] = s1[i - 1][j - 1] + grid[i - 1][j - 1];
                // 预处理右上到左下对角线前缀和 s2
                s2[i][j] = s2[i - 1][j + 1] + grid[i - 1][j - 1];
            }
        }
        TreeSet<Integer> ss = new TreeSet<>();
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                // 确定以 (i, j) 为中心的最大合法半径 l
                int l = Math.min(Math.min(i - 1, m - i), Math.min(j - 1, n - j));
                ss.add(grid[i - 1][j - 1]);
                for (int k = 1; k <= l; ++k) {
                    int a = s1[i + k][j] - s1[i][j - k];
                    int b = s1[i][j + k] - s1[i - k][j];
                    int c = s2[i][j - k] - s2[i - k][j];
                    int d = s2[i + k][j] - s2[i][j + k];
                    // 汇总四边并修正上下顶点后加入 TreeSet
                    ss.add(a + b + c + d - grid[i + k - 1][j - 1] + grid[i - k - 1][j - 1]);
                }
                // 维持集合大小不超过 3，弹出最小值
                while (ss.size() > 3) {
                    ss.pollFirst();
                }
            }
        }
        int[] ans = new int[ss.size()];
        for (int i = 0; i < ans.length; ++i) {
            ans[i] = ss.pollLast();
        }
        return ans;
    }
}