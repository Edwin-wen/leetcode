# ============================================================================
# 654. 最大二叉树 - 方法三：单调递减栈
#
# 【算法思路】
# 观察笛卡尔树（最大二叉树）的结构性质：每个节点 v 的父节点，是它左侧最近的大于 v 的元素和右侧最近的大于 v 的元素中较小的那一个。
# 从左到右扫描 nums，维护一个节点值单调递减的栈 stk：
# 1) 当栈顶元素的值小于当前值 v 时，不断弹出栈顶并用 last 记录最后一个弹出的节点（它是 v 左侧所有比 v 小的元素中的最大值），循环结束后令 node->left = last；
# 2) 弹出结束后若栈非空，此时栈顶是 v 左侧最近的大于 v 的节点，暂时将 v 挂为栈顶的右孩子（stk.top()->right = node），若右侧还有更大者出现，未来会被新的节点覆盖修正；
# 3) 将当前节点压入栈中。遍历完毕后，栈底元素即为全局最大值（树根）。
#
# 【图示推演】
# 示例：nums = [3, 2, 1, 6, 0, 5]
# v=3: stk=[3]; v=2: 3.right=2, stk=[3,2]; v=1: 2.right=1, stk=[3,2,1]
# v=6: 依次弹出 1,2,3 (last=3), 6.left=3, stk=[6]
# v=0: 6.right=0, stk=[6,0]; v=5: 弹出 0 (last=0), 5.left=0, 6.right=5, stk=[6,5]
# 最终栈底 6 为整棵最大二叉树的根节点
#
# 【复杂度分析】
# - 时间复杂度：O(n)，每个元素最多入栈一次、出栈一次。
# - 空间复杂度：O(n)，单调栈最多同时保存 n 个树节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def constructMaximumBinaryTree(self, nums: list[int]) -> Optional[TreeNode]:
        stk = []
        for v in nums:
            node = TreeNode(v)
            last = None
            # 弹出所有值小于 v 的栈顶节点，最后一个被弹出者为 v 的左子树根
            while stk and stk[-1].val < v:
                last = stk.pop()
            node.left = last
            # 若栈不为空，将当前节点作为栈顶元素的右子节点
            if stk:
                stk[-1].right = node
            stk.append(node)
        # 栈底元素是全局最大值，即整棵最大二叉树的根
        return stk[0]
