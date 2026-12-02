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

class Solution {
    /**
     * @param String[][] $board
     * @return Boolean
     */
    function isValidSudoku($board) {
        // 建立 9x9 布尔矩阵分别记录每行、每列、每宫的占位情况
        $row = array_fill(0, 9, array_fill(0, 9, false));
        $col = array_fill(0, 9, array_fill(0, 9, false));
        $sub = array_fill(0, 9, array_fill(0, 9, false));

        for ($i = 0; $i < 9; $i++) {
            for ($j = 0; $j < 9; $j++) {
                $c = $board[$i][$j];
                if ($c === '.') {
                    continue;
                }
                $num = intval($c) - 1;
                // 计算当前格子所属的九宫格编号 k
                $k = intdiv($i, 3) * 3 + intdiv($j, 3);
                // 检查行、列、宫是否存在冲突
                if ($row[$i][$num] || $col[$j][$num] || $sub[$k][$num]) {
                    return false;
                }
                // 同步置位三个约束维度
                $row[$i][$num] = true;
                $col[$j][$num] = true;
                $sub[$k][$num] = true;
            }
        }
        return true;
    }
}
