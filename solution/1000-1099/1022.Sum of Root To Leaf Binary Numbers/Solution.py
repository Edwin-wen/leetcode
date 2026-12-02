# ============================================================================
# 1022. 从根到叶的二进制数之和 - 方法一：递归
#
# 【算法思路】
# 每条从根节点到叶节点的路径对应一个从高位到低位的二进制数。沿着树向下递归时，把父节点传下的路径前缀值 x 左移一位并或上当前节点值 root.val，即 x = (x << 1) | root.val。
# 若当前节点为空，说明不存在有效路径，返回 0。
# 若当前节点左右子树皆为空（即叶节点），直接返回累计好的二进制数 x；否则递归返回左右子树的路径和之和。
#
# 【图示推演】
# 以 root = [1, 0, 1, 0, 1, 0, 1] 为例：
#         1 (x=1)
#       ╱         ╲
#     0 (10=2)    1 (11=3)
#    ╱   ╲       ╱   ╲
#   0(4)  1(5)  0(6)  1(7)
# 叶子总和 = 4 + 5 + 6 + 7 = 22。
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点恰好访问一次。
# 空间复杂度：O(n)，最坏情况（链状树）递归调用栈深度为 n。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def sumRootToLeaf(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode], x: int) -> int:
            # 空节点不形成完整路径，返回 0
            if root is None:
                return 0
            # 前缀数值左移一位并或上当前节点值
            x = x << 1 | root.val
            # 左右子节点皆为 None 时为叶节点，返回完整路径二进制值
            if root.left == root.right:
                return x
            # 合并左右子树所有根到叶路径之和
            return dfs(root.left, x) + dfs(root.right, x)

        return dfs(root, 0)
