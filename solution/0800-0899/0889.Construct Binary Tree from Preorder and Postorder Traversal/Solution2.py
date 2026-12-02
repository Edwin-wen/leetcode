# ============================================================================
# 889. 从前序与后序遍历序列构造二叉树 - 方法二：递归（起点与长度表示）
#
# 【算法思路】
# 与方法一核心分治思想相同，但改用三参数 dfs(i, j, n) 表示从前序下标 i、后序下标 j 开始的长度为 n 的子树区间。
# 同样先预处理后序遍历中各节点值的下标映射；若 n == 0 返回空结点，若 n == 1 直接返回单结点。
# 当 n > 1 时，以 preorder[i + 1] 作为左子树根结点，在后序中查得其位置 k，算出左子树大小 m = k - j + 1，右子树长度为 n - m - 1。
#
# 【图示推演】
# 以 preorder = [1, 2, 4, 5, 3, 6, 7], postorder = [4, 5, 2, 6, 7, 3, 1] 为例，初始 dfs(0, 0, 7)：
# 根 = preorder[0] = 1，左子根 = preorder[1] = 2（在 postorder 下标 k = 2）
# 左子树长度 m = 2 - 0 + 1 = 3  ==> 左子树 dfs(1, 0, 3)
# 右子树长度 7 - 3 - 1 = 3      ==> 右子树 dfs(4, 3, 3)
#         1
#       ╱   ╲
#      2     3
#     ╱ ╲   ╱ ╲
#    4   5 6   7
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树结点总数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def constructFromPrePost(
        self, preorder: list[int], postorder: list[int]
    ) -> Optional[TreeNode]:
        def dfs(i: int, j: int, n: int) -> Optional[TreeNode]:
            # 区间长度为 0 时返回空结点
            if n <= 0:
                return None
            # 取前序起点构造根结点
            root = TreeNode(preorder[i])
            if n == 1:
                return root
            # 定位左子树根在后序中的下标 k 并求出左子树长度 m
            k = pos[preorder[i + 1]]
            m = k - j + 1
            # 递归构造长度为 m 的左子树与长度为 n - m - 1 的右子树
            root.left = dfs(i + 1, j, m)
            root.right = dfs(i + m + 1, k + 1, n - m - 1)
            return root

        # 建立后序值到索引的哈希字典
        pos = {x: i for i, x in enumerate(postorder)}
        return dfs(0, 0, len(preorder))
