# ============================================================================
# 1120. 子树的最大平均值 - 方法一：递归
# 【算法思路】
# 设计后序遍历递归函数 dfs(root)，返回以 root 为根的子树的 (节点值之和 s, 节点个数 n)。
# 先递归获取左右子树的和与节点数，汇总得到当前子树的 s = root.val + ls + rs 与 n = 1 + ln + rn，用 s / n 更新全局最大平均值 ans，再将 (s, n) 返回给父节点。
# 【图示推演】
# 示例：root = [5, 6, 1]
#       5
#     ╱   ╲
#    6     1
# dfs(6) -> (6, 1), avg = 6.0 -> ans = 6.0
# dfs(1) -> (1, 1), avg = 1.0 -> ans = 6.0
# dfs(5) -> (5+6+1, 1+1+1) = (12, 3), avg = 4.0 -> ans = 6.0
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点仅访问一次。
# 空间复杂度：O(n)，最坏情况下递归栈深度为树高 n。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def maximumAverageSubtree(self, root: Optional[TreeNode]) -> float:
        def dfs(root):
            if root is None:
                return 0, 0
            # 后序递归求左右子树的和与节点数
            ls, ln = dfs(root.left)
            rs, rn = dfs(root.right)
            # 汇总当前子树的节点和与节点总数
            s = root.val + ls + rs
            n = 1 + ln + rn
            nonlocal ans
            # 以当前子树平均值更新全局最大值 ans
            ans = max(ans, s / n)
            return s, n

        ans = 0
        dfs(root)
        return ans
