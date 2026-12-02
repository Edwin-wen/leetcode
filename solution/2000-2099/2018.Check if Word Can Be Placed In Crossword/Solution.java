// clang-format off
// ============================================================================
// 2018. 判断单词是否能放入填字游戏内 - 方法一：枚举起点与四方向校验
//
// 【算法思路】
// 单词必须完整占据被边界或障碍格 '#' 夹住的一整段连续空格/匹配字母，且可沿水平（左→右、右→左）或竖直（上→下、下→上）四个方向放置。
// 枚举矩阵每个位置 (i, j) 作为潜在起点：某方向合法起点的前提是其反方向相邻格越界或为 '#'。
// 校验函数 check(i, j, a, b) 先检查单词末端下一格 (i + a*k, j + b*k) 必须越界或为 '#'，再沿方向 (a, b) 逐格确认未越界且格子为空格 ' ' 或与 word 对应字符一致。
//
// 【图示推演】
// 以 board = [[「#」,「 」,「#」],[「 」,「 」,「#」],[「#」,「c」,「 」]], word = 「abc」 为例：
//   起点 (0, 1) 上方越界，尝试向下 (a=1, b=0)：
//   末端下一格 (3, 1) 越界 ✓
//   逐格匹配：(0,1)=' '✓, (1,1)=' '✓, (2,1)='c'=='c'✓ ==> 返回 true
//
// 【复杂度分析】
// 时间复杂度：O(mn)，每个格子在水平与竖直方向上至多被校验常数次。
// 空间复杂度：O(1)。
// ============================================================================
// clang-format on

class Solution {
    private int m;
    private int n;
    private char[][] board;
    private String word;
    private int k;

    public boolean placeWordInCrossword(char[][] board, String word) {
        m = board.length;
        n = board[0].length;
        this.board = board;
        this.word = word;
        k = word.length();
        for (int i = 0; i < m; ++i) {
            for (int j = 0; j < n; ++j) {
                // 检查四个方向起点是否贴近边界或 '#'，满足则调用 check 校验
                boolean leftToRight = (j == 0 || board[i][j - 1] == '#') && check(i, j, 0, 1);
                boolean rightToLeft = (j == n - 1 || board[i][j + 1] == '#') && check(i, j, 0, -1);
                boolean upToDown = (i == 0 || board[i - 1][j] == '#') && check(i, j, 1, 0);
                boolean downToUp = (i == m - 1 || board[i + 1][j] == '#') && check(i, j, -1, 0);
                if (leftToRight || rightToLeft || upToDown || downToUp) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean check(int i, int j, int a, int b) {
        int x = i + a * k, y = j + b * k;
        // 校验单词末尾下一格：在棋盘内时必须是 '#'
        if (x >= 0 && x < m && y >= 0 && y < n && board[x][y] != '#') {
            return false;
        }
        for (int p = 0; p < k; ++p) {
            // 沿方向 (a, b) 逐位匹配空格或已有字符
            if (i < 0 || i >= m || j < 0 || j >= n
                || (board[i][j] != ' ' && board[i][j] != word.charAt(p))) {
                return false;
            }
            i += a;
            j += b;
        }
        return true;
    }
}