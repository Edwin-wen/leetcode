// clang-format off
// ============================================================================
// 74. 搜索二维矩阵 - 方法一：二分查找
//
// 【题目描述】
// 给你一个满足下述两条属性的 m x n 整数矩阵：
//
// - 每行中的整数从左到右按非严格递增顺序排列。
//
// - 每行的第一个整数大于前一行的最后一个整数。
//
// 给你一个整数 target ，如果 target 在矩阵中，返回 true ；否则，返回 false 。
//
// 你必须编写一个时间复杂度为 O(log(m * n)) 的解决方案。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 3
// 输出：true
//
// 示例 2：
//
// [图示见题面]
//
// 输入：matrix = [[1,3,5,7],[10,11,16,20],[23,30,34,60]], target = 13
// 输出：false
//
// 提示：
//
// - m == matrix.length
//
// - n == matrix[i].length
//
// - 1 <= m, n <= 100
//
// - -10^4 <= matrix[i][j], target <= 10^4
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
public:
    bool searchMatrix(vector<vector<int>>& matrix, int target) {
        int m = matrix.size(), n = matrix[0].size();
        int left = 0, right = m * n - 1;
        while (left < right) {
            // 在逻辑一维区间 [0, m*n-1] 上取中点
            int mid = left + right >> 1;
            // 将一维下标映射回二维矩阵行列坐标 (x, y)
            int x = mid / n, y = mid % n;
            // 二分查找首个大于等于 target 的位置，结束时核验是否相等
            if (matrix[x][y] >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return matrix[left / n][left % n] == target;
    }
};