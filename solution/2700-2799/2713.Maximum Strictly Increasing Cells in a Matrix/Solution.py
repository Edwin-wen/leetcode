# ============================================================================
# 2713. 矩阵中严格递增的单元格数 - 方法一：排序 + 动态规划
#
# 【算法思路】
# 由于移动要求目标单元格的值严格大于当前单元格，因此可以按单元格数值从小到大分组处理，维护 rowMax[i] 和 colMax[j] 分别表示第 i 行、第 j 列当前已知的最大递增路径长度。
# 对于同一数值的所有位置，先统一根据现有 rowMax、colMax 计算以各位置为终点的最大长度 1 + max(rowMax[i], colMax[j])，再批量写回 rowMax 和 colMax，防止相同数值之间发生非法转移。
#
# 【图示推演】
# 以 mat = [[3, 1], [3, 4]] 为例：
#   值=1: (0,1) -> len=1 -> rowMax=[1,0], colMax=[0,1]
#   值=3: (0,0)->max(1,0)+1=2, (1,0)->max(0,0)+1=1
#         批量更新 -> rowMax=[2,1], colMax=[2,1]
#   值=4: (1,1)->max(1,1)+1=2 -> 最终 ans = 2
#
# 【复杂度分析】
# 时间复杂度：O(m * n * log(m * n))，按值排序分组的时间开销。
# 空间复杂度：O(m * n)，哈希表存储所有单元格坐标。
# ============================================================================

class Solution:
    def maxIncreasingCells(self, mat: list[list[int]]) -> int:
        m, n = len(mat), len(mat[0])
        g = defaultdict(list)
        for i in range(m):
            for j in range(n):
                g[mat[i][j]].append((i, j))
        rowMax = [0] * m
        colMax = [0] * n
        ans = 0
        # 按单元格数值从小到大遍历各组位置
        for _, pos in sorted(g.items()):
            mx = []
            for i, j in pos:
                # 先统一计算同值各位置的最大递增链长
                mx.append(1 + max(rowMax[i], colMax[j]))
                ans = max(ans, mx[-1])
            for k, (i, j) in enumerate(pos):
                # 再批量更新行、列最大值数组，避免同值转移
                rowMax[i] = max(rowMax[i], mx[k])
                colMax[j] = max(colMax[j], mx[k])
        return ans
