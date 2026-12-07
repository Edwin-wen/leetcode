# ============================================================================
# 938. 二叉搜索树的范围和 - 方法一：DFS
#
# 【题目描述】
# 给定二叉搜索树的根结点 root，返回值位于范围 [low, high] 之间的所有结点的值的和。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [10,5,15,3,7,null,18], low = 7, high = 15
# 输出：32
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [10,5,15,3,7,13,18,1,null,6], low = 6, high = 10
# 输出：23
#
# 提示：
#
# - 树中节点数目在范围 [1, 2 * 10^4] 内
#
# - 1
#
# - 1
#
# - 所有 Node.val 互不相同
#
# 【算法思路】
# 利用二叉搜索树（BST）「左子树严格小于根、右子树严格大于根」的有序性质，对常规 DFS 进行剪枝。
# 对于当前结点 root，设其值为 x：若 low <= x <= high 则将 x 计入当前贡献，否则贡献为 0。
# 若 x > low，说明左子树中仍可能存在 >= low 的结点，递归累加左子树；否则左子树全部 <= x <= low，可直接剪枝跳过。
# 同理，若 x < high，说明右子树中仍可能存在 <= high 的结点，递归累加右子树；否则直接跳过右子树。
#
# 【图示推演】
# 以 root = [10,5,15,3,7,null,18], low = 7, high = 15 为例：
#         10        ──> 10 在 [7,15] 内 (sum=10)；10>7 查左，10<15 查右
#        ╱  ╲
#       5    15     ──> 5<7 不计入，5<=7 剪枝左子树(3)，5<15 查右(7)
#      ╱ ╲     ╲    ──> 15 在 [7,15] 内 (sum+=15)；15>=15 剪枝右子树(18)
#     3   7    18   ──> 7 在 [7,15] 内 (sum+=7)
# 累计结果：10 + 15 + 7 = 32（结点 3 和 18 均被剪枝跳过）。
#
# 【复杂度分析】
# 时间复杂度：O(n)，最坏情况下所有结点均落在区间内需遍历整棵树；空间复杂度：O(n)，为递归调用栈的最坏深度。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def rangeSumBST(self, root: Optional[TreeNode], low: int, high: int) -> int:
        def dfs(root: Optional[TreeNode]) -> int:
            if root is None:
                return 0
            x = root.val
            # 统计当前结点值在 [low, high] 范围内的贡献
            ans = x if low <= x <= high else 0
            # 仅当 x > low 时递归左子树
            if x > low:
                ans += dfs(root.left)
            # 仅当 x < high 时递归右子树
            if x < high:
                ans += dfs(root.right)
            return ans

        return dfs(root)
