# ============================================================================
# 2236. 判断根结点是否等于子结点之和 - 方法一：直接判断
# 【算法思路】
# 题目保证二叉树恰好只包含 3 个结点：根结点 root、左子结点 root.left 和右子结点 root.right。
# 无需遍历或递归，直接比较根结点的值是否等于左右子结点值之和即可。
# 【图示推演】
# 示例 1：root = [10, 4, 6]
#      10
#     ╱  ╲
#    4    6
# 比较 10 == 4 + 6 -> 成立，返回 true。
# 【复杂度分析】
# 时间复杂度：O(1)，仅执行一次加法与比较。
# 空间复杂度：O(1)，不使用额外空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    # 树恰好有三个结点，无需遍历
    def checkTree(self, root: Optional[TreeNode]) -> bool:
        # 直接比较根结点值是否等于左右子结点值之和
        return root.val == root.left.val + root.right.val
