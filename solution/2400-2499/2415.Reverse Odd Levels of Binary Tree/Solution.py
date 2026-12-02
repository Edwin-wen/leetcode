# ============================================================================
# 2415. 反转二叉树的奇数层 - 方法一：BFS 层序遍历
# 【算法思路】
# 使用队列 q 对完美二叉树进行层序遍历，用变量 i 记录当前层号（根节点为第 0 层）。
# 当层号 i 为奇数时，使用双指针从两端向中间两两交换该层所有节点的 val 值（无需改动树结构指针）；同时将当前层节点的左右子节点按顺序入队，进入下一层。
# 【图示推演】
# 以 root = [2, 3, 5, 8, 13, 21, 34] 为例：
#   第 0 层 (偶): [2] -> 不反转，子层 [3, 5] 入队
#   第 1 层 (奇): [3, 5] -> 双指针交换节点值变为 [5, 3]，子层 [8, 13, 21, 34] 入队
#   第 2 层 (偶): [8, 13, 21, 34] -> 不反转，结束
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点总数，每个节点入队出队各一次。
# 空间复杂度：O(n)，队列最多存储最底层 (n+1)/2 个节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def reverseOddLevels(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        q = deque([root])
        i = 0
        while q:
            # 当前为奇数层时，直接在队列两端双指针交换节点值
            if i & 1:
                l, r = 0, len(q) - 1
                while l < r:
                    q[l].val, q[r].val = q[r].val, q[l].val
                    l, r = l + 1, r - 1
            # 弹出本层所有节点并将下一层左右子节点入队
            for _ in range(len(q)):
                node = q.popleft()
                if node.left:
                    q.append(node.left)
                    q.append(node.right)
            # 层号递增
            i += 1
        return root
