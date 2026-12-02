# ============================================================================
# 199. 二叉树的右视图 - 方法一：BFS（右先左后层序遍历）
#
# 【算法思路】
# 站在二叉树右侧所能看到的节点，即每一层最右侧的节点。
# 使用 BFS 层序遍历：在扩展每一层节点时，刻意先将右子节点入队、再将左子节点入队。这样每一层的节点在队列中恰好是「从右到左」排列的。
# 因此每层开始前，队头元素就是当前层最右侧的节点，直接将其值加入答案，随后一次性弹出本层全部节点并将它们的孩子按「先右后左」入队。
#
# 【图示推演】
# 示例：root = [1, 2, 3, null, 5, null, 4]
# 层 0 队列：[1]       -> 队头 1 加入 ans=[1] -> 先入右 3 再入左 2
# 层 1 队列：[3, 2]    -> 队头 3 加入 ans=[1, 3] -> 3 入右 4；2 入右 5
# 层 2 队列：[4, 5]    -> 队头 4 加入 ans=[1, 3, 4] -> 无子节点，结束
#
# 【复杂度分析】
# - 时间复杂度：O(n)，每个节点入队出队各一次（n 为树节点总数）。
# - 空间复杂度：O(n)，队列最多存储一层的节点数，最坏为 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def rightSideView(self, root: Optional[TreeNode]) -> list[int]:
        ans = []
        if root is None:
            return ans
        q = deque([root])
        while q:
            # 队头元素即为本层最右侧节点，直接收入答案
            ans.append(q[0].val)
            # 按当前层节点总数弹出本层所有节点
            for _ in range(len(q)):
                node = q.popleft()
                # 先让右孩子入队、再让左孩子入队，确保下层队头仍是最右节点
                if node.right:
                    q.append(node.right)
                if node.left:
                    q.append(node.left)
        return ans
