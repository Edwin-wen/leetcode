# ============================================================================
# 637. 二叉树的层平均值 - 方法一：BFS
#
# 【算法思路】
# 利用队列按层进行广度优先遍历（BFS）。
# 每轮循环开始前先记录当前层的节点总数 n = len(q)，随后依次弹出这 n 个节点，将节点值累加到 s（注意防 32 位整型溢出），并把非空左右孩子入队；本层遍历完毕后将 s / n 加入结果数组。
#
# 【图示推演】
# root = [3, 9, 20, null, null, 15, 7]
#   第0层 q=[3],     n=1, s=3       -> 均值 3.0
#   第1层 q=[9, 20], n=2, s=9+20=29 -> 均值 14.5
#   第2层 q=[15, 7], n=2, s=15+7=22 -> 均值 11.0
# 输出 [3.0, 14.5, 11.0]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def averageOfLevels(self, root: Optional[TreeNode]) -> list[float]:
        q = deque([root])
        ans = []
        while q:
            # 初始化当前层累加和 s 与本层节点数 n
            s, n = 0, len(q)
            for _ in range(n):
                root = q.popleft()
                # 弹出本层所有节点并累加节点值，同时将子节点入队
                s += root.val
                if root.left:
                    q.append(root.left)
                if root.right:
                    q.append(root.right)
            # 将本层平均值加入答案列表
            ans.append(s / n)
        return ans
