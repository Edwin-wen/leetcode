# ============================================================================
# 590. N 叉树的后序遍历 - 方法二：迭代（栈实现）
#
# 【算法思路】
# 后序遍历顺序为「左 -> 右 -> 根」，将其整体反转恰好对应「根 -> 右 -> 左」。
# 借助显式栈从根开始弹出节点写入答案，并按从左到右的顺序压入子节点（这样右子树会先被弹出），最终将序列反转（或直接头插）即可。
#
# 【图示推演】
#   树: 1 -> [3, 2, 4],  3 -> [5, 6]
#   栈按「根-右-左」弹出: 1 -> 4 -> 2 -> 3 -> 6 -> 5
#   整体反转得到后序: [5, 6, 3, 2, 4, 1]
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
    def postorder(self, root: 'Node') -> list[int]:
        ans = []
        if root is None:
            return ans
        stk = [root]
        while stk:
            # 出栈节点并按根-右-左顺序写入 ans
            node = stk.pop()
            ans.append(node.val)
            # 从左到右入栈子节点使最右孩子先弹出
            for child in node.children:
                stk.append(child)
        # 切片反转得到最终后序遍历序列
        return ans[::-1]
