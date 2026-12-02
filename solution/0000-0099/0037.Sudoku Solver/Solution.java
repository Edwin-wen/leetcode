// clang-format off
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
// clang-format on

class Solution {
    private boolean ok;
    private char[][] board;
    private List<Integer> t = new ArrayList<>();
    private boolean[][] row = new boolean[9][9];
    private boolean[][] col = new boolean[9][9];
    private boolean[][][] block = new boolean[3][3][9];

    public void solveSudoku(char[][] board) {
        this.board = board;
        // 遍历棋盘记录空格（压缩为 i * 9 + j）以及初始占位信息
        for (int i = 0; i < 9; ++i) {
            for (int j = 0; j < 9; ++j) {
                if (board[i][j] == '.') {
                    t.add(i * 9 + j);
                } else {
                    int v = board[i][j] - '1';
                    row[i][v] = col[j][v] = block[i / 3][j / 3][v] = true;
                }
            }
        }
        dfs(0);
    }

    private void dfs(int k) {
        // 所有空格均成功填入，标记 ok = true 并结束递归
        if (k == t.size()) {
            ok = true;
            return;
        }
        int i = t.get(k) / 9, j = t.get(k) % 9;
        for (int v = 0; v < 9; ++v) {
            // 三重约束同时满足时才进行试填
            if (!row[i][v] && !col[j][v] && !block[i / 3][j / 3][v]) {
                row[i][v] = col[j][v] = block[i / 3][j / 3][v] = true;
                board[i][j] = (char) (v + '1');
                // 递归填下一个空格，并在返回后回溯复位布尔状态
                dfs(k + 1);
                row[i][v] = col[j][v] = block[i / 3][j / 3][v] = false;
            }
            // 若已得出可行解则直接退出循环，保留 board 结果
            if (ok) {
                return;
            }
        }
    }
}