# ============================================================================
# 2583. 二叉树中的第 K 大层和 - 方法一：BFS + 排序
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
# 使用广度优先搜索（层序遍历）按层遍历二叉树，每层累加该层所有节点值（使用 64 位整数防溢出）
# 并存入数组 arr。遍历结束后，若总层数小于 k 则返回 -1；
# 否则将 arr 降序排序（或取前 k 大），返回第 k 大的层和 arr[k - 1]。
#
# 【图示推演】
# 以 root = [5, 8, 9, 2, 1, 3, 7, 4, 6], k = 2 为例：
#   第 1 层：5
#   第 2 层：8 + 9 = 17
#   第 3 层：2 + 1 + 3 + 7 = 13
#   第 4 层：4 + 6 = 10
#   层和降序排列：[17, 13, 10, 5] -> 第 2 大为 13。
#
# 【复杂度分析】
# 时间复杂度：O(n + h log h)，其中 n 为节点数，h 为树高（最坏 O(n log n)）。
# 空间复杂度：O(n)，BFS 队列与层和数组最坏占用 O(n) 空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def kthLargestLevelSum(self, root: Optional[TreeNode], k: int) -> int:
        arr = []
        q = deque([root])
        while q:
            t = 0
            # 按当前队列长度分层累加每层节点值
            for _ in range(len(q)):
                root = q.popleft()
                t += root.val
                if root.left:
                    q.append(root.left)
                if root.right:
                    q.append(root.right)
            # 记录当前层和
            arr.append(t)
        # 层数不足 k 返回 -1，否则用 nlargest 取出第 k 大层和
        return -1 if len(arr) < k else nlargest(k, arr)[-1]
