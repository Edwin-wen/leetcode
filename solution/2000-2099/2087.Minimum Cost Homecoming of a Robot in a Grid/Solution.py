# ============================================================================
# 2087. 网格图中机器人回家的最小代价 - 方法一：贪心
#
# 【算法思路】
# 1. 每进入某一行 r 需支付 rowCosts[r]，每进入某一列 c 需支付 colCosts[c]，与经过顺序无关。由于代价均为非负数，任何绕路或折返只会增加额外开销。
# 2. 设起点为 (x0, y0)，家为 (x1, y1)：若 x0 < x1 则向下经过行 [x0 + 1, x1]，若 x0 > x1 则向上经过行 [x1, x0 - 1]；列方向同理，分别累加对应行、列代价即可。
#
# 【图示推演】
# startPos = (1, 0), homePos = (2, 3)
# rowCosts = [5, 4, 3], colCosts = [8, 2, 6, 7]
#   行移动: 1 -> 2, 经过行 [2], dx = rowCosts[2] = 3
#   列移动: 0 -> 3, 经过列 [1, 2, 3], dy = 2 + 6 + 7 = 15
#   最小总代价 = dx + dy = 3 + 15 = 18
#
# 【复杂度分析】
# 时间复杂度：O(m + n)，其中 m、n 分别为行数和列数。
# 空间复杂度：O(1)，仅使用常数额外空间。
# ============================================================================

class Solution:
    def minCost(
        self,
        startPos: list[int],
        homePos: list[int],
        rowCosts: list[int],
        colCosts: list[int],
    ) -> int:
        x0, y0 = startPos
        x1, y1 = homePos
        # 按行方向切片求和，计算必经行的总代价
        dx = sum(rowCosts[x0 + 1 : x1 + 1]) if x0 < x1 else sum(rowCosts[x1:x0])
        # 按列方向切片求和，计算必经列的总代价
        dy = sum(colCosts[y0 + 1 : y1 + 1]) if y0 < y1 else sum(colCosts[y1:y0])
        return dx + dy
