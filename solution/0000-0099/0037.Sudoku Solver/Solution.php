// ============================================================================
// 37. 解数独 - 方法一：回溯
//
// 【算法思路】
// 先扫描一遍棋盘：将已经填入的数字登记到行、列、3x3 宫三个布尔约束数组 row、col、block 中，同时把所有待填空白格坐标收集进列表 t。
// 随后通过 dfs(k) 按序填充第 k 个空白格：枚举数字 1..9，仅当当前行、列、宫均未占用该数字时才尝试写入棋盘并置位标记，递归处理第 k + 1 个空格。
// 当 k == t.size() 时说明所有空格均已合法填满，置 ok = true 并逐层直接返回以保留棋盘上的正确解；否则回溯撤销占用标记继续尝试下一候选数。
//
// 【图示推演】
// 空格列表 t = [(r0,c0), (r1,c1), ...]
//   dfs(k) -> 枚举 v in [0..8] (对应数字 '1'..'9'):
//     若 !row[i][v] && !col[j][v] && !block[i╱3][j╱3][v]:
//       置位占用 & 填入 board[i][j] -> dfs(k+1)
//       ├─ 若 k+1 == |t| -> ok = true, 一路剪枝返回保留答案
//       └─ 若未成功      -> 撤销标记, 尝试下一个 v
//
// 【复杂度分析】
// 时间复杂度：最坏指数级，受 9 x 9 棋盘约束剪枝后实际搜索状态极少，常数时间内完成。
// 空间复杂度：O(1)（棋盘大小固定 9 x 9，空格列表与递归栈深度均不超过 81）。
// ============================================================================

class Solution {
    /**
     * @param String[][] $board
     * @return NULL
     */
    function solveSudoku(&$board) {
        $row = array_fill(0, 9, array_fill(0, 9, false));
        $col = array_fill(0, 9, array_fill(0, 9, false));
        $block = array_fill(0, 3, array_fill(0, 3, array_fill(0, 9, false)));
        $ok = false;
        $t = [];

        // 预扫描棋盘，收集待填位置并标记已占用的行、列、宫
        for ($i = 0; $i < 9; ++$i) {
            for ($j = 0; $j < 9; ++$j) {
                if ($board[$i][$j] === '.') {
                    $t[] = [$i, $j];
                } else {
                    $v = ord($board[$i][$j]) - ord('1');
                    $row[$i][$v] = true;
                    $col[$j][$v] = true;
                    $block[intval($i / 3)][intval($j / 3)][$v] = true;
                }
            }
        }

        $dfs = function ($k) use (&$dfs, &$board, &$row, &$col, &$block, &$ok, &$t) {
            // 所有空格处理完毕，标记求解成功并返回
            if ($k === count($t)) {
                $ok = true;
                return;
            }
            [$i, $j] = $t[$k];
            for ($v = 0; $v < 9; ++$v) {
                // 仅枚举不违反行、列、宫唯一性约束的候选数字
                if (!$row[$i][$v] && !$col[$j][$v] && !$block[intval($i / 3)][intval($j / 3)][$v]) {
                    $row[$i][$v] = $col[$j][$v] = $block[intval($i / 3)][intval($j / 3)][$v] = true;
                    $board[$i][$j] = chr($v + ord('1'));
                    // 向下一个空格递归求解
                    $dfs($k + 1);
                    // 一旦得到合法解立即早退，保持棋盘状态不被后续撤销
                    if ($ok) {
                        return;
                    }
                    $row[$i][$v] = $col[$j][$v] = $block[intval($i / 3)][intval($j / 3)][
                        $v
                    ] = false;
                }
            }
        };

        $dfs(0);
    }
}
