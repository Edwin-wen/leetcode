# ============================================================================
# 773. 滑动谜题 - 方法一：BFS
#
# 【算法思路】
# 将 2x3 棋盘按行优先拉平为长度为 6 的字符串，总状态数至多为 6! = 720 种，求最少移动次数等价于无权图最短路问题。
# 从初始状态字符串 start 出发进行广度优先搜索（BFS），利用哈希集合 vis 记录已访问过的棋盘状态避免重复扩展。
# 每层出队后还原到 2x3 棋盘，找到空格 0 并与其上下左右相邻砖瓦交换生成下一状态；首次到达目标状态 「123450」 时的层数即为最少步数。
#
# 【图示推演】
# 示例：board = [[1, 2, 3], [4, 0, 5]]
# 初始状态 start = 「123405」，目标状态 end = 「123450」
# 第1层扩展（0 与上、左、右交换）：
#   -> 「103425」（上）、 「123045」（左）、 「123450」（右）
# 命中目标 「123450」，立即返回步数 1
#
# 【复杂度分析】
# - 时间复杂度：O((mn)! * mn)，其中 m = 2, n = 3，总状态数为 (mn)! = 720，每次状态转换耗时 O(mn)。
# - 空间复杂度：O((mn)! * mn)，队列和已访问集合最多存储 (mn)! 个长度为 mn 的状态字符串。
# ============================================================================

class Solution:
    def slidingPuzzle(self, board: list[list[int]]) -> int:
        t = [None] * 6

        def gets():
            for i in range(2):
                for j in range(3):
                    t[i * 3 + j] = str(board[i][j])
            return ''.join(t)

        def setb(s):
            for i in range(2):
                for j in range(3):
                    board[i][j] = int(s[i * 3 + j])

        # 定位空格 0 并尝试四向交换，生成所有合法后继状态字符串
        def f():
            res = []
            i, j = next((i, j) for i in range(2) for j in range(3) if board[i][j] == 0)
            for a, b in [[0, -1], [0, 1], [1, 0], [-1, 0]]:
                x, y = i + a, j + b
                if 0 <= x < 2 and 0 <= y < 3:
                    board[i][j], board[x][y] = board[x][y], board[i][j]
                    res.append(gets())
                    board[i][j], board[x][y] = board[x][y], board[i][j]
            return res

        # 编码初始局面并特判零步可达情况
        start = gets()
        end = "123450"
        if start == end:
            return 0
        vis = {start}
        q = deque([start])
        ans = 0
        # 按层展开 BFS，首次遇到目标串 「123450」 时返回层数 ans
        while q:
            ans += 1
            for _ in range(len(q)):
                x = q.popleft()
                setb(x)
                for y in f():
                    if y == end:
                        return ans
                    if y not in vis:
                        vis.add(y)
                        q.append(y)
        return -1
