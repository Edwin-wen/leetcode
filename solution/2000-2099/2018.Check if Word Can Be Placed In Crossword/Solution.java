// clang-format off
// ============================================================================
// 2018. 判断单词是否能放入填字游戏内 - 方法一：枚举起点与四方向校验
//
// 【题目描述】
// 给你一个 m x n 的矩阵 board ，它代表一个填字游戏 当前 的状态。填字游戏格子中包含小写英文字母（已填入的单词），表示 空 格的 ' ' 和表示 障碍 格子的 '#' 。
//
// 如果满足以下条件，那么我们可以 水平 （从左到右 或者 从右到左）或 竖直 （从上到下 或者 从下到上）填入一个单词：
//
// - 该单词不占据任何 '#' 对应的格子。
//
// - 每个字母对应的格子要么是 ' ' （空格）要么与 board 中已有字母 匹配 。
//
// - 如果单词是 水平 放置的，那么该单词左边和右边 相邻 格子不能为 ' ' 或小写英文字母。
//
// - 如果单词是 竖直 放置的，那么该单词上边和下边 相邻 格子不能为 ' ' 或小写英文字母。
//
// 给你一个字符串 word ，如果 word 可以被放入 board 中，请你返回 true ，否则请返回 false 。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：board = [["#", " ", "#"], [" ", " ", "#"], ["#", "c", " "]], word = "abc"
// 输出：true
// 解释：单词 "abc" 可以如上图放置（从上往下）。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：board = [[" ", "#", "a"], [" ", "#", "c"], [" ", "#", "a"]], word = "ac"
// 输出：false
// 解释：无法放置单词，因为放置该单词后上方或者下方相邻格会有空格。
//
// 示例 3：
//
// [图示见题面]
//
// 输入：board = [["#", " ", "#"], [" ", " ", "#"], ["#", " ", "c"]], word = "ca"
// 输出：true
// 解释：单词 "ca" 可以如上图放置（从右到左）。
//
// 提示：
//
// - m == board.length
//
// - n == board[i].length
//
// - 1 <= m * n <= 2 * 10^5
//
// - board[i][j] 可能为 ' ' ，'#' 或者一个小写英文字母。
//
// - 1 <= word.length <= max(m, n)
//
// - word 只包含小写英文字母。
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