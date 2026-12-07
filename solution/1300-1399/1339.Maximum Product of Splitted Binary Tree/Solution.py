# ============================================================================
# 1339. 分裂二叉树的最大乘积 - 方法一：两次 DFS
# 【题目描述】
# 给你一棵二叉树，它的根为 root 。请你删除 1 条边，使二叉树分裂成两棵子树，且它们子树和的乘积尽可能大。
#
# 由于答案可能会很大，请你将结果对 10^9 + 7 取模后再返回。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,2,3,4,5,6]
# 输出：110
# 解释：删除红色的边，得到 2 棵子树，和分别为 11 和 10 。它们的乘积是 110 （11*10）
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [1,null,2,3,4,null,null,5,6]
# 输出：90
# 解释：移除红色的边，得到 2 棵子树，和分别是 15 和 6 。它们的乘积为 90 （15*6）
#
# 示例 3：
#
# 输入：root = [2,3,9,10,7,8,6,5,4,11,1]
# 输出：1025
#
# 示例 4：
#
# 输入：root = [1,1]
# 输出：1
#
# 提示：
#
# - 每棵树最多有 50000 个节点，且至少有 2 个节点。
#
# - 每个节点的值在 [1, 10000] 之间。
#
# 【算法思路】
# 删除树中任意一条边会将二叉树分成两棵子树，若整棵树的节点总和为 s，其中一棵子树和为 t，则另一棵必为 s - t，乘积为 t * (s - t)。
# 第一次 DFS 求出整棵树节点总和 s；第二次 DFS 后序计算每个节点的子树和 t，当 t < s 时用 t * (s - t) 更新全局最大乘积，最后对 10^9 + 7 取模。
# 【图示推演】
# 示例: root = [1, 2, 3, 4, 5, 6]
# 第一次 DFS: 整树总和 s = 1+2+3+4+5+6 = 21
# 第二次 DFS 枚举各子树和 t:
#   子树(4): t=4  -> 4*17=68;   子树(5): t=5  -> 5*16=80
#   子树(2): t=11 -> 11*10=110; 子树(6): t=6  -> 6*15=90
#   子树(3): t=9  -> 9*12=108 -> 最大乘积 ans = 110
# 【复杂度分析】
# 时间复杂度：O(n)，两次 DFS 各遍历每个节点一次。
# 空间复杂度：O(n)，递归栈深度最坏为树的高度 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def maxProduct(self, root: Optional[TreeNode]) -> int:
        def sum(root: Optional[TreeNode]) -> int:
            if root is None:
                return 0
            # 第一次 DFS 计算整棵树所有节点值之和 s
            return root.val + sum(root.left) + sum(root.right)

        def dfs(root: Optional[TreeNode]) -> int:
            if root is None:
                return 0
            # 第二次 DFS 计算当前子树和 t
            t = root.val + dfs(root.left) + dfs(root.right)
            nonlocal ans, s
            if t < s:
                # 更新断开该子树与父节点连边后的最大乘积
                ans = max(ans, t * (s - t))
            return t

        mod = 10**9 + 7
        s = sum(root)
        ans = 0
        dfs(root)
        return ans % mod
