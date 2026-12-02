# ============================================================================
# 427. 建立四叉树 - 方法一：DFS 分治构建
#
# 【算法思路】
# 定义递归函数 dfs(a, b, c, d) 为左上角 (a, b)、右下角 (c, d) 所围成的正方形子矩阵构造四叉树。
# 扫描该子矩阵是否仅包含同一种值（全 0 或全 1）：若是，则构造叶子节点（isLeaf = true，val 为该颜色）直接返回。
# 否则说明区域内同时存在 0 和 1，创建非叶节点并将子矩阵沿行中点 (a+c)/2 与列中点 (b+d)/2 均分为四块，递归构造 topLeft、topRight、bottomLeft 和 bottomRight 四个子节点。
#
# 【图示推演】
# 对区域 [a..c, b..d] 令 mr = (a+c)/2, mc = (b+d)/2：
#   +---------------+---------------+
#   | topLeft       | topRight      |
#   | (a,b)..(mr,mc)| (a,mc+1)..(mr,d)|
#   +---------------+---------------+
#   | bottomLeft    | bottomRight   |
#   | (mr+1,b)..(c,mc)| (mr+1,mc+1)..(c,d)|
#   +---------------+---------------+
#
# 【复杂度分析】
# 时间复杂度：O(n^2 log n)，四叉树最多有 log n 层，每层所有子块总面积之和为 n^2。
# 空间复杂度：O(log n)，递归栈最大深度为 log n（不计返回四叉树本身占用的 O(n^2) 节点空间）。
# ============================================================================

"""
# Definition for a QuadTree node.
class Node:
    def __init__(self, val, isLeaf, topLeft, topRight, bottomLeft, bottomRight):
        self.val = val
        self.isLeaf = isLeaf
        self.topLeft = topLeft
        self.topRight = topRight
        self.bottomLeft = bottomLeft
        self.bottomRight = bottomRight
"""


class Solution:
    def construct(self, grid: list[list[int]]) -> 'Node':
        def dfs(a, b, c, d):
            # 扫描子区域判断是全 0、全 1 还是混合区域
            zero = one = 0
            for i in range(a, c + 1):
                for j in range(b, d + 1):
                    if grid[i][j] == 0:
                        zero = 1
                    else:
                        one = 1
            isLeaf = zero + one == 1
            val = isLeaf and one
            # 全同区域直接构建叶子节点返回
            if isLeaf:
                return Node(grid[a][b], True)
            # 按行列中点切分为四个子区域递归构建非叶节点
            topLeft = dfs(a, b, (a + c) // 2, (b + d) // 2)
            topRight = dfs(a, (b + d) // 2 + 1, (a + c) // 2, d)
            bottomLeft = dfs((a + c) // 2 + 1, b, c, (b + d) // 2)
            bottomRight = dfs((a + c) // 2 + 1, (b + d) // 2 + 1, c, d)
            return Node(val, isLeaf, topLeft, topRight, bottomLeft, bottomRight)

        return dfs(0, 0, len(grid) - 1, len(grid[0]) - 1)
