# ============================================================================
# 2583. 二叉树中的第 K 大层和 - 方法二：DFS + 排序
#
# 【题目描述】
# 给你一棵二叉树的根节点 root 和一个正整数 k 。
#
# 树中的 层和 是指 同一层 上节点值的总和。
#
# 返回树中第 k 大的层和（不一定不同）。如果树少于 k 层，则返回 -1 。
#
# 注意，如果两个节点与根节点的距离相同，则认为它们在同一层。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [5,8,9,2,1,3,7,4,6], k = 2
# 输出：13
# 解释：树中每一层的层和分别是：
# - Level 1: 5
# - Level 2: 8 + 9 = 17
# - Level 3: 2 + 1 + 3 + 7 = 13
# - Level 4: 4 + 6 = 10
# 第 2 大的层和等于 13 。
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [1,2,null,3], k = 1
# 输出：3
# 解释：最大的层和是 3 。
#
# 提示：
#
# - 树中的节点数为 n
#
# - 2 <= n <= 10^5
#
# - 1 <= Node.val <= 10^6
#
# - 1 <= k <= n
#
# 【算法思路】
# 使用深度优先搜索遍历二叉树，递归时携带当前节点深度 d（根节点深度为 0）。
# 若层和数组 arr 长度不超过 d，说明首次到达第 d 层，先追加 0；随后将当前节点值累加到 arr[d]。
# DFS 结束后，若 arr.size() < k 返回 -1，否则对 arr 排序并返回第 k 大的层和。
#
# 【图示推演】
# 以 root = [1, 2, null, 3], k = 1 为例：
#   dfs(1, 0) -> arr = [1]
#   dfs(2, 1) -> arr = [1, 2]
#   dfs(3, 2) -> arr = [1, 2, 3]
#   降序排列 [3, 2, 1] -> 第 1 大层和为 3。
#
# 【复杂度分析】
# 时间复杂度：O(n + h log h)，DFS 遍历 O(n)，排序层和数组 O(h log h)。
# 空间复杂度：O(h)，递归调用栈与层和数组均为 O(h)（最坏 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def kthLargestLevelSum(self, root: Optional[TreeNode], k: int) -> int:
        def dfs(root, d):
            if root is None:
                return
            # 首次进入深度 d 时追加初始层和 0
            if len(arr) <= d:
                arr.append(0)
            # 将节点值累加至对应深度 d
            arr[d] += root.val
            dfs(root.left, d + 1)
            dfs(root.right, d + 1)

        arr = []
        dfs(root, 0)
        # 层数不足 k 返回 -1，否则返回第 k 大层和
        return -1 if len(arr) < k else nlargest(k, arr)[-1]
