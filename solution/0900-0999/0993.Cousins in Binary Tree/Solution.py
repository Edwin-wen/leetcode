# ============================================================================
# 993. 二叉树的堂兄弟节点 - 方法一：BFS
# 【题目描述】
# 在二叉树中，根节点位于深度 0 处，每个深度为 k 的节点的子节点位于深度 k+1 处。
#
# 如果二叉树的两个节点深度相同，但 父节点不同 ，则它们是一对堂兄弟节点。
#
# 我们给出了具有唯一值的二叉树的根节点 root ，以及树中两个不同节点的值 x 和 y 。
#
# 只有与值 x 和 y 对应的节点是堂兄弟节点时，才返回 true 。否则，返回 false。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,2,3,4], x = 4, y = 3
# 输出：false
#
# 示例 2：
#
# [图示见题面]
#
# 输入：root = [1,2,3,null,4,null,5], x = 5, y = 4
# 输出：true
#
# 示例 3：
#
# [图示见题面]
#
# 输入：root = [1,2,3,null,4], x = 2, y = 3
# 输出：false
#
# 提示：
#
# - 二叉树的节点数介于 2 到 100 之间。
#
# - 每个节点的值都是唯一的、范围为 1 到 100 的整数。
#
# 【算法思路】
# 堂兄弟节点要求深度相同且父节点不同。利用队列进行层序遍历，队列中同时保存 (当前节点, 父节点) 二元组。
# 按层推进深度 depth，遇到值为 x 或 y 的节点时分别记录其深度与父节点，遍历完成后判断 d1 == d2 && p1 != p2 即可。
# 【图示推演】
# 示例：root = [1, 2, 3, null, 4, null, 5], x = 5, y = 4
#   depth=0: 出队 (1, null) -> 入队 (2, 1), (3, 1)
#   depth=1: 出队 (2, 1), (3, 1) -> 入队 (4, 2), (5, 3)
#   depth=2: 遇到 4 记录 (d2=2, p2=2)，遇到 5 记录 (d1=2, p1=3)
#   判断：d1 == d2 (2 == 2) 且 p1 != p2 (3 != 2) -> 返回 true
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点入队出队各一次。空间复杂度：O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isCousins(self, root: Optional[TreeNode], x: int, y: int) -> bool:
        # 队列保存 (节点, 父节点)，按层进行 BFS
        q = deque([(root, None)])
        depth = 0
        p1 = p2 = None
        d1 = d2 = None
        while q:
            for _ in range(len(q)):
                node, parent = q.popleft()
                # 命中 x 或 y 时记录父节点与当前深度
                if node.val == x:
                    p1, d1 = parent, depth
                elif node.val == y:
                    p2, d2 = parent, depth
                if node.left:
                    q.append((node.left, node))
                if node.right:
                    q.append((node.right, node))
            depth += 1
        # 验证父节点不同且深度相等
        return p1 != p2 and d1 == d2
