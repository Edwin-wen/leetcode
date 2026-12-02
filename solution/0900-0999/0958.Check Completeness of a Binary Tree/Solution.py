# ============================================================================
# 958. 二叉树的完全性检验 - 方法一：层序遍历（BFS）
# 【算法思路】
# 完全二叉树按层序遍历（包含空子节点）展开时，所有非空节点必然连续出现在前半段，一旦遇到第一个空节点，队列中剩余的所有元素都必须是空节点。
# 使用队列进行 BFS，不断弹出非空节点并将其左右孩子（无论是否为空）入队；当队首首次出现空节点时停止扩展，随后检查队列中剩余元素是否全为空。
# 【图示推演】
# 例：root = [1, 2, 3, 4, 5, null, 7]
# 层序出队：1 -> 2 -> 3 -> 4 -> 5 -> null（首次遇到空节点，停止扩展）
# 此时队列剩余：[7, null, null, null, null]，包含非空节点 7
# 因此不是完全二叉树，返回 false。
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点及其空孩子最多入队出队一次。空间复杂度：O(n)，为队列空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isCompleteTree(self, root: TreeNode) -> bool:
        q = deque([root])
        while q:
            node = q.popleft()
            # 首次弹出 None 时停止层序扩展
            if node is None:
                break
            # 将左右子节点（含 None）依次入队
            q.append(node.left)
            q.append(node.right)
        # 检验队列中剩余元素是否全为 None
        return all(node is None for node in q)
