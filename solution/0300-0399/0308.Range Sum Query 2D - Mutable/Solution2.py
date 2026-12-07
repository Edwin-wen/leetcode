# ============================================================================
# 308. 二维区域和检索 - 矩阵可修改 - 方法二：按行构建线段树
#
# 【题目描述】
# 给你一个二维矩阵 matrix ，处理以下类型的多个查询:
#
# - 更新 matrix 中单元格的值。
#
# - 计算由 左上角 (row1, col1) 和 右下角 (row2, col2) 定义的 matrix 内矩阵元素的 和。
#
# 实现 NumMatrix 类：
#
# - NumMatrix(int[][] matrix) 用整数矩阵 matrix 初始化对象。
#
# - void update(int row, int col, int val) 更新 matrix[row][col] 的值到 val 。
#
# - int sumRegion(int row1, int col1, int row2, int col2) 返回矩阵 matrix 中指定矩形区域元素的 和 ，该区域由 左上角 (row1, col1) 和 右下角 (row2, col2) 界定。
#
# 示例 1：
#
# [图示见题面]
#
# 输入
# ["NumMatrix", "sumRegion", "update", "sumRegion"]
# [[[[3, 0, 1, 4, 2], [5, 6, 3, 2, 1], [1, 2, 0, 1, 5], [4, 1, 0, 1, 7], [1, 0, 3, 0, 5]]], [2, 1, 4, 3], [3, 2, 2], [2, 1, 4, 3]]
# 输出
# [null, 8, null, 10]
#
# 解释
# NumMatrix numMatrix = new NumMatrix([[3, 0, 1, 4, 2], [5, 6, 3, 2, 1], [1, 2, 0, 1, 5], [4, 1, 0, 1, 7], [1, 0, 3, 0, 5]]);
# numMatrix.sumRegion(2, 1, 4, 3); // 返回 8 (即, 左侧红色矩形的和)
# numMatrix.update(3, 2, 2); // 矩阵从左图变为右图
# numMatrix.sumRegion(2, 1, 4, 3); // 返回 10 (即，右侧红色矩形的和)
#
# 提示：
#
# - m == matrix.length
#
# - n == matrix[i].length
#
# - 1 <= m, n <= 200
#
# - -1000 <= matrix[i][j] <= 1000
#
# - 0 <= row < m
#
# - 0 <= col < n
#
# - -1000 <= val <= 1000
#
# - 0 <= row1 <= row2 < m
#
# - 0 <= col1 <= col2 < n
#
# - 最多调用5000 次 sumRegion 和 update 方法
#
# 【算法思路】
# 与方法一思想对应，改为为矩阵的每一行各自维护一棵显式的线段树 trees[row]（节点采用 4n 堆式存储，下标 1-based）。
# - 初始化：对每一行 matrix[i] 递归建树，叶子保存元素值，非叶子节点保存左右子节点区间和；
# - update(row, col, val)：直接调用第 row 行线段树的 modify(1, col + 1, val) 完成单点替换并向上 pushup；
# - sumRegion(row1, col1, row2, col2)：逐行累计 row1 到 row2 在列区间 [col1 + 1, col2 + 1] 上的线段树查询结果。
#
# 【图示推演】
# 每行维护一棵 1-based 线段树 trees[row]：
# update(3, 2, 2) -> trees[3].modify(1, 3, 2) 沿根到叶更新并 pushup
# sumRegion(2, 1, 4, 3) -> 累加 row=2..4 的 trees[row].query(1, 2, 4)
#
# 【复杂度分析】
# - 时间复杂度：建树 O(mn)，单次 update 为 O(log n)，单次 sumRegion 为 O(m log n)。
# - 空间复杂度：O(mn)，每行线段树占用 4n 节点空间。
# ============================================================================

class Node:
    def __init__(self):
        self.l = 0
        self.r = 0
        self.v = 0


class SegmentTree:
    def __init__(self, nums):
        n = len(nums)
        self.nums = nums
        self.tr = [Node() for _ in range(4 * n)]
        self.build(1, 1, n)

    def build(self, u, l, r):
        self.tr[u].l = l
        self.tr[u].r = r
        if l == r:
            self.tr[u].v = self.nums[l - 1]
            return
        mid = (l + r) >> 1
        self.build(u << 1, l, mid)
        self.build(u << 1 | 1, mid + 1, r)
        self.pushup(u)

    def modify(self, u, x, v):
        # 单点修改目标位置的值为 v，并调用 pushup 维护祖先和
        if self.tr[u].l == x and self.tr[u].r == x:
            self.tr[u].v = v
            return
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        if x <= mid:
            self.modify(u << 1, x, v)
        else:
            self.modify(u << 1 | 1, x, v)
        self.pushup(u)

    def query(self, u, l, r):
        # 若节点区间被查询区间完全包含则直接返回
        if self.tr[u].l >= l and self.tr[u].r <= r:
            return self.tr[u].v
        mid = (self.tr[u].l + self.tr[u].r) >> 1
        v = 0
        if l <= mid:
            v += self.query(u << 1, l, r)
        if r > mid:
            v += self.query(u << 1 | 1, l, r)
        return v

    def pushup(self, u):
        self.tr[u].v = self.tr[u << 1].v + self.tr[u << 1 | 1].v


class NumMatrix:
    def __init__(self, matrix: list[list[int]]):
        # 每一行各自维护一棵线段树
        self.trees = [SegmentTree(row) for row in matrix]

    def update(self, row: int, col: int, val: int) -> None:
        tree = self.trees[row]
        tree.modify(1, col + 1, val)

    def sumRegion(self, row1: int, col1: int, row2: int, col2: int) -> int:
        # 遍历行区间 [row1, row2] 累加各行的线段树区间查询值
        return sum(
            self.trees[row].query(1, col1 + 1, col2 + 1)
            for row in range(row1, row2 + 1)
        )


# Your NumMatrix object will be instantiated and called as such:
# obj = NumMatrix(matrix)
# obj.update(row,col,val)
# param_2 = obj.sumRegion(row1,col1,row2,col2)
