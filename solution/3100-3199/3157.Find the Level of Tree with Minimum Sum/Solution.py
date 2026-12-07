# ============================================================================
# 3157. 找到具有最小和的树的层数 - 方法一：广度优先搜索（层序遍历）
#
# 【算法思路】
# 利用队列对二叉树进行层序遍历（BFS），层号从 1 开始递增。
# 每次遍历当前层的全部节点并累加其节点值之和 t，同时将下一层子节点入队。
# 当当前层和 t 严格小于历史最小和 s 时更新 s 和答案层数 ans（严格小于保证了层和相等时保留较浅层数）。
#
# 【图示推演】
# 以 root = [50, 6, 2, 30, 80, 7] 为例：
#   第 1 层: [50]          -> 和 t = 50 -> 更新 min_s = 50, ans = 1
#   第 2 层: [6, 2]        -> 和 t = 8  -> 更新 min_s = 8,  ans = 2
#   第 3 层: [30, 80, 7]   -> 和 t = 117 -> 117 >= 8，不更新
#   最终返回层号 2。
#
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为二叉树节点总数，每个节点恰好入队出队一次。
# 空间复杂度：O(n)，队列中最多同时存储二叉树最宽一层的节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def minimumLevel(self, root: Optional[TreeNode]) -> int:
        q = deque([root])
        ans = 0
        level, s = 1, inf
        # 队列非空时逐层扩展，统计每一层的节点值之和
        while q:
            t = 0
            # 弹出当前层的所有节点并累加其值到 t
            for _ in range(len(q)):
                node = q.popleft()
                t += node.val
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)
            # 发现更小的层和时更新最小值 s 与对应层号 ans
            if s > t:
                s = t
                ans = level
            level += 1
        return ans
