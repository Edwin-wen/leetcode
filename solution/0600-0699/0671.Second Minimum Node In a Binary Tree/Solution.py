# ============================================================================
# 671. 二叉树中第二小的节点 - 方法一：DFS 遍历求严格次小值
#
# 【题目描述】
# 给定一个非空特殊的二叉树，每个节点都是正数，并且每个节点的子节点数量只能为 2 或 0。如果一个节点有两个子节点的话，那么该节点的值等于两个子节点中较小的一个。
#
# 更正式地说，即 root.val = min(root.left.val, root.right.val) 总成立。
#
# 给出这样的一个二叉树，你需要输出所有节点中的 第二小的值 。
#
# 如果第二小的值不存在的话，输出 -1 。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [2,2,5,null,null,5,7]
# 输出：5
# 解释：最小的值是 2 ，第二小的值是 5 。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [2,2,2]
# 输出：-1
# 解释：最小的值是 2, 但是不存在第二小的值。
#
# 提示：
#
# - 树中节点数目在范围 [1, 25] 内
#
# - 1 <= Node.val <= 2^31 - 1
#
# - 对于树中每个节点 root.val == min(root.left.val, root.right.val)
#
# 【算法思路】
# 由题意「每个非叶子节点的值等于其两个子节点中的较小者」可知，整棵二叉树的最小节点值必然就是根节点 root.val。
# 因此问题等价于：在整棵二叉树的所有节点中，找出严格大于根节点值 root.val 的最小值；若所有节点的值都等于 root.val，则不存在第二小的值，返回 -1。
# 直接对二叉树执行 DFS 遍历，维护当前找到的候选次小值 ans（初值为 -1）：每当访问到满足 node.val > root.val 的节点时，用 node.val 更新 ans（若 ans == -1 则直接赋值，否则取 min(ans, node.val)）。
#
# 【图示推演】
# 示例：root = [2, 2, 5, null, null, 5, 7]，根节点最小值为 v = 2
# DFS 遍历全树节点值：[2, 2, 5, 5, 7]
# 跳过等于 2 的节点；遇到 5 (> 2) -> ans = 5
# 遇到 7 (> 2) -> ans = min(5, 7) = 5 -> 最终返回 5
#
# 【复杂度分析】
# - 时间复杂度：O(n)，其中 n 为树中节点数量，最多遍历整棵树所有节点一次。
# - 空间复杂度：O(n)，递归调用栈深度最坏为树高 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findSecondMinimumValue(self, root: Optional[TreeNode]) -> int:
        def dfs(root):
            if root:
                # 深度优先遍历左右子树所有节点
                dfs(root.left)
                dfs(root.right)
                nonlocal ans, v
                # 仅考虑严格大于树根值 v 的节点并取其最小值
                if root.val > v:
                    ans = root.val if ans == -1 else min(ans, root.val)

        # 记录树根值 v 作为全局最小值基准
        ans, v = -1, root.val
        dfs(root)
        return ans
