# ============================================================================
# 1506. 找到 N 叉树的根节点 - 方法一：位运算
# 【算法思路】
# 在 tree 数组中，除根节点外，每个节点都会出现两次：一次作为数组元素，一次作为其父节点的子节点；唯独根节点只出现一次。
# 利用异或运算 a ^ a = 0 的性质，将所有节点的值及其所有子节点的值全部异或到 x 中，成对出现的非根节点值相互抵消，最终 x 即为根节点的值，再遍历一次找到对应节点即可。
# 【图示推演】
# 树: 1 -> [2, 3], 3 -> [4]
# 遍历节点及其孩子异或: (1 ^ 2 ^ 3) ^ (2) ^ (3 ^ 4) ^ (4) = 1
# 再次遍历 tree 找到 node.val == 1 -> 返回根节点 1
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为节点总数。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children if children is not None else []
"""


class Solution:
    def findRoot(self, tree: list['Node']) -> 'Node':
        x = 0
        for node in tree:
            # 异或节点自身值
            x ^= node.val
            for child in node.children:
                # 异或所有子节点值，成对抵消后仅保留根节点值
                x ^= child.val
        # 在 tree 中找出值等于 x 的根节点
        return next(node for node in tree if node.val == x)
