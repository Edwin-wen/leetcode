// clang-format off
// ============================================================================
// 74. 搜索二维矩阵 - 方法一：二分查找
//
// 【算法思路】
// 矩阵每行递增，且上一行末尾严格小于下一行开头，因此按行首尾相接后整体是一个长度为 m * n 的有序一维序列。
// 无需真正分配一维数组，只需在下标区间 [0, m * n - 1] 上二分查找：
// 每次将逻辑一维下标 mid 通过 x = mid / n、y = mid % n 映射为矩阵坐标，再与 target 比较并收缩搜索范围。
//
// 【图示推演】
// 以 matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3 (m=3, n=4) 为例：
// 一维视图下标 0..11：[1, 3, 5, 7 | 10, 11, 16, 20 | 23, 30, 34, 60]
// 第 1 轮：left=0, right=11 -> mid=5 -> (1, 1)=11 >= 3 -> right=5
// 第 2 轮：left=0, right=5  -> mid=2 -> (0, 2)=5  >= 3 -> right=2
// 第 3 轮：left=0, right=2  -> mid=1 -> (0, 1)=3  >= 3 -> right=1
// 第 4 轮：left=0, right=1  -> mid=0 -> (0, 0)=1  <  3 -> left=1 退出，matrix[0][1] == 3 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(log(mn))，标准二分查找；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int m = matrix.length, n = matrix[0].length;
        int left = 0, right = m * n - 1;
        while (left < right) {
            // 取虚拟一维序列的中点 mid
            int mid = (left + right) >> 1;
            // 利用列数 n 将逻辑下标还原为二维坐标 (x, y)
            int x = mid / n, y = mid % n;
            // 收缩区间查找第一个 >= target 的元素，循环结束后判等
            if (matrix[x][y] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return matrix[left / n][left % n] == target;
    }
}