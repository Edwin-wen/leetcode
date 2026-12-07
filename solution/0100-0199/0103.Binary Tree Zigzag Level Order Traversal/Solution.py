# ============================================================================
# 103. 二叉树的锯齿形层序遍历 - 方法一：BFS + 方向标志反转
#
# 【题目描述】
# 给你二叉树的根节点 root ，返回其节点值的 锯齿形层序遍历 。（即先从左往右，再从右往左进行下一层遍历，以此类推，层与层之间交替进行）。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [3,9,20,null,null,15,7]
# 输出：[[3],[20,9],[15,7]]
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
# - -100 <= Node.val <= 100
#
# 【算法思路】
# 在标准层序遍历的基础上，维护一个布尔/二进制方向标志 left（初始表示从左向右）：
# 1. 队列中始终保持从左到右的节点顺序，每层按先左后右压入下一层孩子节点，保证树结构遍历顺序不乱；
# 2. 本层节点值收集到临时数组 t 后，若当前方向要求从右向左（!left），则将 t 原地反转后再加入答案；
# 3. 每处理完一层，将方向标志 left 取反，使下一层按相反方向输出。
#
# 【图示推演】
# 以 root = [3, 9, 20, null, null, 15, 7] 为例：
# 第 1 层 (left=1)：队列出队 [3]     -> t=[3]     不反转 -> ans=[[3]]
# 第 2 层 (left=0)：队列出队 [9, 20] -> t=[9, 20] 反转   -> ans=[[3], [20, 9]]
# 第 3 层 (left=1)：队列出队 [15, 7] -> t=[15, 7] 不反转 -> ans=[[3], [20, 9], [15, 7]]
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点入队出队各一次，偶数层反转总耗时亦为 O(n)；空间复杂度：O(n)，队列与临时层数组占用空间为 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def zigzagLevelOrder(self, root: Optional[TreeNode]) -> list[list[int]]:
        ans = []
        if root is None:
            return ans
        q = deque([root])
        ans = []
        # left=1 表示从左到右输出，每层交替异或切换
        left = 1
        while q:
            t = []
            for _ in range(len(q)):
                node = q.popleft()
                t.append(node.val)
                # 队列中始终按先左后右存入下一层节点
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            # 方向为从右到左时，利用切片 t[::-1] 逆序存入结果
            ans.append(t if left else t[::-1])
            # 翻转方向标志
            left ^= 1
        return ans
