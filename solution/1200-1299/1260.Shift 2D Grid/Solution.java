// clang-format off
// ============================================================================
// 1260. 二维网格迁移 - 方法一：二维数组展开
//
// 【算法思路】
// 将 m x n 的二维网格按行优先顺序展平为长度为 m * n 的一维数组，每次迁移操作恰好等价于将一维数组整体循环右移 1 位。
// 因此迁移 k 次后，原坐标 (i, j) 对应的一维下标 i * n + j 会移动到新下标 idx = (i * n + j + k) % (m * n)。
// 再将 idx 还原为二维坐标 (idx / n, idx % n)，直接将 grid[i][j] 填入新矩阵 ans[x][y] 即可。
//
// 【图示推演】
// grid = [[1,2,3],[4,5,6],[7,8,9]] (m=3, n=3), k = 1
// 展平: [1,2,3,4,5,6,7,8,9] 循环右移 1 位 -> [9,1,2,3,4,5,6,7,8]
// 还原 3x3: [[9,1,2],[3,4,5],[6,7,8]]
//
// 【复杂度分析】
// 时间复杂度：O(m * n)，遍历二维网格一次直接计算每个元素的目标位置。
// 空间复杂度：O(1)，不计返回的结果矩阵仅使用常数额外空间。
// ============================================================================
// clang-format on

class Solution {
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < m; ++i) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j < n; ++j) {
                row.add(0);
            }
            ans.add(row);
        }
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 按行优先展平并循环右移 k 位得到新下标 idx
                int idx = (i * n + j + k) % (m * n);
                // 将一维下标映射回二维坐标 (x, y)
                int x = idx / n, y = idx % n;
                // 将原元素放置到迁移后的目标位置
                ans.get(x).set(y, grid[i][j]);
            }
        }
        return ans;
    }
}