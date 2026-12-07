# ============================================================================
# 107. 二叉树的层序遍历 II - 方法一：BFS + 结果反转
#
# 【题目描述】
# 给你二叉树的根节点 root ，返回其节点值 自底向上的层序遍历 。 （即按从叶子节点所在层到根节点所在的层，逐层从左向右遍历）
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [3,9,20,null,null,15,7]
# 输出：[[15,7],[9,20],[3]]
#
# 示例 2：
#
# 输入：root = [1]
# 输出：[[1]]
#
# 示例 3：
#
# 输入：root = []
# 输出：[]
#
# 提示：
#
# - 树中节点数目在范围 [0, 2000] 内
#
# - -1000 <= Node.val <= 1000
#
# 【算法思路】
# 题目要求自底向上逐层返回节点值，但每层内部依然是从左向右。
# 1. 首先执行标准的自顶向下广度优先搜索（BFS），逐层将每层节点值列表存入 ans；
# 2. 每轮锁定当前队列大小，依次出队并按先左后右将其非空子节点入队；
# 3. 整棵树遍历结束后，将 ans 整体逆序（或通过双端链表头插），即得自底向上的层序结果。
#
# 【图示推演】
# 以 root = [3, 9, 20, null, null, 15, 7] 为例：
# BFS 按层正向收集：
#   第 1 层 -> [3]
#   第 2 层 -> [9, 20]
#   第 3 层 -> [15, 7]
# 整体反转 ans：[[3], [9, 20], [15, 7]]  ==>  [[15, 7], [9, 20], [3]]
#
# 【复杂度分析】
# 时间复杂度：O(n)，BFS 访问每个节点一次且末尾反转层数组总耗时不超过 O(n)；空间复杂度：O(n)，队列占用 O(n) 空间。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def levelOrderBottom(self, root: Optional[TreeNode]) -> list[list[int]]:
        ans = []
        if root is None:
            return ans
        q = deque([root])
        while q:
            t = []
            # 仅弹出当前层的 len(q) 个节点
            for _ in range(len(q)):
                node = q.popleft()
                t.append(node.val)
                # 将非空左右孩子依次入队用于下一层遍历
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            ans.append(t)
        # 通过切片逆序 ans[::-1] 将结果转为自底向上
        return ans[::-1]
