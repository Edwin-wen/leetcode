# ============================================================================
# 623. 在二叉树中增加一行 - 方法二：BFS
#
# 【算法思路】
# 同样先特判 depth == 1 创建新根节点。
# 当 depth > 1 时，使用队列按层进行广度优先遍历，记录当前层数 i；当推进至第 depth - 1 层时，对该层每个节点将其原左、右子树分别挂到新建的 val 节点之下，再更新该节点的左右指针。
#
# 【图示推演】
# root = [4, 2, null, 3, 1], val = 1, depth = 3
#   第 1 层入队: [4]
#   第 2 层出队 4, 入队: [2]
#   第 2 层 == depth - 1: 为节点 2 创建新左(1)->left=3 与新右(1)->right=null
#   (注: 节点 2 原右空也会生成值为 1 的右子节点)
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)（队列最多容纳一层的节点数），其中 n 为二叉树节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def addOneRow(
        self, root: Optional[TreeNode], val: int, depth: int
    ) -> Optional[TreeNode]:
        # depth == 1 时新建根节点包裹原树
        if depth == 1:
            return TreeNode(val, root)
        q = deque([root])
        i = 0
        while q:
            i += 1
            # 遍历当前层的全部节点并将子节点入队
            for _ in range(len(q)):
                node = q.popleft()
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
                # 到达目标父层 depth - 1 时插入值为 val 的左右子节点
                if i == depth - 1:
                    node.left = TreeNode(val, node.left, None)
                    node.right = TreeNode(val, None, node.right)
        return root
