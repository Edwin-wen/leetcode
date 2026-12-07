// clang-format off
// ============================================================================
// 1292. 元素和小于等于阈值的正方形的最大边长 - 方法一：二维前缀和 + 二分查找
// 【题目描述】
// 给你一个大小为 m x n 的矩阵 mat 和一个整数阈值 threshold。
//
// 请你返回元素总和小于或等于阈值的正方形区域的最大边长；如果没有这样的正方形区域，则返回 0 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：mat = [[1,1,3,2,4,3,2],[1,1,3,2,4,3,2],[1,1,3,2,4,3,2]], threshold = 4
// 输出：2
// 解释：总和小于或等于 4 的正方形的最大边长为 2，如图所示。
//
// 示例 2：
//
// 输入：mat = [[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2],[2,2,2,2,2]], threshold = 1
// 输出：0
//
// 提示：
//
// - m == mat.length
//
// - n == mat[i].length
//
// - 1 <= m, n <= 300
//
// - 0 <= mat[i][j] <= 10^4
//
// - 0 <= threshold <= 10^5^
//
// 【算法思路】
// 矩阵元素非负，因此正方形区域的元素和随边长增大单调不减：若存在边长为 k 的合法正方形，则必存在边长小于 k 的合法正方形。
// 先预处理二维前缀和数组 s，使任意左上角为 (i, j)、边长为 k 的正方形元素和可在 O(1) 时间内由容斥公式求得。
// 随后在 [0, min(m, n)] 上二分最大可行边长：若 check(mid) 为真则令 l = mid，否则令 r = mid - 1。
// 【图示推演】
// 二维前缀和容斥计算 [i..i+k-1] x [j..j+k-1] 的区域和：
//   sum = s[i+k][j+k] - s[i][j+k] - s[i+k][j] + s[i][j]
// 二分过程（以示例 1 m=3, n=7, threshold=4 为例）：
//   初始 l=0, r=3 -> mid=2 -> 存在左上角 (0,0) 边长 2 的正方形和为 4 <= 4 -> l=2
//   下一轮 mid=3 -> 所有 3x3 正方形和均 > 4 -> r=2 -> 结束返回 2
// 【复杂度分析】
// 时间复杂度：O(mn log(min(m, n)))；空间复杂度：O(mn)，用于存储二维前缀和数组。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private int threshold;
    private int[][] s;

    public int maxSideLength(int[][] mat, int threshold) {
        m = mat.length;
        n = mat[0].length;
        this.threshold = threshold;
        s = new int[m + 1][n + 1];
        for (int i = 1; i <= m; ++i) {
            for (int j = 1; j <= n; ++j) {
                // 预处理二维前缀和数组 s
                s[i][j] = s[i - 1][j] + s[i][j - 1] - s[i - 1][j - 1] + mat[i - 1][j - 1];
            }
        }
        int l = 0, r = Math.min(m, n);
        while (l < r) {
            // 二分最大边长，mid 向上取整避免 l = mid 死循环
            int mid = (l + r + 1) >> 1;
            if (check(mid)) {
                l = mid;
            } else {
                r = mid - 1;
            }
        }
        return l;
    }

    private boolean check(int k) {
        for (int i = 0; i < m - k + 1; ++i) {
            for (int j = 0; j < n - k + 1; ++j) {
                // O(1) 计算以 (i, j) 为左上角、边长为 k 的正方形元素和
                if (s[i + k][j + k] - s[i][j + k] - s[i + k][j] + s[i][j] <= threshold) {
                    return true;
                }
            }
        }
        return false;
    }
}