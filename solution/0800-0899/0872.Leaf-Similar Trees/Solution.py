# ============================================================================
# 872. 叶子相似的树 - 方法一：深度优先搜索（DFS）
#
# 【算法思路】
# 一棵树的叶值序列是按从左到右顺序排列的所有叶子节点值。对二叉树进行先左后右的深度优先搜索（DFS），即可天然按从左到右的顺序访问全部叶子。
# 分别对 root1 和 root2 执行 DFS，当某节点左右子节点均为空（即 root.left == root.right）时将其值加入列表，最后比较两个叶值序列是否完全相等。
#
# 【图示推演】
# 示例：root1 = [1, 2, 3], root2 = [1, 3, 2]
#     1              1
#    ╱ ╲            ╱ ╲
#   2   3          3   2
# DFS(root1) -> 叶值序列 l1 = [2, 3]
# DFS(root2) -> 叶值序列 l2 = [3, 2]
# l1 != l2 -> 返回 false
#
# 【复杂度分析】
# - 时间复杂度：O(n1 + n2)，其中 n1、n2 分别为两棵树的节点数，每个节点访问一次。
# - 空间复杂度：O(n1 + n2)，用于存储叶值序列及 DFS 递归栈。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def leafSimilar(self, root1: Optional[TreeNode], root2: Optional[TreeNode]) -> bool:
        def dfs(root: Optional[TreeNode], nums: list[int]) -> None:
            # 左右子节点同为 None 时为叶子节点，记录节点值
            if root.left == root.right:
                nums.append(root.val)
                return
            # 先递归左子树再递归右子树，保证从左到右顺序
            if root.left:
                dfs(root.left, nums)
            if root.right:
                dfs(root.right, nums)

        l1, l2 = [], []
        dfs(root1, l1)
        dfs(root2, l2)
        # 比较两棵树的叶值列表是否相等
        return l1 == l2
