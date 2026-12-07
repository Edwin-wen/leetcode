# ============================================================================
# 3391. 设计一个高效的层跟踪三维二进制矩阵 - 方法一：每层计数 + 有序集合
# 【算法思路】
# 用三维数组 g 记录每个格子 (x, y, z) 的 0/1 状态，用数组 cnt[x] 记录第 x 层中 1 的个数。
# 用有序集合 sl 维护所有含 1 的层，按 (1 的个数降序, 层号 x 降序) 排列。每次 setCell/unsetCell 真正改变格子状态时，先从 sl 中删除旧记录、更新 cnt[x]、再按需插回新记录；查询 largestMatrix 时若 sl 非空则直接取队首层号，否则返回最大层号 n - 1。
# 【图示推演】
# 示例: n = 3
# setCell(0,0,0) -> cnt=[1,0,0], sl=[(1,0)] -> largestMatrix() = 0
# setCell(1,1,2) -> cnt=[1,1,0], sl=[(1,1), (1,0)] -> largestMatrix() = 1
# setCell(0,0,1) -> cnt=[2,1,0], sl=[(2,0), (1,1)] -> largestMatrix() = 0
# 【复杂度分析】
# 时间复杂度：setCell / unsetCell 为 O(log n)，largestMatrix 为 O(1)。空间复杂度：O(n^3)。
# ============================================================================

class matrix3D:
    def __init__(self, n: int):
        self.g = [[[0] * n for _ in range(n)] for _ in range(n)]
        self.cnt = [0] * n
        # SortedList 按 (-cnt[x], -x) 排序，队首即为 1 最多且层号最大的层
        self.sl = SortedList(key=lambda x: (-x[0], -x[1]))

    def setCell(self, x: int, y: int, z: int) -> None:
        if self.g[x][y][z]:
            return
        self.g[x][y][z] = 1
        # 先移除旧记录再递增计数并重新插入
        self.sl.discard((self.cnt[x], x))
        self.cnt[x] += 1
        self.sl.add((self.cnt[x], x))

    def unsetCell(self, x: int, y: int, z: int) -> None:
        if self.g[x][y][z] == 0:
            return
        self.g[x][y][z] = 0
        self.sl.discard((self.cnt[x], x))
        self.cnt[x] -= 1
        if self.cnt[x]:
            self.sl.add((self.cnt[x], x))

    def largestMatrix(self) -> int:
        # 若无任何层含 1，则返回最大下标 n - 1
        return self.sl[0][1] if self.sl else len(self.g) - 1


# Your matrix3D object will be instantiated and called as such:
# obj = matrix3D(n)
# obj.setCell(x,y,z)
# obj.unsetCell(x,y,z)
# param_3 = obj.largestMatrix()
