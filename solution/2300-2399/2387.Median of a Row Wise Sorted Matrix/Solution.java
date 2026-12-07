// clang-format off
// ============================================================================
// 2387. 行排序矩阵的中位数 - 方法一：两次二分查找
// 【题目描述】
// 给定一个包含 奇数 个整数的 m x n 矩阵 grid，其中每一行按 非递减 的顺序排序，返回矩阵的 中位数。
//
// 你必须以 O(m * log(n)) 的时间复杂度来解决这个问题。
//
// 示例 1:
//
// 输入: grid = [[1,1,2],[2,3,3],[1,3,4]]
// 输出: 2
// 解释: 矩阵的元素按顺序排列为 1,1,1,2,2,3,3,3,4。中位数是 2。
//
// 示例 2:
//
// 输入: grid = [[1,1,3,3,4]]
// 输出: 3
// 解释: 矩阵的元素按顺序排列为 1,1,3,3,4。中位数是 3。
//
// 提示:
//
// - m == grid.length
//
// - n == grid[i].length
//
// - 1 <= m, n <= 500
//
// - m 和 n 都是奇数。
//
// - 1 <= grid[i][j] <= 10^6
//
// - grid[i] 按非递减顺序排序
//
// 【算法思路】
// 矩阵共有 m*n 个元素（均为奇数），中位数即全局第 target = (m*n + 1) / 2 小的元素。
// 由于元素值域在 [1, 10^6] 且每行非递减，外层对答案值域二分 x，内层对每行二分查找 <= x 的元素个数并求和；若总数 >= target 则缩小右边界，否则增大左边界。
// 【图示推演】
// 以 grid = [[1,1,2],[2,3,3],[1,3,4]] 为例，target = (9+1)/2 = 5：
//   检查 x = 1: 各行 <=1 个数 = 2 + 0 + 1 = 3 < 5 -> left = 2
//   检查 x = 2: 各行 <=2 个数 = 3 + 1 + 1 = 5 >= 5 -> right = 2
//   最终 left == right == 2，中位数为 2
// 【复杂度分析】
// 时间复杂度：O(m log n log M)，其中 M 为矩阵元素值域上限（10^6）。
// 空间复杂度：O(1)，仅使用常数级辅助变量。
// ============================================================================
// clang-format on

class Solution {
    private int[][] grid;

    public int matrixMedian(int[][] grid) {
        this.grid = grid;
        int m = grid.length, n = grid[0].length;
        // 计算中位数对应的目标位次
        int target = (m * n + 1) >> 1;
        int left = 0, right = 1000010;
        while (left < right) {
            int mid = (left + right) >> 1;
            // 外层值域二分：若 <= mid 的个数不少于 target 则收缩右边界
            if (count(mid) >= target) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private int count(int x) {
        int cnt = 0;
        for (var row : grid) {
            int left = 0, right = row.length;
            while (left < right) {
                int mid = (left + right) >> 1;
                // 内层在单行中二分查找首个大于 x 的位置，即 <= x 的数量
                if (row[mid] > x) {
                    right = mid;
                } else {
                    left = mid + 1;
                }
            }
            cnt += left;
        }
        return cnt;
    }
}