// clang-format off
// ============================================================================
// 378. 有序矩阵中第 K 小的元素 - 方法一：值域二分 + 左下角单调计数
//
// 【算法思路】
// 矩阵每行每列均非递减，因此全局最小值在左上角 matrix[0][0]，全局最大值在右下角 matrix[n-1][n-1]。
// 第 k 小的数必然落在值域 [left, right] = [matrix[0][0], matrix[n-1][n-1]] 内，且满足：
// 矩阵中 <= x 的元素个数 count(x) 关于 x 单调不减，我们要找满足 count(x) >= k 的最小整数 x（下界二分）。
// 如何线性统计 count(mid)？从矩阵左下角 (i = n - 1, j = 0) 出发：
//   - 若 matrix[i][j] <= mid，说明当前第 j 列从第 0 行到第 i 行的共 i + 1 个元素均 <= mid，
//     于是 count += i + 1，并向右移一列（++j）；
//   - 若 matrix[i][j] > mid，说明该元素及其右侧同行元素均大于 mid，于是向上移一行（--i）。
// 每次移动必减少 i 或增加 j，最多走 2n 步即可 O(n) 完成统计。
//
// 【图示推演】
// 示例 matrix = [[1,5,9], [10,11,13], [12,13,15]], k = 8, 值域 [1, 15]：
//   检验 mid = 13（从左下 (2, 0)=12 出发）：
//     (2,0)=12 <= 13 -> count += 3 (共3个), 右移 -> (2,1)=13 <= 13 -> count += 3 (共6个), 右移 -> (2,2)=15 > 13
//     上移 -> (1,2)=13 <= 13 -> count += 2 (共8个), 右移越界结束，count = 8 >= 8 -> true。
//   二分最终收敛到矩阵中真实存在的第 8 小元素 13。
//
// 【复杂度分析】
// 时间复杂度：O(n log(maxVal - minVal))，二分次数为值域跨度的对数，每次计数 O(n)；空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int left = matrix[0][0], right = matrix[n - 1][n - 1];
        // 值域下界二分，收缩到第一个 <= mid 元素数 >= k 的阈值
        while (left < right) {
            int mid = (left + right) >> 1;
            if (check(matrix, mid, k, n)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

    private boolean check(int[][] matrix, int mid, int k, int n) {
        int count = 0;
        // 从左下角开始锯齿形扫描，统计不超过 mid 的元素总量
        int i = n - 1, j = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] <= mid) {
                // 当前列前 i + 1 行都 <= mid，累加后向右进入下一列
                count += (i + 1);
                ++j;
            } else {
                --i;
            }
        }
        return count >= k;
    }
}