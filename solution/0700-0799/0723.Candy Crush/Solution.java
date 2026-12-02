// clang-format off
// ============================================================================
// 723. 粉碎糖果 - 方法一：模拟（负数原地标记 + 重力下落）
//
// 【算法思路】
// 题目要求每一轮同时粉碎所有水平或垂直方向连续出现 3 个及以上的同种糖果，然后上方糖果统一垂直下落填补空位，并循环直到整个棋盘再无三连可消。
// 核心技巧是「原地取负标记」：由于糖果编号均为正整数（0 表示空位），不能在横向扫描时直接把糖果清零，否则纵向扫描时同一交叉点会因被提前清零而漏判。
// 每轮模拟分为三步：
// 1) 横向标记：遍历每行长度为 3 的连续窗口，若值非 0 且三者绝对值相等，将它们统一置为 -abs(val)；
// 2) 纵向标记：同样用 abs 比较每列连续三个格子，将匹配的三连统一置为 -abs(val)，同时记录标志 run = true；
// 3) 重力下落（若 run 为 true）：对每一列用双指针从底部 m - 1 向上扫描，把所有正数（未被粉碎的糖果）依次写回底部写指针 k 处，最后把 k 及以上剩余位置全部填 0。
//
// 【图示推演】
// 示例某列从上到下：[1, 2, 2, 2, 3]（第 1..3 行纵向三连 2）
// 1) 标记阶段：[1, -2, -2, -2, 3]，run = true
// 2) 下落阶段（从底向上写正数）：
//    i=4 (3>0) -> 写入 k=4 -> k=3
//    i=3,2,1 (<=0) -> 跳过
//    i=0 (1>0) -> 写入 k=3 -> k=2
// 3) 剩余 k=2..0 全部补 0 -> 新列 [0, 0, 0, 1, 3]，进入下一轮检查
//
// 【复杂度分析】
// - 时间复杂度：O(m^2 * n^2)，每轮扫描与下落耗时 O(m * n)，每次有效消除至少消去 3 颗糖果，最多进行 O(m * n) 轮。
// - 空间复杂度：O(1)，全程在原矩阵 board 上利用负号原地标记并覆盖下落。
// ============================================================================
// clang-format on

class Solution {
    public int[][] candyCrush(int[][] board) {
        int m = board.length, n = board[0].length;
        boolean run = true;

        while (run) {
            run = false;
            for (int i = 0; i < m; i++) {
                for (int j = 2; j < n; j++) {
                    // 横向检查连续三格绝对值是否非零且相等，满足则全部取负标记
                    if (board[i][j] != 0 && Math.abs(board[i][j]) == Math.abs(board[i][j - 1])
                        && Math.abs(board[i][j]) == Math.abs(board[i][j - 2])) {
                        run = true;
                        int val = Math.abs(board[i][j]);
                        board[i][j] = board[i][j - 1] = board[i][j - 2] = -val;
                    }
                }
            }
            for (int j = 0; j < n; j++) {
                for (int i = 2; i < m; i++) {
                    // 纵向检查三连并取负标记，确保交叉消除不遗漏
                    if (board[i][j] != 0 && Math.abs(board[i][j]) == Math.abs(board[i - 1][j])
                        && Math.abs(board[i][j]) == Math.abs(board[i - 2][j])) {
                        run = true;
                        int val = Math.abs(board[i][j]);
                        board[i][j] = board[i - 1][j] = board[i - 2][j] = -val;
                    }
                }
            }
            if (run) {
                for (int j = 0; j < n; j++) {
                    int k = m - 1;
                    // 每列自底向上搬移正数糖果完成下落，顶部剩余空位填 0
                    for (int i = m - 1; i >= 0; i--) {
                        if (board[i][j] > 0) {
                            board[k][j] = board[i][j];
                            k--;
                        }
                    }
                    while (k >= 0) {
                        board[k][j] = 0;
                        k--;
                    }
                }
            }
        }

        return board;
    }
}