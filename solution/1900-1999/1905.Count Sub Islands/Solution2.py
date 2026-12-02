# ============================================================================
# 1905. 统计子岛屿 - 方法二：显式栈迭代 DFS
#
# 【算法思路】
# 与方法一逻辑相同，但使用显式栈（vector / ArrayDeque / list）代替系统递归调用栈遍历 grid2 的连通块，避免 500 x 500 网格中出现超长蛇形岛屿导致递归栈溢出。
# 遇到 grid2[i][j] == 1 时将其置 0 并压栈，循环弹栈并用 ok &= grid1[a][b] 记录合法性，同时将四邻中未访问的陆地置 0 入栈，遍历完整个连通块后将 ok 累加到答案。
#
# 【图示推演】
# 起点 (i,j) 置 0 入栈, ok = 1
# 弹栈 (a,b) -> ok &= grid1[a][b] -> 四邻中 grid2[x][y]==1 者置 0 并压栈
# 栈空时整座岛遍历完毕 -> ans += ok
#
# 【复杂度分析】
# - 时间复杂度：O(m * n)，每个格子最多入栈和出栈各一次。
# - 空间复杂度：O(m * n)，显式栈最多存储所有陆地格子。
# ============================================================================

class Solution:
    def countSubIslands(self, grid1: list[list[int]], grid2: list[list[int]]) -> int:
        def flood(i: int, j: int) -> int:
            ok = 1
            grid2[i][j] = 0
            # 用显式栈迭代替代递归，防止长蛇形岛屿触发递归深度限制
            stk = [(i, j)]
            while stk:
                i, j = stk.pop()
                # 将连通块中所有格子的 grid1 值按位与
                ok &= grid1[i][j]
                for a, b in pairwise(dirs):
                    x, y = i + a, j + b
                    if 0 <= x < m and 0 <= y < n and grid2[x][y]:
                        # 入栈前先将 grid2 置 0 避免重复入栈
                        grid2[x][y] = 0
                        stk.append((x, y))
            return ok

        m, n = len(grid1), len(grid1[0])
        dirs = (-1, 0, 1, 0, -1)
        return sum(flood(i, j) for i in range(m) for j in range(n) if grid2[i][j])
