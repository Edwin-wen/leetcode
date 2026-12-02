# ============================================================================
# 1382. 将二叉搜索树变平衡 - 方法一：中序遍历 + 构造平衡二叉树
# 【算法思路】
# 二叉搜索树（BST）的中序遍历结果是一个严格递增的有序序列。
# 先通过中序 DFS 将原树所有节点值收集到数组 nums 中；再编写分治函数 build(i, j) 根据区间 [i, j] 重建平衡 BST。
# 每次选取区间中点 mid = (i + j) >> 1 作为当前根节点，递归构建左子树 [i, mid - 1] 与右子树 [mid + 1, j]，可保证左右子树节点数相差不超过 1，从而得到平衡 BST。
# 【图示推演】
# 原树: 1 -> 2 -> 3 -> 4 (右斜链)
# 中序遍历得到有序数组: nums = [1, 2, 3, 4]
# build(0, 3): mid=1 (值 2) 为根
#   左子树 build(0, 0) -> 节点 1
#   右子树 build(2, 3) -> mid=2 (值 3) 为根, 右孩子为节点 4
# 【复杂度分析】
# 时间复杂度：O(n)，中序遍历与重建树各访问每个节点一次。
# 空间复杂度：O(n)，用于存储有序数组 nums 及递归栈空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def balanceBST(self, root: TreeNode) -> TreeNode:
        def dfs(root: TreeNode):
            if root is None:
                return
            dfs(root.left)
            # 中序遍历收集递增序列
            nums.append(root.val)
            dfs(root.right)

        def build(i: int, j: int) -> TreeNode:
            if i > j:
                return None
            # 取区间中点作为根节点以保证左右子树平衡
            mid = (i + j) >> 1
            left = build(i, mid - 1)
            right = build(mid + 1, j)
            # 递归构造左右子树并返回根节点
            return TreeNode(nums[mid], left, right)

        nums = []
        dfs(root)
        return build(0, len(nums) - 1)
