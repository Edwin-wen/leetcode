# ============================================================================
# 971. 翻转二叉树以匹配先序遍历 - 方法一：DFS 贪心匹配
#
# 【算法思路】
# 二叉树节点值互不相同且与 voyage 构成 1..n 的排列，因此先序遍历中每个位置的期望值唯一确定。
# 使用全局下标 i 同步推进先序遍历：访问当前节点 root 时，若 root.val != voyage[i]，则无论如何翻转均无法匹配，标记失败返回 [-1]。
# 否则 i 自增 1；此时若左子树存在且左孩子值不等于下一期望值 voyage[i]，则必须翻转当前节点（记录 root.val），先递归右子树再递归左子树；否则按常规「先左后右」递归。
#
# 【图示推演】
# 以 root = [1, 2, 3], voyage = [1, 3, 2] 为例：
#   1. 访问节点 1：与 voyage[0]=1 匹配，i 增至 1。
#   2. 左孩子 2 != voyage[1]=3，触发翻转：ans.push(1)。
#   3. 先遍历右子树（节点 3 == voyage[1]，i->2），再遍历左子树（节点 2 == voyage[2]，i->3）。
#   匹配成功，返回 [1]。
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为树节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def flipMatchVoyage(self, root: Optional[TreeNode], voyage: list[int]) -> list[int]:
        def dfs(root):
            nonlocal i, ok
            if root is None or not ok:
                return
            # 当前节点值不等于 voyage[i]，说明整体匹配失败
            if root.val != voyage[i]:
                ok = False
                return
            i += 1
            # 左子树为空或左孩子值恰好为下一个期望值，不翻转按先左后右递归
            if root.left is None or root.left.val == voyage[i]:
                dfs(root.left)
                dfs(root.right)
            else:
                # 否则必须翻转当前节点：记录节点值并交换左右递归顺序
                ans.append(root.val)
                dfs(root.right)
                dfs(root.left)

        ans = []
        i = 0
        ok = True
        dfs(root)
        # 根据匹配标记 ok 返回答案或 [-1]
        return ans if ok else [-1]
