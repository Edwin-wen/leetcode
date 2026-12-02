# ============================================================================
# 589. N 叉树的前序遍历 - 方法二：迭代（栈实现）
#
# 【算法思路】
# 使用显式栈模拟前序遍历：先将根节点入栈。
# 每次从栈顶弹出节点并将其值加入结果列表，随后按从右到左的逆序将所有子节点入栈，从而保证最左子节点最先被弹出。
#
# 【图示推演】
#   树: 1 -> [3, 2, 4],  3 -> [5, 6]
#   stk=[1] -> 弹 1, 逆序压 4,2,3 -> stk=[4, 2, 3]
#   弹 3, 逆序压 6,5 -> stk=[4, 2, 6, 5] -> 依次弹 5, 6, 2, 4 -> [1,3,5,6,2,4]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点数。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""


class Solution:
    def preorder(self, root: 'Node') -> list[int]:
        ans = []
        # 空树返回空列表
        if root is None:
            return ans
        stk = [root]
        while stk:
            # 弹出栈顶并记录当前节点值
            node = stk.pop()
            ans.append(node.val)
            # 逆序将子节点压栈以实现先左后右弹出
            for child in node.children[::-1]:
                stk.append(child)
        return ans
