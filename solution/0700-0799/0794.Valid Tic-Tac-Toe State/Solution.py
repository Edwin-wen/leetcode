# ============================================================================
# 794. 有效的井字游戏 - 方法一：分类讨论
# 【算法思路】
# 由于玩家 1（'X'）先手且双方轮流落子，合法棋盘中 'X' 的数量 x 与 'O' 的数量 o 必须满足 x == o 或 x == o + 1。
# 游戏在一方连成三子后立即结束：若 'X' 获胜，则最后一步必为 'X' 落子，必有 x == o + 1；若 'O' 获胜，则最后一步必为 'O' 落子，必有 x == o。
# 这两条约束同时也自动排除了双方同时获胜的非法情况，因此只需统计棋子数并检查横、竖、对角线是否连成三子即可。
# 【图示推演】
# 以 board = [「XOX」, 「 X 」, 「   」] 为例：
#   统计棋子: x = 3, o = 1
#   检查数量: x != o (3!=1) 且 x - 1 != o (2!=1) -> 违反轮流落子规则，返回 false。
# 以 board = [「XOX」, 「O O」, 「XOX」] 为例：
#   统计棋子: x = 4, o = 4 (满足 x == o)，且双方均未连成三子 -> 返回 true。
# 【复杂度分析】
# 时间复杂度：O(C)，其中 C = 9 为棋盘格子数，常数时间完成统计与判胜。
# 空间复杂度：O(1)，仅使用常数额外变量。
# ============================================================================

class Solution:
    def validTicTacToe(self, board: list[str]) -> bool:
        def win(x):
            for i in range(3):
                if all(board[i][j] == x for j in range(3)):
                    return True
                if all(board[j][i] == x for j in range(3)):
                    return True
            if all(board[i][i] == x for i in range(3)):
                return True
            return all(board[i][2 - i] == x for i in range(3))

        x = sum(board[i][j] == 'X' for i in range(3) for j in range(3))
        o = sum(board[i][j] == 'O' for i in range(3) for j in range(3))
        # X 先手，棋子数只能满足 x == o 或 x - 1 == o
        if x != o and x - 1 != o:
            return False
        # X 获胜时最后一步为 X，必须满足 x - 1 == o
        if win('X') and x - 1 != o:
            return False
        # O 获胜时最后一步为 O，必须满足 x == o
        return not (win('O') and x != o)
