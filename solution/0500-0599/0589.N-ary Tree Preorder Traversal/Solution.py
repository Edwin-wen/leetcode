# ============================================================================
# 589. N 叉树的前序遍历 - 方法一：递归
#
# 【算法思路】
# N 叉树的前序遍历顺序为：先访问当前根节点，再从左到右依次递归遍历每棵子树。
# 若当前节点为空则直接返回；否则将当前节点值写入答案，并按 children 顺序递归。
#
# 【图示推演】
#         1
#       ╱ | ╲
#      3  2  4     访问顺序: 1 -> (3 -> 5 -> 6) -> 2 -> 4
#     ╱ ╲          结果: [1, 3, 5, 6, 2, 4]
#    5   6
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)（最坏树高为 n 的递归栈开销），其中 n 为节点数。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""


class Solution:
    def preorder(self, root: "Node") -> list[int]:
        def dfs(root):
            # 空节点递归边界
            if root is None:
                return
            # 先访问根值再依次递归所有子节点
            ans.append(root.val)
            # 按顺序遍历 children 列表
            for child in root.children:
                dfs(child)

        ans = []
        dfs(root)
        return ans
