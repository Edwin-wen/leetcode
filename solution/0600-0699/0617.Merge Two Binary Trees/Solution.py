# ============================================================================
# 617. 合并二叉树 - 方法一：递归
#
# 【算法思路】
# 同时从两棵树的根节点出发同步前序遍历合并：
# 若某一方当前节点为空，则直接返回另一方子树；若双方均非空，则将两节点值相加构造新节点（或累加到其中一方），并递归合并左子树与右子树。
#
# 【图示推演】
#    树1: 1       树2: 2         合并后: 3
#        ╱ ╲          ╱ ╲               ╱ ╲
#       3   2        1   3             4   5
#      ╱                ╲   ╲           ╱ ╲   ╲
#     5                  4   7         5   4   7
#   root1=null 返回 root2; root2=null 返回 root1; 均非空则相加并递归左右
#
# 【复杂度分析】
# 时间复杂度 O(min(m, n))，空间复杂度 O(min(m, n))（递归栈深度），其中 m, n 分别为两棵树的节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def mergeTrees(
        self, root1: Optional[TreeNode], root2: Optional[TreeNode]
    ) -> Optional[TreeNode]:
        # root1 为空时返回 root2
        if root1 is None:
            return root2
        # root2 为空时返回 root1
        if root2 is None:
            return root1
        # 构造新节点，节点值为两树对应节点值之和
        node = TreeNode(root1.val + root2.val)
        # 递归合并两棵树的左、右子树
        node.left = self.mergeTrees(root1.left, root2.left)
        node.right = self.mergeTrees(root1.right, root2.right)
        return node
