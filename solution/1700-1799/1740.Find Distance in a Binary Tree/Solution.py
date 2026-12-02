# ============================================================================
# 1740. 找到二叉树中的距离 - 方法一：最近公共祖先 (LCA) + DFS 求深度
#
# 【算法思路】
# 二叉树中任意两节点 p 和 q 之间的唯一简单路径必经过它们的最近公共祖先 g = LCA(p, q)，因此两点距离等于 dist(g, p) + dist(g, q)。
# 1. 递归求 LCA：若当前节点为空或值等于 p/q 则直接返回；否则分别在左右子树递归查找，若左右均非空说明当前节点即为 LCA，否则返回非空一侧。
# 2. 从 g 出发分别 DFS 计算到 p 和 q 的边数（未找到返回 -1，找到目标返回 0，回溯时返回 1 + max(left, right)），相加即得答案。
#
# 【图示推演】
# 例：树 root = [3, 5, 1, 6, 2, 0, 8], p = 5, q = 0
#         3  <-- LCA(5, 0)
#       ╱   ╲
#      5     1
#           ╱
#          0
#   dfs(3, 5) = 1，dfs(3, 0) = 2 -> 总距离 = 1 + 2 = 3
#
# 【复杂度分析】
# - 时间复杂度：O(n)，其中 n 为二叉树节点数，求 LCA 与两次 DFS 均至多遍历整棵树一次。
# - 空间复杂度：O(h)，其中 h 为二叉树高度，为递归调用栈的空间开销。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findDistance(self, root: Optional[TreeNode], p: int, q: int) -> int:
        def lca(root, p, q):
            # 遇到空节点或命中 p/q 时直接返回
            if root is None or root.val in [p, q]:
                return root
            left = lca(root.left, p, q)
            right = lca(root.right, p, q)
            if left is None:
                return right
            if right is None:
                return left
            # 左右子树均非空，当前节点即为 LCA
            return root

        def dfs(root, v):
            if root is None:
                return -1
            if root.val == v:
                return 0
            left, right = dfs(root.left, v), dfs(root.right, v)
            if left == right == -1:
                return -1
            # 在子树中找到目标节点，路径边数加 1
            return 1 + max(left, right)

        g = lca(root, p, q)
        # 返回 LCA 到 p 和 q 的距离之和
        return dfs(g, p) + dfs(g, q)
