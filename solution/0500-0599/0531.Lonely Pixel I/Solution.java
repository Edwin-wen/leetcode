// clang-format off
// ============================================================================
// 531. 孤独像素 I - 方法一：行列计数 + 二次遍历
//
// 【算法思路】
// 位置 (i, j) 上的黑色像素 「B」 是孤独像素，当且仅当第 i 行只有 1 个 「B」 且第 j 列也只有 1 个 「B」。
// 第一遍扫描整个矩阵，使用 rows[i] 与 cols[j] 分别统计第 i 行和第 j 列中 「B」 的出现次数。
// 第二遍扫描矩阵，若某个格子为 「B」 且同时满足 rows[i] == 1 与 cols[j] == 1，则将答案加 1。
//
// 【图示推演】
// 示例：picture = [[「W」,「W」,「B」], [「W」,「B」,「W」], [「B」,「W」,「W」]]
// 第一遍统计：rows = [1, 1, 1], cols = [1, 1, 1]
// 第二遍判定：(0,2),(1,1),(2,0) 均为 「B」 且所在行列计数均为 1 -> 返回 ans = 3
//
// 【复杂度分析】
// - 时间复杂度：O(m * n)，两次遍历 m x n 矩阵。
// - 空间复杂度：O(m + n)，需要长度分别为 m 和 n 的行列计数数组。
// ============================================================================
// clang-format on

class Solution {
    public int findLonelyPixel(char[][] picture) {
        int m = picture.length, n = picture[0].length;
        int[] rows = new int[m];
        int[] cols = new int[n];
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 第一次遍历统计各行、各列的黑色像素数量
                if (picture[i][j] == 'B') {
                    ++rows[i];
                    ++cols[j];
                }
            }
        }
        int ans = 0;
        // 第二次遍历统计满足行列独立性的黑色像素
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 当前为 「B」 且同行同列仅此一个黑像素时计入答案
                if (picture[i][j] == 'B' && rows[i] == 1 && cols[j] == 1) {
                    ++ans;
                }
            }
        }
        return ans;
    }
}