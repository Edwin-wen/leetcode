# ============================================================================
# 3242. 设计相邻元素求和服务 - 方法一：哈希表
# 【算法思路】
# 由于网格中元素互不相同，初始化时遍历 grid，用哈希表 d 记录每个值对应的坐标 (i, j)。
# 将上下左右四方向与对角线四方向分别压缩存储在 dirs[0] 和 dirs[1] 中，查询时 O(1) 取出坐标并遍历对应 4 个方向的合法邻居累加求和。
# 【图示推演】
# grid = [[0,1,2],[3,4,5],[6,7,8]]
# 哈希表 d: 4 -> (1, 1)
# adjacentSum(4): 方向 dirs[0] (-1,0),(0,1),(1,0),(0,-1) -> 1+5+7+3 = 16
# diagonalSum(4): 方向 dirs[1] (-1,1),(1,1),(1,-1),(-1,-1) -> 2+8+6+0 = 16
# 【复杂度分析】
# 初始化时间复杂度 O(mn)，单次查询时间复杂度 O(1)，空间复杂度 O(mn)。
# ============================================================================

class NeighborSum:

    def __init__(self, grid: list[list[int]]):
        self.grid = grid
        self.d = {}
        # dirs[0] 表示上下左右四方向，dirs[1] 表示四条对角线方向
        self.dirs = ((-1, 0, 1, 0, -1), (-1, 1, 1, -1, -1))
        for i, row in enumerate(grid):
            for j, x in enumerate(row):
                # 预处理每个网格值到其坐标 (i, j) 的映射
                self.d[x] = (i, j)

    def adjacentSum(self, value: int) -> int:
        return self.cal(value, 0)

    def cal(self, value: int, k: int):
        i, j = self.d[value]
        s = 0
        for a, b in pairwise(self.dirs[k]):
            x, y = i + a, j + b
            # 边界检查后累加合法邻居的值
            if 0 <= x < len(self.grid) and 0 <= y < len(self.grid[0]):
                s += self.grid[x][y]
        return s

    def diagonalSum(self, value: int) -> int:
        return self.cal(value, 1)


# Your NeighborSum object will be instantiated and called as such:
# obj = NeighborSum(grid)
# param_1 = obj.adjacentSum(value)
# param_2 = obj.diagonalSum(value)
