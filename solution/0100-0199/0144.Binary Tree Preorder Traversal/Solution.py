# ============================================================================
# 144. 二叉树的前序遍历 - 方法一：递归遍历
#
# 【算法思路】
# 前序遍历的访问顺序为「根节点 -> 左子树 -> 右子树」。
# 利用递归定义：遇空节点直接返回；否则先将当前节点值加入结果列表，再依次递归遍历左、右子树。
#
# 【图示推演】
# 以 root = [1, null, 2, 3] 为例：
#     1
#      ╲
#       2
#      ╱
#     3
# dfs(1): 记录 1 -> dfs(null) 返回 -> dfs(2)
# dfs(2): 记录 2 -> dfs(3) -> dfs(null) 返回
# dfs(3): 记录 3 -> 左右均为空返回  => ans = [1, 2, 3]
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点恰好被访问一次。
# 空间复杂度：O(n)，递归调用栈深度最坏为树高 n（链状树）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def preorderTraversal(self, root: Optional[TreeNode]) -> list[int]:
        def dfs(root):
            # 空节点直接结束当前递归分支
            if root is None:
                return
            # 先将根节点值加入结果列表
            ans.append(root.val)
            # 按左子树、右子树的顺序递归
            dfs(root.left)
            dfs(root.right)

        ans = []
        dfs(root)
        return ans
