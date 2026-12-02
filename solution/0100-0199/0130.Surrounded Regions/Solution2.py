# ============================================================================
# 130. 被围绕的区域 - 方法二：并查集
#
# 【算法思路】
# 使用并查集维护所有 'O' 单元格的连通性，并额外引入一个虚拟超级节点 dummy = m * n 代表「边界连通域」。
# 遍历矩阵中的每个 'O'：若位于四条边界上，则将其与超级节点 m * n 合并；若位于内部，则将其与上下左右相邻的 'O' 合并。
# 全部合并完成后再次遍历矩阵，所有与超级节点不在同一连通分量（find(i*n+j) != find(m*n)）的 'O' 即是被完全围绕的格子，原地修改为 'X'。
#
# 【图示推演】
# 示例：虚拟节点 dummy = m * n
# 边界 'O' ---- merge ----> [dummy]
# 内部相连 'O' <-> 'O'：若某块挨着边界 -> 整块根连到 dummy -> 保留
# 内部孤立 'O' <-> 'O'：不连通 dummy   -> find(u) != find(dummy) -> 改为 'X'
#
# 【复杂度分析】
# - 时间复杂度：O(m * n * alpha(m * n))，其中 alpha 为阿克曼反函数，路径压缩下近似线性。
# - 空间复杂度：O(m * n)，并查集父指针数组 p 长度为 m * n + 1。
# ============================================================================

class Solution:
    def solve(self, board: list[list[str]]) -> None:
        def find(x: int) -> int:
            if p[x] != x:
                p[x] = find(p[x])
            return p[x]

        m, n = len(board), len(board[0])
        # 建立长度为 m*n+1 的并查集，m*n 为边界超级节点
        p = list(range(m * n + 1))
        for i in range(m):
            for j in range(n):
                if board[i][j] == "O":
                    if i in (0, m - 1) or j in (0, n - 1):
                        # 将边界上的 'O' 合并到超级节点 m*n
                        p[find(i * n + j)] = find(m * n)
                    else:
                        for a, b in pairwise((-1, 0, 1, 0, -1)):
                            x, y = i + a, j + b
                            if board[x][y] == "O":
                                # 将内部 'O' 与相邻的 'O' 合并在同一连通块中
                                p[find(x * n + y)] = find(i * n + j)
        for i in range(m):
            for j in range(n):
                # 遍历所有格子，与超级节点不连通的 'O' 替换为 'X'
                if board[i][j] == "O" and find(i * n + j) != find(m * n):
                    board[i][j] = "X"
