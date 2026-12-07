# ============================================================================
# 1110. 删点成林 - 方法一：DFS
# 【题目描述】
# 给出二叉树的根节点 root，树上每个节点都有一个不同的值。
#
# 如果节点值在 to_delete 中出现，我们就把该节点从树上删去，最后得到一个森林（一些不相交的树构成的集合）。
#
# 返回森林中的每棵树。你可以按任意顺序组织答案。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,2,3,4,5,6,7], to_delete = [3,5]
# 输出：[[1,2,null,4],[6],[7]]
#
# 示例 2：
#
# 输入：root = [1,2,4,null,3], to_delete = [3]
# 输出：[[1,2,4]]
#
# 提示：
#
# - 树中的节点数最大为 1000。
#
# - 每个节点都有一个介于 1 到 1000 之间的值，且各不相同。
#
# - to_delete.length <= 1000
#
# - to_delete 包含一些从 1 到 1000、各不相同的值。
#
# 【算法思路】
# 先将 to_delete 中的待删节点值存入布尔数组（或哈希集合）s，以 O(1) 时间判断节点是否需要删除。
# 使用后序 DFS 函数 dfs(root)：先递归处理左右子树并更新 root.left 与 root.right；若当前节点需删除，则将其非空的左右孩子作为新树根加入答案，并向上返回空指针以切断父子边；否则返回当前节点。
# 递归结束后，若原根节点 root 未被删除，也将其加入答案列表。
# 【图示推演】
# 示例：root = [1,2,3,4,5,6,7], to_delete = [3,5]
#         1                 删除 3、5 后：
#       ╱   ╲                 1      6    7
#      2     [3]             ╱
#     ╱ ╲   ╱   ╲           2
#    4  [5] 6    7         ╱
#                         4
# 后序回溯：删 5 切断 2.right；删 3 时收集 6、7 并切断 1.right；最后收集根 1
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点访问一次。
# 空间复杂度：O(n)，用于存储待删标记与递归调用栈。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def delNodes(
        self, root: Optional[TreeNode], to_delete: list[int]
    ) -> list[TreeNode]:
        def dfs(root: Optional[TreeNode]) -> Optional[TreeNode]:
            if root is None:
                return None
            # 后序递归更新左右子树引用
            root.left, root.right = dfs(root.left), dfs(root.right)
            # 当前节点不在待删集合中，保留并返回
            if root.val not in s:
                return root
            if root.left:
                # 当前节点待删，将存活左孩子加入森林
                ans.append(root.left)
            if root.right:
                # 当前节点待删，将存活右孩子加入森林
                ans.append(root.right)
            return None

        s = set(to_delete)
        ans = []
        # 原根节点若存活则加入结果
        if dfs(root):
            ans.append(root)
        return ans
