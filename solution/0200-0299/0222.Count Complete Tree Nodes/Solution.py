# ============================================================================
# 222. 完全二叉树的节点个数 - 方法一：递归
#
# 【算法思路】
# 不区分满二叉树与普通分支，直接利用二叉树递归定义：空树节点数为 0，非空树节点数为根节点本身 1 加上左、右子树的节点总数。
# 通过后序位置汇总左右子树返回值，对整棵树进行一次完整遍历即可得到总结点数。
#
# 【图示推演】
# 以完全二叉树 [1, 2, 3, 4, 5, 6] 为例：
#         1
#        ╱ ╲
#       2   3
#      ╱ ╲ ╱
#     4  5 6
#   count(2) = 1 + count(4) + count(5) = 1 + 1 + 1 = 3
#   count(3) = 1 + count(6) + count(null) = 1 + 1 + 0 = 2
#   count(1) = 1 + 3 + 2 = 6
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点个数，每个节点恰好访问一次。
# 空间复杂度：O(log n)（最坏递归栈深为完全二叉树高度 ⌈log2(n+1)⌉，一般二叉树为 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def countNodes(self, root: Optional[TreeNode]) -> int:
        # 递归终止条件：空节点返回 0
        if root is None:
            return 0
        # 当前根节点 1 加上左右子树的节点数之和
        return 1 + self.countNodes(root.left) + self.countNodes(root.right)
