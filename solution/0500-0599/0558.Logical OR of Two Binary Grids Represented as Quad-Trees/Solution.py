# ============================================================================
# 558. 四叉树交集 - 方法一：分治递归 + 叶子短路与合并
#
# 【算法思路】
# 两棵表示相同尺寸网格的四叉树做按位逻辑或（OR）时，可直接基于四叉树结构分治合并而无需展开成网格：
# 1) 若两节点均为叶子，直接返回值为 t1.val || t2.val 的叶子节点；2) 若仅一方为叶子（如 t1），当 t1.val 为 true 时该区域全 1（OR 短路），直接返回 t1，否则全 0 与 t2 相或等于 t2，直接返回 t2；
# 3) 若均为内部节点，递归合并四个象限；若合并后的四个子节点全部为叶子且值完全相同，说明该区域已变为纯色，必须合并回单个叶子节点（复用 topLeft 即可）以符合四叉树规范。
#
# 【图示推演】
# 示例：t1 为内部节点 [0,1 / 1,1]，t2 为内部节点 [1,0 / 1,1]
# 四个象限各自递归 OR：
#   topLeft: 0||1=1 (叶), topRight: 1||0=1 (叶), bottomLeft: 1||1=1 (叶), bottomRight: 1||1=1 (叶)
# 四个子节点均为 val=true 的叶子 -> 触发合并，整棵树收拢为单个叶子 Node(val=true, isLeaf=true)
#
# 【复杂度分析】
# - 时间复杂度：O(N1 + N2)，其中 N1、N2 分别为两棵四叉树的节点数，遇到叶子即可短路返回。
# - 空间复杂度：O(max(H1, H2))，递归调用栈深度不超过较高四叉树的高度（网格边长为 n 时高度不超过 log n）。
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
    def intersect(self, quadTree1: "Node", quadTree2: "Node") -> "Node":
        def dfs(t1, t2):
            # 两者皆为叶子节点时直接求逻辑或返回新叶子
            if t1.isLeaf and t2.isLeaf:
                return Node(t1.val or t2.val, True)
            # 任一节点为叶子时按「1 或 X = 1，0 或 X = X」直接短路返回
            if t1.isLeaf:
                return t1 if t1.val else t2
            if t2.isLeaf:
                return t2 if t2.val else t1
            res = Node()
            res.topLeft = dfs(t1.topLeft, t2.topLeft)
            res.topRight = dfs(t1.topRight, t2.topRight)
            res.bottomLeft = dfs(t1.bottomLeft, t2.bottomLeft)
            res.bottomRight = dfs(t1.bottomRight, t2.bottomRight)
            isLeaf = (
                res.topLeft.isLeaf
                and res.topRight.isLeaf
                and res.bottomLeft.isLeaf
                and res.bottomRight.isLeaf
            )
            sameVal = (
                res.topLeft.val
                == res.topRight.val
                == res.bottomLeft.val
                == res.bottomRight.val
            )
            # 若四个递归结果都是同值叶子节点，向上合并为一个叶子节点
            if isLeaf and sameVal:
                res = res.topLeft
            return res

        return dfs(quadTree1, quadTree2)
