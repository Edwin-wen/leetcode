// clang-format off
// ============================================================================
// 782. 变为棋盘 - 方法一：规律观察 + 状态压缩
//
// 【题目描述】
// 一个 n x n 的二维网络 board 仅由 0 和 1 组成 。每次移动，你能交换任意两列或是两行的位置。
//
// 返回 将这个矩阵变为 “棋盘” 所需的最小移动次数 。如果不存在可行的变换，输出 -1。
//
// “棋盘” 是指任意一格的上下左右四个方向的值均与本身不同的矩阵。
//
// 示例 1:
//
// [图示见题面]
//
// 输入: board = [[0,1,1,0],[0,1,1,0],[1,0,0,1],[1,0,0,1]]
// 输出: 2
// 解释:一种可行的变换方式如下，从左到右：
// 第一次移动交换了第一列和第二列。
// 第二次移动交换了第二行和第三行。
//
// 示例 2:
//
// [图示见题面]
//
// 输入: board = [[0, 1], [1, 0]]
// 输出: 0
// 解释: 注意左上角的格值为0时也是合法的棋盘，也是合法的棋盘.
//
// 示例 3:
//
// [图示见题面]
//
// 输入: board = [[1, 0], [1, 0]]
// 输出: -1
// 解释: 任意的变换都不能使这个输入变为合法的棋盘。
//
// 提示：
//
// - n == board.length
//
// - n == board[i].length
//
// - 2 <= n <= 30
//
// - board[i][j] 将只包含 0或 1
//
// 【算法思路】
// 行交换和列交换不会改变行内部、列内部各模式的分布。一个合法棋盘中，所有行至多只有两种模式（第一行 rowMask 及其按位取反 revRowMask），所有列同理；同时每行和每列中 0 与 1 的数量必须相等（n 为偶数）或相差 1（n 为奇数），且两种行模式（及列模式）各自占总数的一半（或差 1）。
// 由于 n <= 30，可将第一行和第一列压缩为整数掩码 rowMask、colMask，逐行逐列校验合法性并统计与第一行/第一列相同的数量 sameRow、sameCol。
// 合法后，辅助函数 f(mask, cnt) 计算将行（或列）调整为交错模板 0101... 或 1010... 所需的最少交换次数：每有 2 个错位仅需 1 次交换，即 n/2 - popcount(mask & 0xAAAAAAAA) 或类似与交错掩码 0x55555555 的比对，行列最优交换次数相加即答案。
//
// 【图示推演】
// 示例：board = [[0,1,1,0],[0,1,1,0],[1,0,0,1],[1,0,0,1]], n = 4
// rowMask = (0110)_2 = 6, revRowMask = 9; 4行中 2行=6, 2行=9 -> 合法
// colMask = (1100)_2 = 12, revColMask = 3; 4列中 2列=12, 2列=3 -> 合法
// f(rowMask=6, sameRow=2): 6 与 0101(5)/1010(10) 错位均 2 位 -> 需 1 次行交换
// f(colMask=12, sameCol=2): 12 与 0101(5)/1010(10) 错位均 2 位 -> 需 1 次列交换
// 总最少移动次数 = 1 + 1 = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n^2)，遍历一次 n x n 矩阵编码各行各列掩码，随后位运算为 O(1)。
// - 空间复杂度：O(1)，仅使用整数掩码和计数器。
// ============================================================================
// clang-format on

class Solution {
    private int n;

    public int movesToChessboard(int[][] board) {
        n = board.length;
        int mask = (1 << n) - 1;
        int rowMask = 0, colMask = 0;
        // 压缩首行和首列为二进制掩码
        for (int i = 0; i < n; ++i) {
            rowMask |= board[0][i] << i;
            colMask |= board[i][0] << i;
        }
        int revRowMask = mask ^ rowMask;
        int revColMask = mask ^ colMask;
        int sameRow = 0, sameCol = 0;
        // 逐行逐列验证是否符合「仅两种互补模式」的棋盘必要条件
        for (int i = 0; i < n; ++i) {
            int curRowMask = 0, curColMask = 0;
            for (int j = 0; j < n; ++j) {
                curRowMask |= board[i][j] << j;
                curColMask |= board[j][i] << j;
            }
            if (curRowMask != rowMask && curRowMask != revRowMask) {
                return -1;
            }
            if (curColMask != colMask && curColMask != revColMask) {
                return -1;
            }
            sameRow += curRowMask == rowMask ? 1 : 0;
            sameCol += curColMask == colMask ? 1 : 0;
        }
        int t1 = f(rowMask, sameRow);
        int t2 = f(colMask, sameCol);
        return t1 == -1 || t2 == -1 ? -1 : t1 + t2;
    }

    // 利用 Integer.bitCount 与交错掩码计算将首行/首列变成 01 交错序列的最少交换步数
    private int f(int mask, int cnt) {
        int ones = Integer.bitCount(mask);
        if (n % 2 == 1) {
            if (Math.abs(n - ones * 2) != 1 || Math.abs(n - cnt * 2) != 1) {
                return -1;
            }
            if (ones == n / 2) {
                return n / 2 - Integer.bitCount(mask & 0xAAAAAAAA);
            }
            return (n / 2 + 1) - Integer.bitCount(mask & 0x55555555);
        } else {
            if (ones != n / 2 || cnt != n / 2) {
                return -1;
            }
            int cnt0 = n / 2 - Integer.bitCount(mask & 0xAAAAAAAA);
            int cnt1 = n / 2 - Integer.bitCount(mask & 0x55555555);
            return Math.min(cnt0, cnt1);
        }
    }
}