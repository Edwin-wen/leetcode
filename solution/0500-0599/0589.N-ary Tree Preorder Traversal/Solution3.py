# ============================================================================
# 589. N 叉树的前序遍历 - 方法三：显式栈
#
# 【算法思路】
# 题目中 N 叉树最大深度可达 1000，深链递归容易触发栈溢出风险，因此采用显式栈进行迭代先序遍历。
# 空树直接返回空列表；非空时将根入栈，循环弹出节点记入答案并将子节点从右往左压栈，直至栈空。
#
# 【图示推演】
#   初始 stk = [1] (root)
#   弹出 1 -> ans=[1], 子节点 [3,2,4] 逆序入栈得 [4,2,3]
#   弹出 3 -> ans=[1,3], 子节点 [5,6] 逆序入栈得 [4,2,6,5] -> 最终 [1,3,5,6,2,4]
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
    def preorder(self, root: 'Node') -> list[int]:
        ans = []
        # 空树直接返回空列表
        if root is None:
            return ans
        stk = [root]
        while stk:
            # 弹出栈顶并收集节点值
            node = stk.pop()
            ans.append(node.val)
            # 按从右到左顺序入栈子节点
            for child in node.children[::-1]:
                stk.append(child)
        return ans
