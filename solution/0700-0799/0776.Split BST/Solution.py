# ============================================================================
# 776. 拆分二叉搜索树 - 方法一：递归
#
# 【算法思路】
# 递归函数返回长度为 2 的节点数组 [small, large]，分别代表拆分后「所有节点 <= target」的 BST 根和「所有节点 > target」的 BST 根。
# 若当前节点 root 为空，直接返回 [null, null]。
# 若 root.val <= target，则 root 及其整个左子树都属于 small，只需递归拆分 root.right 得到 [l, r]，令 root.right = l 接回较小部分，返回 [root, r]；反之若 root.val > target，则 root 及其整个右子树都属于 large，递归拆分 root.left 得到 [l, r]，令 root.left = r，返回 [l, root]。
#
# 【图示推演】
# 示例：root = [4, 2, 6, 1, 3, 5, 7], target = 2
# 1. 根 4 > 2 -> 拆分左子树 2：
#    2 <= 2 -> 拆分右子树 3：
#      3 > 2 -> 拆分 3 的左子树 null 得 [null, null]，3.left=null -> 返回 [null, 3]
#    2.right = null -> 返回 [2(左1), 3]
# 2. 4.left = 3 -> 最终返回 [2(左1), 4(左3, 右6(5,7))]
#
# 【复杂度分析】
# - 时间复杂度：O(h)，其中 h 为 BST 的高度，最坏退化为链时为 O(n)。
# - 空间复杂度：O(h)，递归调用栈深度等于树高 h，最坏 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def splitBST(
        self, root: Optional[TreeNode], target: int
    ) -> list[Optional[TreeNode]]:
        def dfs(root):
            # 递归边界：空节点拆分为 [None, None]
            if root is None:
                return [None, None]
            # root.val <= target 时递归拆分右子树，并将右子树较小半接回 root.right
            if root.val <= target:
                l, r = dfs(root.right)
                root.right = l
                return [root, r]
            else:
                # root.val > target 时递归拆分左子树，并将左子树较大半接回 root.left
                l, r = dfs(root.left)
                root.left = r
                return [l, root]

        return dfs(root)
