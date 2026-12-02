// clang-format off
// ============================================================================
// 36. 有效的数独 - 方法一：一次遍历
//
// 【算法思路】
// 遍历 9 x 9 数独棋盘，只需检查每个已填数字 1..9 在所在行、所在列以及所属 3 x 3 宫内是否已经出现过。
// 使用三张 9 x 9 布尔标记表 row[i][num]、col[j][num]、sub[k][num] 分别记录第 i 行、第 j 列、第 k 宫中数字 num + 1 的出现状态。
// 其中格子 (i, j) 所属九宫格编号为 k = (i ╱ 3) * 3 + (j ╱ 3)。若发现三者任一已标记为 true 则立刻返回 false。
//
// 【图示推演】
// 9x9 棋盘九宫格编号 k = (i╱3)*3 + (j╱3):
//   j: 0..2  3..5  6..8
//   i:0..2 -> k=0 | k=1 | k=2
//   i:3..5 -> k=3 | k=4 | k=5
//   i:6..8 -> k=6 | k=7 | k=8
//   如 (i=4, j=7) 填入 '6' -> num=5, k=1*3+2=5, 校验并置位 row[4][5]、col[7][5]、sub[5][5]
//
// 【复杂度分析】
// 时间复杂度：O(1)（棋盘固定 81 格，记为 O(C)，C = 81）。
// 空间复杂度：O(1)（固定使用 3 * 9 * 9 个布尔标志，记为 O(C)）。
// ============================================================================
// clang-format on

class Solution {
    public boolean isValidSudoku(char[][] board) {
        // 维护行、列、3x3 宫的已出现数字集合
        boolean[][] row = new boolean[9][9];
        boolean[][] col = new boolean[9][9];
        boolean[][] sub = new boolean[9][9];
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 9; ++j) {
                char c = board[i][j];
                if (c == '.') {
                    continue;
                }
                int num = c - '0' - 1;
                // 将坐标映射到对应的 3x3 子块编号 k（0..8）
                int k = i / 3 * 3 + j / 3;
                // 若该数字在行、列或宫中已出现，提前返回 false
                if (row[i][num] || col[j][num] || sub[k][num]) {
                    return false;
                }
                // 更新三个维度的占用状态
                row[i][num] = true;
                col[j][num] = true;
                sub[k][num] = true;
            }
        }
        return true;
    }
}