# ============================================================================
# 1660. 纠正二叉树 - 方法一：DFS
#
# 【算法思路】
# 无效节点的右指针错误地指向了同层右侧的某个节点。若采用「先右子树、后左子树」的顺序进行 DFS，
# 被错误指向的右侧节点一定会在无效节点之前被访问并加入集合 vis。
# 因此当遍历到节点 root 时，若发现 root.right 已在 vis 中，即可确认 root 为无效节点，直接返回 null 将其整棵子树移除。
#
# 【图示推演】
# 示例：root = [1, 2, 3]，错误边 2.right -> 3
#   先右后左 DFS：访问 1 -> 访问 3（vis={1, 3}）
#   再访问 2：检查 2.right == 3 已在 vis 中 -> 返回 null
#   最终 1.left 置为 null，返回纠正后的树 [1, null, 3]
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点最多访问一次。
# 空间复杂度：O(n)，哈希集合 vis 与递归栈空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def correctBinaryTree(self, root: TreeNode) -> TreeNode:
        def dfs(root):
            # 若右孩子已在 vis 中，说明当前节点为无效节点，返回 None
            if root is None or root.right in vis:
                return None
            # 将当前节点加入已访问集合
            vis.add(root)
            # 先右后左递归，保证同层右侧节点先被记录
            root.right = dfs(root.right)
            root.left = dfs(root.left)
            return root

        vis = set()
        return dfs(root)
