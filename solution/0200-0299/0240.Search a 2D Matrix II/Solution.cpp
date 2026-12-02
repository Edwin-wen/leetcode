// clang-format off
// ============================================================================
// 240. 搜索二维矩阵 II - 方法一：二分查找
//
// 【算法思路】
// 矩阵中的每一行从左到右均为升序排列。因此可以逐行遍历矩阵，在当前行内使用二分查找定位第一个大于等于 target 的元素下标 j。
// 若 j 在合法列范围 [0, n-1] 内且满足 row[j] == target，说明目标值存在于矩阵中，立即返回 true；若所有行都没有命中，则返回 false。
//
// 【图示推演】
// 以矩阵前 3 行、target = 5 为例：
//   第 0 行 [1, 4, 7, 11, 15]: lower_bound(5) 得 j=2, row[2]=7 != 5 -> 继续
//   第 1 行 [2, 5, 8, 12, 19]: lower_bound(5) 得 j=1, row[1]=5 == 5 -> 返回 true！
//
// 【复杂度分析】
// 时间复杂度：O(m log n)，其中 m、n 分别为矩阵行数与列数，对 m 行各执行一次二分查找。
// 空间复杂度：O(1)，仅使用常数个临时变量。
// ============================================================================
// clang-format on

class Solution {
public:
    bool searchMatrix(vector<vector<int>>& matrix, int target) {
        for (auto& row : matrix) {
            // 利用每行有序的特性，使用 lower_bound 查找首个大于等于 target 的位置
            int j = lower_bound(row.begin(), row.end(), target) - row.begin();
            // 检查二分下标未越界且精确等于 target 时即可提前返回 true
            if (j < matrix[0].size() && row[j] == target) {
                return true;
            }
        }
        return false;
    }
};