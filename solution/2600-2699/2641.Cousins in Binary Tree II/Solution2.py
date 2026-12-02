# ============================================================================
# 2641. 二叉树的堂兄弟节点 II - 方法二：层序遍历（BFS）
# 【算法思路】
# 按层进行 BFS：根节点没有堂兄弟，先将 root.val 置 0 并入队。
# 每轮遍历当前层队列 q 时，先扫描一遍收集下一层所有节点并累加下一层总和 s；再扫描一遍当前层节点，计算每个父节点的左右孩子之和 sub，将其孩子的值更新为 s - sub。
# 【图示推演】
# 以 root = [5, 4, 9, 1, 10, null, 7] 为例：
#   初始: root.val=0, q=[5]
#   第1轮: 下一层 t=[4, 9], s=13 → 节点5的 sub=13 → 4→0, 9→0
#   第2轮: 下一层 t=[1, 10, 7], s=18 → 节点4的 sub=11 → 1→7, 10→7；节点9的 sub=7 → 7→11
# 【复杂度分析】
# 时间复杂度：O(n)，n 为二叉树节点数，每个节点入队出队一次且仅访问常数次。
# 空间复杂度：O(n)，队列最多同时存储二叉树最宽一层的节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def replaceValueInTree(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        # 根节点无堂兄弟，置 0 后入队
        root.val = 0
        q = [root]
        while q:
            t = []
            s = 0
            # 第一遍遍历当前层，收集下一层节点并累加下一层总和 s
            for node in q:
                if node.left:
                    t.append(node.left)
                    s += node.left.val
                if node.right:
                    t.append(node.right)
                    s += node.right.val
            # 第二遍遍历当前层，用下一层总和 s 减去亲兄弟之和 sub 更新子节点
            for node in q:
                sub = (node.left.val if node.left else 0) + (
                    node.right.val if node.right else 0
                )
                if node.left:
                    node.left.val = s - sub
                if node.right:
                    node.right.val = s - sub
            q = t
        return root
