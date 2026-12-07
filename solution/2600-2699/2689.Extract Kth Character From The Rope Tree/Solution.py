# ============================================================================
# 2689. 从 Rope 树中提取第 K 个字符 - 方法一：DFS 还原字符串
#
# 【算法思路】
# 定义递归函数 dfs(root) 返回以 root 为根的子树所表示的字符串：空节点返回空串，叶子节点（len == 0 或 val 非空）返回 root.val，内部节点返回左右子树结果的拼接。
# 递归还原出整棵树的字符串 S[root] 后，直接返回下标 k - 1 对应的字符。
#
# 【图示推演】
# 示例：root = [10, 4, 「abcpoe」, 「g」, 「rta」], k = 6
#         10
#       ╱    ╲
#      4    「abcpoe」
#    ╱   ╲
#  「g」 「rta」
# 1. 左子树拼接：dfs(4) = 「g」 + 「rta」 = 「grta」
# 2. 根节点拼接：dfs(10) = 「grta」 + 「abcpoe」 = 「grtaabcpoe」
# 3. 取第 k=6 个字符（下标 5）：「b」
#
# 【复杂度分析】
# - 时间复杂度：O(n * L)，n 为节点数，L 为还原后的字符串总长度（最坏每次拼接复制字符串）。
# - 空间复杂度：O(n + L)，用于递归调用栈及存储拼接后的字符串。
# ============================================================================

# Definition for a rope tree node.
# class RopeTreeNode(object):
#     def __init__(self, len=0, val="", left=None, right=None):
#         self.len = len
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def getKthCharacter(self, root: Optional[object], k: int) -> str:
        def dfs(root):
            if root is None:
                return ""
            # 叶子节点 len 为 0，直接返回其字符串 val
            if root.len == 0:
                return root.val
            # 内部节点拼接左右子树返回的字符串
            return dfs(root.left) + dfs(root.right)

        # 返回完整字符串的第 k 个字符（下标 k-1）
        return dfs(root)[k - 1]
