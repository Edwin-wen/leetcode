# ============================================================================
# 1609. 奇偶树 - 方法一：BFS
# 【算法思路】
# 奇偶树要求偶数层（0, 2, ...）节点全为奇数且从左到右严格递增，奇数层（1, 3, ...）节点全为偶数且从左到右严格递减。
# 使用队列进行层序遍历（BFS），维护当前层奇偶标志 even 与前驱节点值 prev（偶数层初始化为 0，奇数层初始化为极大值）；逐个出队校验奇偶性与单调性，不满足立即返回 false，每层结束后翻转 even。
# 【图示推演】
# 以 root = [1, 10, 4, 3, null, 7, 9] 为例：
# 第 0 层（偶层，奇且递增）：prev = 0 -> 1（奇，1 > 0）OK
# 第 1 层（奇层，偶且递减）：prev = INF -> 10（偶，< INF）-> 4（偶，< 10）OK
# 第 2 层（偶层，奇且递增）：prev = 0 -> 3 -> 7 -> 9（均为奇且严格递增）OK -> 返回 true
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点恰好入队和出队一次。
# 空间复杂度：O(n)，队列中最多同时存储二叉树最宽一层的节点。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def isEvenOddTree(self, root: Optional[TreeNode]) -> bool:
        even = 1
        q = deque([root])
        while q:
            # 偶数层前驱初始化为 0，奇数层初始化为正无穷
            prev = 0 if even else inf
            for _ in range(len(q)):
                root = q.popleft()
                # 偶数层须为奇数且严格递增
                if even and (root.val % 2 == 0 or prev >= root.val):
                    return False
                # 奇数层须为偶数且严格递减
                if not even and (root.val % 2 == 1 or prev <= root.val):
                    return False
                prev = root.val
                if root.left:
                    q.append(root.left)
                if root.right:
                    q.append(root.right)
            # 当前层校验通过，翻转奇偶标志
            even ^= 1
        return True
