# ============================================================================
# 590. N 叉树的后序遍历 - 方法三：显式栈
#
# 【算法思路】
# 为避免 N 叉树深度高达 1000 时递归爆栈，改用显式栈迭代完成遍历。
# 弹出栈顶节点后先写入其值，再按从左到右顺序将子节点入栈，得到「根-右-左」遍历序；最后整体反转（或头插）即还原为「左-右-根」后序遍历。
#
# 【图示推演】
#   stk=[1] -> 弹 1, 正序压 3,2,4 -> stk=[3,2,4]
#   弹 4 -> 弹 2 -> 弹 3, 压 5,6 -> 弹 6 -> 弹 5
#   弹出序列 [1, 4, 2, 3, 6, 5] 反转 -> [5, 6, 3, 2, 4, 1]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为节点总数。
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
            # 弹出节点并记入根-右-左列表
            node = stk.pop()
            ans.append(node.val)
            # 顺序压入所有子节点
            for child in node.children:
                stk.append(child)
        # 整体反转获得左-右-根后序
        return ans[::-1]
