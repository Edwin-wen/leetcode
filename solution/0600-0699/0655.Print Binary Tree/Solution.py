# ============================================================================
# 655. 输出二叉树 - 方法一：两次 DFS（先求树高再填表）
#
# 【算法思路】
# 题目规定高度为 height（根节点高度为 0，单节点树 height = 0）的二叉树需要放在 m = height + 1 行、n = 2^(height + 1) - 1 列的矩阵中。
# 因此分两步完成：第一步通过 DFS 计算树的高度 h（空节点返回 -1，非空节点返回 1 + max(左高, 右高)）；据此初始化 m x n 的空字符串矩阵。
# 第二步从根节点放置在顶行正中 (0, (n - 1) / 2) 开始再次 DFS 填表：每到一个节点 (r, c)，写入节点值字符串，若存在左、右子节点，则分别放在下一行的 (r + 1, c - 2^(h - r - 1)) 与 (r + 1, c + 2^(h - r - 1))。
#
# 【图示推演】
# 示例：root = [1, 2, 3, null, 4]，求得高度 h = 2 -> m = 3, n = 7
# 第 0 行：根 1 放在 c = (7-1)/2 = 3
# 第 1 行：偏移 2^(2-0-1) = 2 -> 左子 2 在 (1, 1)，右子 3 在 (1, 5)
# 第 2 行：偏移 2^(2-1-1) = 1 -> 节点 2 的右子 4 在 (2, 1+1) = (2, 2)
# 结果矩阵：[['','','','1','','',''], ['','2','','','','3',''], ['','','4','','','','']]
#
# 【复杂度分析】
# - 时间复杂度：O(h * 2^h)，其中 h 为树高，需要初始化并填充 (h + 1) x (2^(h + 1) - 1) 的矩阵。
# - 空间复杂度：O(h)，不计返回结果矩阵，两次递归调用栈深度均为 O(h)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def printTree(self, root: Optional[TreeNode]) -> list[list[str]]:
        # 首次 DFS 求取树高，空节点高度定义为 -1
        def height(root):
            if root is None:
                return -1
            return 1 + max(height(root.left), height(root.right))

        def dfs(root, r, c):
            if root is None:
                return
            # 填充当前节点字符串，并向下一行的对称偏移列递归
            ans[r][c] = str(root.val)
            dfs(root.left, r + 1, c - 2 ** (h - r - 1))
            dfs(root.right, r + 1, c + 2 ** (h - r - 1))

        h = height(root)
        # 根据树高创建 (h + 1) x (2^(h + 1) - 1) 的空字符串矩阵
        m, n = h + 1, 2 ** (h + 1) - 1
        ans = [[""] * n for _ in range(m)]
        dfs(root, 0, (n - 1) // 2)
        return ans
