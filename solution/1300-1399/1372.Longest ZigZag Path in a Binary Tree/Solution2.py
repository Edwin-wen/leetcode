# ============================================================================
# 1372. 二叉树中的最长交错路径 - 方法二：显式栈
# 【算法思路】
# 节点数可达 5*10^4，链状树可能导致递归爆栈；由于 (l, r) 仅自顶向下传递，可用显式栈模拟前序遍历。
# 栈中保存三元组 (node, l, r)：弹出后用 max(l, r) 更新答案，再分别将 (node.right, 0, l + 1) 与 (node.left, r + 1, 0) 压栈。
# 【图示推演】
# 初始栈: [(root, 0, 0)]
# 弹出 (root,0,0) -> ans=0 -> 压入 (right,0,1), (left,1,0)
# 持续弹出并按交替方向更新 (l, r)，直至栈空
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为节点数。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def longestZigZag(self, root: TreeNode) -> int:
        ans = 0
        stk = [(root, 0, 0)]
        while stk:
            node, l, r = stk.pop()
            if node is None:
                continue
            # 弹出后更新全局最长交错路径
            ans = max(ans, l, r)
            # 右子节点入栈：(0, l + 1)
            stk.append((node.right, 0, l + 1))
            # 左子节点入栈：(r + 1, 0)
            stk.append((node.left, r + 1, 0))
        return ans
