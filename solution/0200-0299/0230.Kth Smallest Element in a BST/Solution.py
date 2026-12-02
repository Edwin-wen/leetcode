# ============================================================================
# 230. 二叉搜索树中第 K 小的元素 - 方法一：中序遍历
#
# 【算法思路】
# 二叉搜索树（BST）的中序遍历序列天然严格递增，因此中序遍历访问到的第 k 个节点即为整棵树第 k 小的元素。
# 使用显式栈模拟中序遍历：不断向左下压栈直至为空，每次弹栈访问节点时将 k 减 1，一旦 k == 0 立刻返回当前节点值，从而无需遍历完后续节点。
#
# 【图示推演】
# 以 BST root = [5, 3, 6, 2, 4, null, null, 1], k = 3 为例：
#   压左链入栈: [5, 3, 2, 1]
#   弹出 1 -> k=2 (右空)
#   弹出 2 -> k=1 (右空)
#   弹出 3 -> k=0 => 命中！直接返回 3（节点 4、5、6 无需访问）。
#
# 【复杂度分析】
# 时间复杂度：O(H + k)，其中 H 为树高（平衡时 O(log n)，最坏退化为 O(n)），先沿左链下探 H 步再弹出 k 个节点。
# 空间复杂度：O(H)，显式栈最多保存从根到叶路径上的 H 个节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def kthSmallest(self, root: Optional[TreeNode], k: int) -> int:
        stk = []
        while root or stk:
            if root:
                # 一路向左压栈，延后处理根节点与右子树
                stk.append(root)
                root = root.left
            else:
                root = stk.pop()
                # 弹出栈顶即为下一个升序元素，k 递减为 0 时直接返回
                k -= 1
                if k == 0:
                    return root.val
                # 切换至右孩子，对其子树重复左链压栈流程
                root = root.right
