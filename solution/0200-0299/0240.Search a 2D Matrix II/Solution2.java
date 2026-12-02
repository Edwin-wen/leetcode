// clang-format off
// ============================================================================
// 240. 搜索二维矩阵 II - 方法二：从左下角或右上角搜索
//
// 【算法思路】
// 矩阵同时具备「行递增」与「列递增」双重单调性。若从左下角 (m - 1, 0)（或右上角 (0, n - 1)）出发，两个移动方向恰好分别对应数值单调减小与单调增大，构成类似二叉搜索树（Z 字形查找）的决策路径。
// 以左下角为例：若 matrix[i][j] == target 直接返回 true；若 matrix[i][j] > target，说明当前行右侧元素也均大于 target，只能向上排除整行（i--）；若 matrix[i][j] < target，说明当前列上方元素也均小于 target，只能向右排除整列（j++）。
//
// 【图示推演】
// 以 matrix 起点左下角 (4, 0)=18，target = 5 为例：
//   (4,0)=18 > 5  -> 上移排除第4行
//   (3,0)=10 > 5  -> 上移排除第3行
//   (2,0)=3  < 5  -> 右移排除第0列
//   (2,1)=6  > 5  -> 上移排除第2行
//   (1,1)=5 == 5  -> 命中返回 true！
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，每次比较都会排除一整行或一整列，最多移动 m + n 步。
// 空间复杂度：O(1)，仅使用行列两个坐标指针。
// ============================================================================
// clang-format on

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int i = m - 1, j = 0;
        // 从左下角开始利用行列双向有序性逐步淘汰一整行或一整列
        while (i >= 0 && j < n) {
            if (matrix[i][j] == target) {
                return true;
            }
            // matrix[i][j] > target 说明当前行从 j 往右全大于 target，行号上移
            if (matrix[i][j] > target) {
                --i;
            } else {
                // matrix[i][j] < target 说明当前列从 i 往上全小于 target，列号右移
                ++j;
            }
        }
        return false;
    }
}