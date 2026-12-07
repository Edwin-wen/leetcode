# ============================================================================
# 794. 有效的井字游戏 - 方法一：分类讨论
# 【题目描述】
# 给你一个字符串数组 board 表示井字游戏的棋盘。当且仅当在井字游戏过程中，棋盘有可能达到 board 所显示的状态时，才返回 true 。
#
# 井字游戏的棋盘是一个 3 x 3 数组，由字符 ' '，'X' 和 'O' 组成。字符 ' ' 代表一个空位。
#
# 以下是井字游戏的规则：
#
# - 玩家轮流将字符放入空位（' '）中。
#
# - 玩家 1 总是放字符 'X' ，而玩家 2 总是放字符 'O' 。
#
# - 'X' 和 'O' 只允许放置在空位中，不允许对已放有字符的位置进行填充。
#
# - 当有 3 个相同（且非空）的字符填充任何行、列或对角线时，游戏结束。
#
# - 当所有位置非空时，也算为游戏结束。
#
# - 如果游戏结束，玩家不允许再放置字符。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：board = ["O "," "," "]
# 输出：false
# 解释：玩家 1 总是放字符 "X" 。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：board = ["XOX"," X "," "]
# 输出：false
# 解释：玩家应该轮流放字符。
#
# 示例 3:
#
# [图示见题面]
#
# 输入：board = ["XOX","O O","XOX"]
# 输出：true
#
# 提示：
#
# - board.length == 3
#
# - board[i].length == 3
#
# - board[i][j] 为 'X'、'O' 或 ' '
#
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
