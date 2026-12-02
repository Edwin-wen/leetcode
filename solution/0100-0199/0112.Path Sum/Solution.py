# ============================================================================
# 112. 路径总和 - 方法一：深度优先搜索（DFS）
#
# 【算法思路】
# 从根节点向下递归遍历，在路径延伸的过程中同步维护路径累计和（或剩余目标和）：
# 1. 若当前节点为空，无法构成有效路径，返回 false；
# 2. 更新当前路径和 s += root.val（或从目标值中减去 root.val）；
# 3. 当且仅当到达叶子节点（左右孩子均为空）且路径和等于 targetSum（或剩余为 0）时返回 true；
# 4. 否则递归检查左子树或右子树是否存在满足条件的路径，任意一侧成立即可。
#
# 【图示推演】
# 以 root = [5, 4, 8, 11, null, 13, 4, 7, 2], targetSum = 22 为例：
#   5 (s=5) -> 4 (s=9) -> 11 (s=20) -> 7 (叶子, s=27 != 22, false)
#                                   -> 2 (叶子, s=22 == 22, true!)
# 左分支短路命中 true，直接逐层返回 true。
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点最多被访问一次；空间复杂度：O(h)，h 为树高（递归栈空间，最坏 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def hasPathSum(self, root: Optional[TreeNode], targetSum: int) -> bool:
        def dfs(root, s):
            # 空节点直接返回 False
            if root is None:
                return False
            # 累加路径和
            s += root.val
            # 检查是否抵达叶子节点且总和等于 targetSum
            if root.left is None and root.right is None and s == targetSum:
                return True
            return dfs(root.left, s) or dfs(root.right, s)

        return dfs(root, 0)
