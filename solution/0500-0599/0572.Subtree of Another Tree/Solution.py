# ============================================================================
# 572. 另一棵树的子树 - 方法一：DFS 递归匹配
#
# 【算法思路】
# 设计辅助函数 same(p, q) 判断两棵二叉树结构和节点值是否完全相同。
# 在主函数 isSubtree 中遍历 root 的每个节点，只要以当前节点为根的子树与 subRoot 相同，或其左、右子树包含 subRoot 即返回 true。
#
# 【图示推演】
#       3               4
#      ╱ ╲             ╱ ╲
#     4   5    与     1   2   -> 在 root=3 处 same(3,4)=false
#    ╱ ╲                       递归左子树 root=4 -> same(4,4)=true 返回 true
#   1   2
#
# 【复杂度分析】
# 时间复杂度 O(n * m)，空间复杂度 O(max(n, m))（递归栈空间），其中 n、m 分别为两棵树的节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isSubtree(self, root: Optional[TreeNode], subRoot: Optional[TreeNode]) -> bool:
        def same(p: Optional[TreeNode], q: Optional[TreeNode]) -> bool:
            # 任一节点为空时判断是否同为空
            if p is None or q is None:
                return p is q
            # 节点值相等且左右子树分别相等时两树相同
            return p.val == q.val and same(p.left, q.left) and same(p.right, q.right)

        if root is None:
            return False
        # 检验当前子树或递归检验左右子树是否包含 subRoot
        return (
            same(root, subRoot)
            or self.isSubtree(root.left, subRoot)
            or self.isSubtree(root.right, subRoot)
        )
