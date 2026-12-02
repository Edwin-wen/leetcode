# ============================================================================
# 563. 二叉树的坡度 - 方法一：递归（后序遍历）
#
# 【算法思路】
# 每个节点的坡度等于左右子树节点值之和的绝对值差，整棵树的坡度是所有节点坡度之和。
# 通过后序 DFS 自底向上返回子树节点总和，回溯时顺便把 |l - r| 累加到全局答案 ans 中。
#
# 【图示推演】
#       4 (|10-16|=6)     后序回溯过程:
#      ╱ ╲                node=3,5,7 -> 坡度 0, 返回和 3,5,7
#     2   9 (|0-7|=7)     node=2     -> |3-5|=2, 返回和 3+5+2=10
#    ╱ ╲   ╲              node=9     -> |0-7|=7, 返回和 0+7+9=16
#   3   5   7             node=4     -> |10-16|=6, 总坡度=2+7+6=15
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数（递归栈空间）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findTilt(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode]) -> int:
            # 空节点子树和为 0
            if root is None:
                return 0
            # 递归统计左右子树和
            l, r = dfs(root.left), dfs(root.right)
            nonlocal ans
            # 把当前节点坡度累加到 ans，返回 l + r + root.val
            ans += abs(l - r)
            return l + r + root.val

        ans = 0
        dfs(root)
        return ans
