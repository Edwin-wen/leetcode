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

/**
 * @param {number[][]} matrix
 * @param {number} target
 * @return {boolean}
 */
var searchMatrix = function (matrix, target) {
    const n = matrix[0].length;
    for (const row of matrix) {
        // 在当前有序行中二分查找目标值应插入的最左索引
        const j = _.sortedIndex(row, target);
        // 校验位置有效且该处元素等于 target
        if (j < n && row[j] == target) {
            return true;
        }
    }
    return false;
};
