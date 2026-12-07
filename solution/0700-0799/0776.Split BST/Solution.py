# ============================================================================
# 776. 拆分二叉搜索树 - 方法一：递归
#
# 【题目描述】
# 给你一棵二叉搜索树（BST）的根结点 root 和一个整数 target 。请将该树按要求拆分为两个子树：其中第一个子树结点的值都必须小于等于给定的目标值；另一个子树结点的值都必须大于目标值；树中并非一定要存在值为 target 的结点。
#
# 除此之外，树中大部分结构都需要保留，也就是说原始树中父节点 p 的任意子节点 c ，假如拆分后它们仍在同一个子树中，那么结点 p 应仍为 c 的父结点。
#
# 按顺序返回 两个子树的根结点的数组 。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [4,2,6,1,3,5,7], target = 2
# 输出：[[2,1],[4,3,6,null,null,5,7]]
#
# 示例 2:
#
# 输入: root = [1], target = 1
# 输出: [[1],[]]
#
# 提示：
#
# - 二叉搜索树节点个数在 [1, 50] 范围内
#
# - 0 <= Node.val, target <= 1000
#
# 【算法思路】
# 递归函数返回长度为 2 的节点数组 [small, large]，分别代表拆分后「所有节点 <= target」的 BST 根和「所有节点 > target」的 BST 根。
# 若当前节点 root 为空，直接返回 [null, null]。
# 若 root.val <= target，则 root 及其整个左子树都属于 small，只需递归拆分 root.right 得到 [l, r]，令 root.right = l 接回较小部分，返回 [root, r]；反之若 root.val > target，则 root 及其整个右子树都属于 large，递归拆分 root.left 得到 [l, r]，令 root.left = r，返回 [l, root]。
#
# 【图示推演】
# 示例：root = [4, 2, 6, 1, 3, 5, 7], target = 2
# 1. 根 4 > 2 -> 拆分左子树 2：
#    2 <= 2 -> 拆分右子树 3：
#      3 > 2 -> 拆分 3 的左子树 null 得 [null, null]，3.left=null -> 返回 [null, 3]
#    2.right = null -> 返回 [2(左1), 3]
# 2. 4.left = 3 -> 最终返回 [2(左1), 4(左3, 右6(5,7))]
#
# 【复杂度分析】
# - 时间复杂度：O(h)，其中 h 为 BST 的高度，最坏退化为链时为 O(n)。
# - 空间复杂度：O(h)，递归调用栈深度等于树高 h，最坏 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def splitBST(
        self, root: Optional[TreeNode], target: int
    ) -> list[Optional[TreeNode]]:
        def dfs(root):
            # 递归边界：空节点拆分为 [None, None]
            if root is None:
                return [None, None]
            # root.val <= target 时递归拆分右子树，并将右子树较小半接回 root.right
            if root.val <= target:
                l, r = dfs(root.right)
                root.right = l
                return [root, r]
            else:
                # root.val > target 时递归拆分左子树，并将左子树较大半接回 root.left
                l, r = dfs(root.left)
                root.left = r
                return [l, root]

        return dfs(root)
