# ============================================================================
# 1372. 二叉树中的最长交错路径 - 方法一：DFS
# 【算法思路】
# DFS 向下传递状态 (l, r)，分别表示到达当前节点时最后一步向左、向右的最长交错路径长度。
# 递归左子节点时，最后一步变为向左，故新状态为 (r + 1, 0)；递归右子节点时，最后一步变为向右，故新状态为 (0, l + 1)，全程用 max(l, r) 更新答案。
# 【图示推演】
# root(0,0) --右--> node1(0,1) --左--> node2(2,0) --右--> node3(0,3)
# 每步交替方向，长度依次递增 0 -> 1 -> 2 -> 3
# 若同向继续（如左后再左），新向左长度从 r+1=1 重新计数
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(h)，其中 n 为节点数，h 为树高。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def longestZigZag(self, root: TreeNode) -> int:
        def dfs(root, l, r):
            if root is None:
                return
            nonlocal ans
            # 用当前节点两个方向的交错长度更新答案
            ans = max(ans, l, r)
            # 向左子树转移：(r + 1, 0)
            dfs(root.left, r + 1, 0)
            # 向右子树转移：(0, l + 1)
            dfs(root.right, 0, l + 1)

        ans = 0
        dfs(root, 0, 0)
        return ans
