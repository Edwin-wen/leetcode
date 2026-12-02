# ============================================================================
# 98. 验证二叉搜索树：中序遍历递归
#
# 【算法思路】
# 有效二叉搜索树的中序遍历结果必然是严格单调递增序列，这比单独校验「左孩子 < 根 < 右孩子」更加充分且等价于全局子树值域约束。
# 在递归中序遍历过程中维护全局/闭包变量 prev 记录上一个访问到的节点（或节点值）：先递归检验左子树，若左子树非法直接返回 false；再判断当前节点值是否严格大于 prev，若满足 prev >= cur 则违反严格递增性质返回 false；最后更新 prev 并递归右子树。
#
# 【图示推演】
# 示例：root = [5, 1, 4, null, null, 3, 6]
# 中序遍历顺序：1 -> 5 -> 3 -> 4 -> 6
# 1) 访问 1: prev=null -> 更新 prev=1
# 2) 访问 5: 1 < 5 合法 -> 更新 prev=5
# 3) 访问 3: prev(5) >= 3，破坏严格递增性质！立即返回 false
#
# 【复杂度分析】
# 时间复杂度：O(n)，最坏遍历全部 n 个节点；空间复杂度：O(n)，取决于递归调用栈深度。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isValidBST(self, root: Optional[TreeNode]) -> bool:
        def dfs(root: Optional[TreeNode]) -> bool:
            if root is None:
                return True
            # 先检验左子树，不合法则立即提前返回
            if not dfs(root.left):
                return False
            nonlocal prev
            # 初值 prev = -inf 统一处理首节点；后续节点须严格大于 prev
            if prev >= root.val:
                return False
            # 更新 prev 为当前节点值，再递归检查右子树
            prev = root.val
            return dfs(root.right)

        prev = -inf
        return dfs(root)
