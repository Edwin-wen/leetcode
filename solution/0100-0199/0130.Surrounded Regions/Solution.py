# ============================================================================
# 130. 被围绕的区域 - 方法一：DFS
#
# 【算法思路】
# 正面判断内部某个 'O' 区域是否完全被 'X' 包围较繁琐，逆向思考可知：任何未被围绕的 'O' 必然直接或间接与矩阵四条边界上的某个 'O' 连通。
# 因此先从四条边界上的所有 'O' 出发执行深度优先搜索（DFS），将所有能到达的 'O' 临时标记为占位符 '.'。
# 搜索结束后遍历整个矩阵：仍为 'O' 的格点说明与边界不连通（即被围绕），全部改为 'X'；而占位符 '.' 说明与边界连通，恢复为 'O'。
#
# 【图示推演】
# 示例：board 4x4
# X X X X      X X X X      X X X X
# X O O X  =>  X O O X  =>  X X X X
# X X O X      X X O X      X X X X
# X O X X      X . X X      X O X X
# (原矩阵)   (边界DFS标.)  (.->O, O->X)
#
# 【复杂度分析】
# - 时间复杂度：O(m * n)，每个单元格最多被 DFS 标记和最终扫描各访问一次。
# - 空间复杂度：O(m * n)，最坏情况下 DFS 递归栈深度可达 m * n。
# ============================================================================

class Solution:
    def solve(self, board: list[list[str]]) -> None:
        def dfs(i: int, j: int):
            if not (0 <= i < m and 0 <= j < n and board[i][j] == "O"):
                return
            # 将边界连通的 'O' 原地标记为 '.'
            board[i][j] = "."
            for a, b in pairwise((-1, 0, 1, 0, -1)):
                dfs(i + a, j + b)

        m, n = len(board), len(board[0])
        # 从四条边上的格子出发向外扩散标记
        for i in range(m):
            dfs(i, 0)
            dfs(i, n - 1)
        for j in range(n):
            dfs(0, j)
            dfs(m - 1, j)
        for i in range(m):
            for j in range(n):
                # 将受保护的 '.' 恢复为 'O'，其余 'O' 被包围改为 'X'
                if board[i][j] == ".":
                    board[i][j] = "O"
                elif board[i][j] == "O":
                    board[i][j] = "X"
