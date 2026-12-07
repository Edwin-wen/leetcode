# ============================================================================
# 1373. 二叉搜索子树的最大键值和 - 方法一：DFS
# 【题目描述】
# 给你一棵以 root 为根的 二叉树 ，请你返回 任意 二叉搜索子树的最大键值和。
#
# 二叉搜索树的定义如下：
#
# - 任意节点的左子树中的键值都 小于 此节点的键值。
#
# - 任意节点的右子树中的键值都 大于 此节点的键值。
#
# - 任意节点的左子树和右子树都是二叉搜索树。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,4,3,2,4,2,5,null,null,null,null,null,null,4,6]
# 输出：20
# 解释：键值为 3 的子树是和最大的二叉搜索树。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [4,3,null,1,2]
# 输出：2
# 解释：键值为 2 的单节点子树是和最大的二叉搜索树。
#
# 示例 3：
#
# 输入：root = [-4,-2,-5]
# 输出：0
# 解释：所有节点键值都为负数，和最大的二叉搜索树为空。
#
# 示例 4：
#
# 输入：root = [2,1,3]
# 输出：6
#
# 示例 5：
#
# 输入：root = [5,4,8,3,null,6,3]
# 输出：7
#
# 提示：
#
# - 每棵树有 1 到 40000 个节点。
#
# - 每个节点的键值在 [-4 * 10^4 , 4 * 10^4] 之间。
#
# 【算法思路】
# 后序遍历返回四元组 (isBST, minVal, maxVal, sum)，分别表示当前子树是否为 BST、最小值、最大值及节点键值和；空树返回 (1, +inf, -inf, 0)。
# 若左右子树均为 BST 且 lmax < root.val < rmin，则当前子树是合法 BST，累加键值和并更新全局最大答案，否则返回非 BST 标记。
# 【图示推演】
# 子树 [3, 2, 5, null, null, 4, 6]:
# 左(2): (1,2,2,2); 右(5->4,6): (1,4,6,15)
# 根(3): 2 < 3 < 4 成立 -> 合法 BST，和 = 2+15+3 = 20，更新 ans = 20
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
    def maxSumBST(self, root: Optional[TreeNode]) -> int:
        def dfs(root: Optional[TreeNode]) -> tuple:
            if root is None:
                # 空树视为合法 BST，返回 (1, inf, -inf, 0)
                return 1, inf, -inf, 0
            lbst, lmi, lmx, ls = dfs(root.left)
            rbst, rmi, rmx, rs = dfs(root.right)
            # 检查左右子树均为 BST 且 lmx < root.val < rmi
            if lbst and rbst and lmx < root.val < rmi:
                nonlocal ans
                s = ls + rs + root.val
                # 更新最大 BST 键值和并返回当前子树信息
                ans = max(ans, s)
                return 1, min(lmi, root.val), max(rmx, root.val), s
            return 0, 0, 0, 0

        ans = 0
        dfs(root)
        return ans
