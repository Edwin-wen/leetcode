# ============================================================================
# 2371. 最小化网格中的最大值 - 方法一：排序 + 贪心
#
# 【算法思路】
# 网格中所有元素互不相同，为了保持同行、同列元素的相对大小且使最大值最小，按原值从小到大依次为每个位置 (i, j) 分配尽可能小的正整数。
# 维护每行与每列当前已填入的最大值 rowMax[i] 和 colMax[j]（初始为 0）：当前格子必须严格大于同行列已填的所有较小原值，因此贪心填入 max(rowMax[i], colMax[j]) + 1，并同步更新 rowMax[i] 和 colMax[j]。
#
# 【图示推演】
# 示例：grid = [[3, 1], [2, 5]]
#   按原值升序：(1, 0, 1) -> (2, 1, 0) -> (3, 0, 0) -> (5, 1, 1)
#   (0,1): max(0,0)+1=1 -> rowMax=[1,0], colMax=[0,1]
#   (1,0): max(0,0)+1=1 -> rowMax=[1,1], colMax=[1,1]
#   (0,0): max(1,1)+1=2 -> rowMax=[2,1], colMax=[2,1]
#   (1,1): max(1,1)+1=2 -> 结果 [[2,1], [1,2]]
#
# 【复杂度分析】
# 时间复杂度：O(mn log(mn))，对全部 mn 个元素排序占主导。
# 空间复杂度：O(mn)，用于存储三元组数组及结果矩阵。
# ============================================================================

class Solution:
    def minScore(self, grid: list[list[int]]) -> list[list[int]]:
        m, n = len(grid), len(grid[0])
        nums = [(v, i, j) for i, row in enumerate(grid) for j, v in enumerate(row)]
        # 按原值从小到大排序所有 (值, 行, 列)
        nums.sort()
        row_max = [0] * m
        col_max = [0] * n
        ans = [[0] * n for _ in range(m)]
        for _, i, j in nums:
            # 贪心填入 max(row_max[i], col_max[j]) + 1 并更新行列最大值
            ans[i][j] = max(row_max[i], col_max[j]) + 1
            row_max[i] = col_max[j] = ans[i][j]
        return ans
