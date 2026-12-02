# ============================================================================
# 1161. 最大层内元素和 - 方法二：DFS
# 【算法思路】
# 使用数组 s 记录各层的节点值总和，其中 s[i] 对应第 i + 1 层（0-indexed 深度）。
# 深度优先遍历二叉树，若首次到达深度 i 则向 s 追加当前节点值，否则累加到 s[i]；遍历结束后扫描数组 s，找出最大值首次出现的下标并加 1 返回。
# 【图示推演】
# 以 root = [1, 7, 0, 7, -8, null, null] 为例：
#   DFS 累加各深度节点值 -> s = [1, 7+0, 7+(-8)] = [1, 7, -1]
#   扫描 s：最大值 7 首次出现在下标 1
#   返回 1 + 1 = 2。
# 【复杂度分析】
# 时间复杂度：O(n)，遍历所有节点一次；空间复杂度：O(n)，递归栈及层和数组大小均为 O(h) ≤ O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def maxLevelSum(self, root: Optional[TreeNode]) -> int:
        def dfs(node, i):
            if node is None:
                return
            # 首次到达深度 i 时追加层和，否则累加
            if i == len(s):
                s.append(node.val)
            else:
                s[i] += node.val
            # 递归遍历左右子树，深度加 1
            dfs(node.left, i + 1)
            dfs(node.right, i + 1)

        s = []
        dfs(root, 0)
        # 返回最大层和首次出现的下标加 1
        return s.index(max(s)) + 1
