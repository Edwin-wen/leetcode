# ============================================================================
# 889. 从前序与后序遍历序列构造二叉树 - 方法一：递归（双区间端点表示）
#
# 【题目描述】
# 给定两个整数数组，preorder 和 postorder ，其中 preorder 是一个具有 无重复 值的二叉树的前序遍历，postorder 是同一棵树的后序遍历，重构并返回二叉树。
#
# 如果存在多个答案，您可以返回其中 任何 一个。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：preorder = [1,2,4,5,3,6,7], postorder = [4,5,2,6,7,3,1]
# 输出：[1,2,3,4,5,6,7]
#
# 示例 2:
#
# 输入: preorder = [1], postorder = [1]
# 输出: [1]
#
# 提示：
#
# - 1 <= preorder.length <= 30
#
# - 1 <= preorder[i] <= preorder.length
#
# - preorder 中所有值都 不同
#
# - postorder.length == preorder.length
#
# - 1 <= postorder[i] <= postorder.length
#
# - postorder 中所有值都 不同
#
# - 保证 preorder 和 postorder 是同一棵二叉树的前序遍历和后序遍历
#
# 【算法思路】
# 前序遍历顺序为「根-左-右」，后序遍历顺序为「左-右-根」。先用哈希表记录后序遍历中每个值对应的下标以便快速切分。
# 设计递归函数 dfs(a, b, c, d)，根据前序区间 [a, b] 和后序区间 [c, d] 构造子树根结点 preorder[a]。
# 若区间长度为 1 直接返回叶结点；否则取 preorder[a + 1] 作为左子树的根，在后序中找到其下标 i，由此算出左子树结点数 m = i - c + 1，进而递归构造左右子树。
#
# 【图示推演】
# 以 preorder = [1, 2, 4, 5, 3, 6, 7], postorder = [4, 5, 2, 6, 7, 3, 1] 为例：
# 根为 preorder[0] = 1；左子根为 preorder[1] = 2，在 postorder 中下标 i = 2
# 左子树大小 m = 2 - 0 + 1 = 3：
#   前序: [1] | [2, 4, 5] | [3, 6, 7]
#          根    左子树     右子树
#   后序: [4, 5, 2] | [6, 7, 3] | [1]
#          左子树      右子树     根
# 递归构建左子树 (1,3,0,2) 与右子树 (4,6,3,5) 即得完整二叉树。
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树结点数（包含哈希表与递归栈空间）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def constructFromPrePost(
        self, preorder: list[int], postorder: list[int]
    ) -> Optional[TreeNode]:
        def dfs(a: int, b: int, c: int, d: int) -> Optional[TreeNode]:
            # 区间为空则返回 None
            if a > b:
                return None
            # 创建当前子树的根结点
            root = TreeNode(preorder[a])
            if a == b:
                return root
            # 查询左子根 preorder[a + 1] 在后序中的索引，并求左子树长度 m
            i = pos[preorder[a + 1]]
            m = i - c + 1
            # 按前序与后序对应的区间范围递归生成左右子树
            root.left = dfs(a + 1, a + m, c, i)
            root.right = dfs(a + m + 1, b, i + 1, d - 1)
            return root

        # 建立后序值到下标的映射字典
        pos = {x: i for i, x in enumerate(postorder)}
        return dfs(0, len(preorder) - 1, 0, len(postorder) - 1)
