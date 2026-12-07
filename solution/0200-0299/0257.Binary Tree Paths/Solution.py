# ============================================================================
# 257. 二叉树的所有路径 - 方法一：深度优先搜索 + 回溯
#
# 【题目描述】
# 给你一个二叉树的根节点 root。
#
# 按 任意顺序 ，返回所有 从根节点到叶子节点 的路径。
#
# 叶子节点 是指没有子节点的节点。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,2,3,null,5]
# 输出：["1->2->5","1->3"]
#
# 示例 2：
#
# 输入：root = [1]
# 输出：["1"]
#
# 提示：
#
# - 树中节点的数目在范围 [1, 100] 内
#
# - -100 <= Node.val <= 100
#
# 【算法思路】
# 从根节点出发沿树向下做深度优先搜索（DFS），使用路径列表 t 动态记录从根到当前节点的节点值序列。
# 每次进入非空节点先将其值加入 t；若当前节点为叶子节点（左右孩子均为空），则将 t 中的元素用 「->」 拼接成完整路径存入答案；否则继续递归左右子树。
# 在离开当前节点返回上层前，将当前节点从 t 末尾弹出（回溯），恢复状态以供其他分支复用。
#
# 【图示推演】
# 以 root = [1, 2, 3, null, 5] 为例：
#        1
#       ╱ ╲
#      2   3
#       ╲
#        5
# DFS 路径轨迹：
#   入 1 -> t=[1] -> 入 2 -> t=[1,2] -> 入 5(叶子) -> 收录 「1->2->5」 -> 弹 5, 弹 2
#   入 3(叶子) -> t=[1,3] -> 收录 「1->3」 -> 弹 3, 弹 1
#
# 【复杂度分析】
# 时间复杂度：O(n^2)，每个节点访问一次，但在叶子节点拼接路径字符串最多耗时 O(n)，共有 O(n) 个叶子。
# 空间复杂度：O(n)，递归栈与路径数组 t 的最大深度不超过节点总数 n。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def binaryTreePaths(self, root: Optional[TreeNode]) -> list[str]:
        def dfs(root: Optional[TreeNode]):
            if root is None:
                return
            # 前序位置将当前节点值加入路径列表 t
            t.append(str(root.val))
            # 遇到叶子节点时拼接当前路径加入答案
            if root.left is None and root.right is None:
                ans.append("->".join(t))
            else:
                dfs(root.left)
                dfs(root.right)
            # 退出当前节点前弹出路径末尾元素进行回溯
            t.pop()

        ans = []
        t = []
        dfs(root)
        return ans
