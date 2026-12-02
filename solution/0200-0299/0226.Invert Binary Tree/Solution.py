# ============================================================================
# 226. 翻转二叉树 - 方法一：递归
#
# 【算法思路】
# 翻转一棵二叉树等价于互换每个节点的左右子树，且对其左右子树递归执行同样的镜像翻转。
# 若当前节点为空直接返回；否则先分别递归翻转左子树和右子树，再将翻转后的右子树赋给当前节点的左指针、翻转后的左子树赋给当前节点的右指针，最后返回当前根节点。
#
# 【图示推演】
# 以 root = [4, 2, 7, 1, 3, 6, 9] 为例：
#         4                     4
#        ╱ ╲      递归翻转      ╱ ╲
#       2   7    =========>    7   2
#      ╱ ╲ ╱ ╲                ╱ ╲ ╱ ╲
#     1  3 6  9              9  6 3  1
#   对节点 2 交换 1,3 得 [3,1]；对节点 7 交换 6,9 得 [9,6]；最后根节点 4 交换左右孩子。
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好被访问并交换一次。
# 空间复杂度：O(n)，递归调用栈深度取决于树高，最坏链状树时为 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def invertTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        # 递归基准：空节点返回 None
        if root is None:
            return None
        # 递归翻转左右子树后，将二者交叉赋值完成交换
        l, r = self.invertTree(root.left), self.invertTree(root.right)
        root.left, root.right = r, l
        return root
