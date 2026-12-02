# ============================================================================
# 429. N 叉树的层序遍历 - 方法一：广度优先搜索（BFS）
#
# 【算法思路】
# 利用队列按层扩展 N 叉树：若根节点为空直接返回空数组，否则先将根节点入队。
# 每轮循环开始前先记录当前队列长度 n（即当前层的节点数），依次弹出这 n 个节点，将节点值收集到本层列表 t，同时把它们的所有子节点按顺序入队。
# 当前层全部弹出后将 t 加入答案，重复直到队列为空。
#
# 【图示推演】
# 以 root = [1, null, 3, 2, 4, null, 5, 6] 为例：
#   第 0 层 (队列 [1])     -> 弹出 1，入队 3,2,4   -> ans = [[1]]
#   第 1 层 (队列 [3,2,4]) -> 弹出 3,2,4，入队 5,6 -> ans = [[1], [3,2,4]]
#   第 2 层 (队列 [5,6])   -> 弹出 5,6，无孩子     -> ans = [[1], [3,2,4], [5,6]]
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅入队和出队各一次。
# 空间复杂度：O(n)，队列最多同时容纳一层的节点数（最坏 O(n)）。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val=None, children=None):
        self.val = val
        self.children = children
"""


class Solution:
    def levelOrder(self, root: 'Node') -> list[list[int]]:
        ans = []
        if root is None:
            return ans
        q = deque([root])
        while q:
            t = []
            # 仅遍历当前层的 len(q) 个节点
            for _ in range(len(q)):
                root = q.popleft()
                t.append(root.val)
                # 将孩子节点按序全部扩展进队列尾部
                q.extend(root.children)
            # 本层收集结束，追加至答案列表
            ans.append(t)
        return ans
