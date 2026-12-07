// clang-format off
// ============================================================================
// 302. 包含全部黑色像素的最小矩形 - 方法一：四边界二分查找
//
// 【题目描述】
// 图片在计算机处理中往往是使用二维矩阵来表示的。
//
// 给你一个大小为 m x n 的二进制矩阵 image 表示一张黑白图片，0 代表白色像素，1 代表黑色像素。
//
// 黑色像素相互连接，也就是说，图片中只会有一片连在一块儿的黑色像素。像素点是水平或竖直方向连接的。
//
// 给你两个整数 x 和 y 表示某一个黑色像素的位置，请你找出包含全部黑色像素的最小矩形（与坐标轴对齐），并返回该矩形的面积。
//
// 你必须设计并实现一个时间复杂度低于 O(mn) 的算法来解决此问题。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：image = [["0","0","1","0"],["0","1","1","0"],["0","1","0","0"]], x = 0, y = 2
// 输出：6
//
// 示例 2：
//
// 输入：image = [["1"]], x = 0, y = 0
// 输出：1
//
// 提示：
//
// - m == image.length
//
// - n == image[i].length
//
// - 1 <= m, n <= 100
//
// - image[i][j] 为 '0' 或 '1'
//
// - 1 <= x < m
//
// - 1 <= y < n
//
// - image[x][y] == '1'
//
// - image 中的黑色像素仅形成一个 组件
//
// 【算法思路】
// 已知图像中所有黑色像素 ('1') 仅构成一个连通块，且给定其中某个黑像素坐标 (x, y)。
// 将所有黑像素投影到行轴与列轴上，由于连通性，包含 '1' 的行必然是一段连续区间 [u, d]（且 x ∈ [u, d]），包含 '1' 的列必然是一段连续区间 [l, r]（且 y ∈ [l, r]）。
// 因此具有单调二段性，可以分别在 [0, x] 二分上界 u、[x, m - 1] 二分下界 d、[0, y] 二分左界 l、[y, n - 1] 二分右界 r。每次 check 只需扫描对应行或列是否含有 '1'，最终最小矩形面积为 (d - u + 1) * (r - l + 1)。
//
// 【图示推演】
// 示例：image = [「0010」, 「0110」, 「0100」], (x, y) = (0, 2)
// 上界 u ∈ [0, 0] -> u = 0;  下界 d ∈ [0, 2] 二分检查各行含'1' -> d = 2
// 左界 l ∈ [0, 2] 二分检查各列含'1' -> l = 1;  右界 r ∈ [2, 3] -> r = 2
// 矩形高 = 2 - 0 + 1 = 3, 宽 = 2 - 1 + 1 = 2 -> 面积 = 3 * 2 = 6
//
// 【复杂度分析】
// - 时间复杂度：O(n log m + m log n)，上下界二分 O(log m) 次每次扫行 O(n)，左右界二分 O(log n) 次每次扫列 O(m)。
// - 空间复杂度：O(1)，仅使用常数个边界变量。
// ============================================================================
// clang-format on

class Solution {

    public int minArea(char[][] image, int x, int y) {
        int m = image.length, n = image[0].length;
        int left = 0, right = x;
        // 在 [0, x] 区间二分最上行边界 u（向右逼近首个含 '1' 的行）
        while (left < right) {
            int mid = (left + right) >> 1;
            int c = 0;
            while (c < n && image[mid][c] == '0') {
                ++c;
            }
            if (c < n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        int u = left;
        left = x;
        right = m - 1;
        // 在 [x, m - 1] 区间二分最下行边界 d（向左逼近最后含 '1' 的行）
        while (left < right) {
            int mid = (left + right + 1) >> 1;
            int c = 0;
            while (c < n && image[mid][c] == '0') {
                ++c;
            }
            if (c < n) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        int d = left;
        left = 0;
        right = y;
        // 在 [0, y] 区间二分最左列边界 l
        while (left < right) {
            int mid = (left + right) >> 1;
            int r = 0;
            while (r < m && image[r][mid] == '0') {
                ++r;
            }
            if (r < m) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        int l = left;
        left = y;
        right = n - 1;
        // 在 [y, n - 1] 区间二分最右列边界 r
        while (left < right) {
            int mid = (left + right + 1) >> 1;
            int r = 0;
            while (r < m && image[r][mid] == '0') {
                ++r;
            }
            if (r < m) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        int r = left;
        return (d - u + 1) * (r - l + 1);
    }
}