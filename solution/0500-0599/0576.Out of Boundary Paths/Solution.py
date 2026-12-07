# ============================================================================
# 576. 出界的路径数 - 方法一：记忆化搜索
#
# 【题目描述】
# 给你一个大小为 m x n 的网格和一个球。球的起始坐标为 [startRow, startColumn] 。你可以将球移到在四个方向上相邻的单元格内（可以穿过网格边界到达网格之外）。你 最多 可以移动 maxMove 次球。
#
# 给你五个整数 m、n、maxMove、startRow 以及 startColumn ，找出并返回可以将球移出边界的路径数量。因为答案可能非常大，返回对 10^9 + 7 取余 后的结果。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：m = 2, n = 2, maxMove = 2, startRow = 0, startColumn = 0
# 输出：6
#
# 示例 2：
#
# [图示见题面]
#
# 输入：m = 1, n = 3, maxMove = 3, startRow = 0, startColumn = 1
# 输出：12
#
# 提示：
#
# - 1 <= m, n <= 50
#
# - 0 <= maxMove <= 50
#
# - 0 <= startRow < m
#
# - 0 <= startColumn < n
#
# 【算法思路】
# 定义 dfs(i, j, k) 表示球位于 (i, j) 且最多还能移动 k 步时，移出网格边界的路径数。
# 若当前位置已越界且 k >= 0，说明成功出界计 1 条路径；否则若仍在网格内但 k <= 0，计 0。
# 通过记忆化缓存状态 (i, j, k)，向四个方向转移并对 10^9 + 7 取模。
#
# 【图示推演】
#   m=2, n=2, maxMove=2, 起点 (0,0):
#   k=2: (0,0) 出界 2 条 (-1,0), (0,-1); 内部转移到 (1,0), (0,1) 且 k=1
#   k=1: (1,0) 出界 2 条 (2,0), (1,-1); (0,1) 出界 2 条 (-1,1), (0,2)
#   合计出界路径数 = 2 + 2 + 2 = 6
#
# 【复杂度分析】
# 时间复杂度 O(m * n * maxMove)，空间复杂度 O(m * n * maxMove)。
#
# 【语言实现说明】
# 利用 functools.cache 自动记忆化三元组状态，并用 itertools.pairwise 遍历四向偏移。
# ============================================================================

class Solution:
    def findPaths(
        self, m: int, n: int, maxMove: int, startRow: int, startColumn: int
    ) -> int:
        @cache
        def dfs(i: int, j: int, k: int) -> int:
            # 一旦越出网格边界即计为 1 条出界路径
            if not 0 <= i < m or not 0 <= j < n:
                return int(k >= 0)
            # 仍在网格内但步数耗尽，无法继续出界返回 0
            if k <= 0:
                return 0
            ans = 0
            # 枚举四向位移并累加剩余步数的路径数取模
            for a, b in pairwise(dirs):
                x, y = i + a, j + b
                ans = (ans + dfs(x, y, k - 1)) % mod
            return ans

        mod = 10**9 + 7
        dirs = (-1, 0, 1, 0, -1)
        return dfs(startRow, startColumn, maxMove)
