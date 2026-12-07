# ============================================================================
# 513. 找树左下角的值 - 方法一：广度优先搜索（BFS）
#
# 【题目描述】
# 给定一个二叉树的 根节点 root。
#
# 请找出该二叉树的 最底层 最左边 节点的值。
#
# 示例 1:
#
# [图示见题面]
#
# 输入：root = [2,1,3]
# 输出：1
# 解释：最后一行是 [1, 3]，因此最左边的值是 1。
#
# 示例 2:
#
# [图示见题面]
#
# 输入：[1,2,3,4,null,5,6,null,null,7]
# 输出：7
# 解释：最后一层只有节点 7。
#
# 提示:
#
# - 二叉树的节点个数的范围是 [1, 10^4]
#
# - -2^31 <= Node.val <= 2^31 - 1
#
# 【算法思路】
# 按层从左到右进行 BFS 层序遍历，每进入新的一层时，队首节点恰好就是当前层的最左侧节点。
# 因此在每层循环开始前用队首节点值覆盖 ans，当整棵树层序遍历结束时，ans 记录的就是最底层最左节点的值。
#
# 【图示推演】
# 以 root = [1, 2, 3, 4, null, 5, 6, null, null, 7] 为例：
# 第 1 层：[1] -> ans = 1
# 第 2 层：[2, 3] -> ans = 2
# 第 3 层：[4, 5, 6] -> ans = 4
# 第 4 层：[7] -> ans = 7 -> 队列空，返回 7
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findBottomLeftValue(self, root: Optional[TreeNode]) -> int:
        q = deque([root])
        ans = 0
        while q:
            # 记录当前层的最左侧节点值
            ans = q[0].val
            # 逐个弹出本层节点并按先左后右入队子节点
            for _ in range(len(q)):
                node = q.popleft()
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
        # 最后一层结束后 ans 即最底层最左节点值
        return ans
