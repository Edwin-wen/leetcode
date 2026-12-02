# ============================================================================
# 1448. 统计二叉树中好节点的数目 - 方法一：深度优先搜索（DFS）
# 【算法思路】
# 从根向下递归遍历，参数 mx 记录从根到当前节点父节点路径上的最大值（初始传入小于 -10^4 的极小值）。
# 若当前节点值不小于 mx，则该节点为好节点，答案加 1 并更新 mx = root.val，随后继续递归左右子树。
# 【图示推演】
# root = [3, 1, 4, 3, null, 1, 5]
# dfs(3, -inf): 3 >= -inf -> 好节点(ans=1), mx=3
#   左枝: dfs(1, 3) 1<3 -> dfs(3, 3) 3>=3 好节点(ans=2)
#   右枝: dfs(4, 3) 4>=3 好节点(ans=3), mx=4 -> dfs(1, 4) 1<4, dfs(5, 4) 5>=4 好节点(ans=4)
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(h)（最坏 O(n)），其中 n 为节点数，h 为树高。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def goodNodes(self, root: TreeNode) -> int:
        def dfs(root: TreeNode, mx: int):
            if root is None:
                return
            nonlocal ans
            # 当前节点值不小于路径最大值 mx，计为好节点并更新 mx
            if mx <= root.val:
                ans += 1
                mx = root.val
            # 携带路径最大值递归左右子树
            dfs(root.left, mx)
            dfs(root.right, mx)

        ans = 0
        # 初始路径最大值设为小于 -10^4 的极小值
        dfs(root, -1000000)
        return ans
