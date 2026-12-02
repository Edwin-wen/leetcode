# ============================================================================
# 2018. 判断单词是否能放入填字游戏内 - 方法一：枚举起点与四方向校验
#
# 【算法思路】
# 单词必须完整占据被边界或障碍格 '#' 夹住的一整段连续空格/匹配字母，且可沿水平（左→右、右→左）或竖直（上→下、下→上）四个方向放置。
# 枚举矩阵每个位置 (i, j) 作为潜在起点：某方向合法起点的前提是其反方向相邻格越界或为 '#'。
# 校验函数 check(i, j, a, b) 先检查单词末端下一格 (i + a*k, j + b*k) 必须越界或为 '#'，再沿方向 (a, b) 逐格确认未越界且格子为空格 ' ' 或与 word 对应字符一致。
#
# 【图示推演】
# 以 board = [[「#」,「 」,「#」],[「 」,「 」,「#」],[「#」,「c」,「 」]], word = 「abc」 为例：
#   起点 (0, 1) 上方越界，尝试向下 (a=1, b=0)：
#   末端下一格 (3, 1) 越界 ✓
#   逐格匹配：(0,1)=' '✓, (1,1)=' '✓, (2,1)='c'=='c'✓ ==> 返回 true
#
# 【复杂度分析】
# 时间复杂度：O(mn)，每个格子在水平与竖直方向上至多被校验常数次。
# 空间复杂度：O(1)。
# ============================================================================

class Solution:
    def placeWordInCrossword(self, board: list[list[str]], word: str) -> bool:
        def check(i, j, a, b):
            x, y = i + a * k, j + b * k
            # 单词末端下一格若在矩阵内必须为 '#'，保证整段恰好填满
            if 0 <= x < m and 0 <= y < n and board[x][y] != '#':
                return False
            for c in word:
                if (
                    i < 0
                    or i >= m
                    or j < 0
                    or j >= n
                    # 沿方向 (a, b) 逐格验证是否越界及字符是否兼容
                    or (board[i][j] != ' ' and board[i][j] != c)
                ):
                    return False
                i, j = i + a, j + b
            return True

        m, n = len(board), len(board[0])
        k = len(word)
        for i in range(m):
            for j in range(n):
                # 仅从贴着边界或 '#' 的位置出发尝试四个方向的放置
                left_to_right = (j == 0 or board[i][j - 1] == '#') and check(i, j, 0, 1)
                right_to_left = (j == n - 1 or board[i][j + 1] == '#') and check(
                    i, j, 0, -1
                )
                up_to_down = (i == 0 or board[i - 1][j] == '#') and check(i, j, 1, 0)
                down_to_up = (i == m - 1 or board[i + 1][j] == '#') and check(
                    i, j, -1, 0
                )
                if left_to_right or right_to_left or up_to_down or down_to_up:
                    return True
        return False
