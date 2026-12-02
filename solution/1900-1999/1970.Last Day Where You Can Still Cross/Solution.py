# ============================================================================
# 1970. 你能穿过矩阵的最后一天 - 方法一：二分查找 + BFS
#
# 【算法思路】
# 1. 陆地逐日被淹没，连通性具有单调性：若第 k 天能从顶行走到低行，则任意早于 k 的天数均可到达。
# 2. 在天数范围 [1, row * col] 上二分查找满足条件的最大天数 mid。
# 3. 判定函数 check(k)：将前 k 天被淹没的格子标记为水域 1，将顶行所有仍为陆地 0 的格子入队进行多源 BFS，若能到达底行（x == row - 1）则返回 true。
#
# 【图示推演】
# 示例：row = 2, col = 2, cells = [[1,1],[2,1],[1,2],[2,2]]
#   二分 mid = 2：淹没 (0,0) 和 (1,0)，右列 (0,1)->(1,1) 仍连通 -> 可行，l = 2
#   二分 mid = 3：再淹没 (0,1)，顶行全为水 -> 不可行，r = 2
#   收敛返回 l = 2
#
# 【复杂度分析】
# 时间复杂度：O(mn log(mn))，其中 m、n 为矩阵行列数，二分 O(log(mn)) 次，每次 BFS 耗时 O(mn)。
# 空间复杂度：O(mn)，用于存储网格与 BFS 队列。
# ============================================================================

class Solution:
    def latestDayToCross(self, row: int, col: int, cells: list[list[int]]) -> int:
        def check(k: int) -> bool:
            g = [[0] * col for _ in range(row)]
            for i, j in cells[:k]:
                # 标记前 k 天被淹没的格子为水域
                g[i - 1][j - 1] = 1
            # 收集顶行所有陆地作为多源 BFS 初始队列
            q = [(0, j) for j in range(col) if g[0][j] == 0]
            for x, y in q:
                # 成功抵达底行，说明第 k 天仍可穿过矩阵
                if x == row - 1:
                    return True
                for a, b in pairwise(dirs):
                    nx, ny = x + a, y + b
                    if 0 <= nx < row and 0 <= ny < col and g[nx][ny] == 0:
                        q.append((nx, ny))
                        g[nx][ny] = 1
            return False

        n = row * col
        l, r = 1, n
        dirs = (-1, 0, 1, 0, -1)
        while l < r:
            # 上取整二分查找最大的可行天数
            mid = (l + r + 1) >> 1
            if check(mid):
                l = mid
            else:
                r = mid - 1
        return l
