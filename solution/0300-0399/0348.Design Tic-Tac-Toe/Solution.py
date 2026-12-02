# ============================================================================
# 348. 设计井字棋 - 方法一：行/列/对角线计数
#
# 【算法思路】
# 在 n x n 棋盘上，每次落子只需检查当前玩家是否凑齐了某一行、某一列或两条对角线之一共 n 个棋子。
# 为每位玩家各维护一个长度为 2n + 2 的计数数组：下标 0..n-1 记录各行棋子数，n..2n-1 记录各列棋子数，2n 记录主对角线（row == col），2n + 1 记录副对角线（row + col == n - 1）。
# 每次 move(row, col, player) 只需将对应最多 4 个槽位计数加 1，并检查是否任一槽位达到 n，即可在 O(1) 时间内判定胜负。
#
# 【图示推演】
# 以 n = 3 玩家 1 依次落子 (0,0)、(2,2)、(1,1) 为例（槽位 0..2 为行，3..5 为列，6 为主对角线，7 为副对角线）：
#   move(0,0,1): cur[0]=1, cur[3]=1, cur[6]=1
#   move(2,2,1): cur[2]=1, cur[5]=1, cur[6]=2
#   move(1,1,1): cur[1]=1, cur[4]=1, cur[6]=3 == n -> 玩家 1 获胜
#
# 【复杂度分析】
# 时间复杂度：每次 move() 为 O(1)。
# 空间复杂度：O(n)，两位玩家各维护长度为 2n + 2 的计数表。
#
# 【语言实现说明】
# 使用 defaultdict(int) 稀疏记录各方向编号的计数，无需预先分配长度为 2n + 2 的数组。
# ============================================================================

class TicTacToe:

    def __init__(self, n: int):
        self.n = n
        self.cnt = [defaultdict(int), defaultdict(int)]

    def move(self, row: int, col: int, player: int) -> int:
        cur = self.cnt[player - 1]
        n = self.n
        # 累加对应行和列的落子数量
        cur[row] += 1
        cur[n + col] += 1
        # 主对角线条件成立时累加槽位 2n
        if row == col:
            cur[n << 1] += 1
        # 副对角线条件成立时累加槽位 2n + 1
        if row + col == n - 1:
            cur[n << 1 | 1] += 1
        # 检查被修改的四个计数槽是否有达到 n 者
        if any(cur[i] == n for i in (row, n + col, n << 1, n << 1 | 1)):
            return player
        return 0


# Your TicTacToe object will be instantiated and called as such:
# obj = TicTacToe(n)
# param_1 = obj.move(row,col,player)
