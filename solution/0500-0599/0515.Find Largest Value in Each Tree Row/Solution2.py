# ============================================================================
# 515. 在每个树行中找最大值 - 方法二：深度优先搜索（DFS）
#
# 【题目描述】
# 给定一棵二叉树的根节点 root ，请找出该二叉树中每一层的最大值。
#
# 示例1：
#
# [图示见题面]
#
# 输入: root = [1,3,2,5,3,null,9]
# 输出: [1,3,9]
#
# 示例2：
#
# 输入: root = [1,2,3]
# 输出: [1,3]
#
# 提示：
#
# - 二叉树的节点个数的范围是 [0,10^4]
#
# - -2^31 <= Node.val <= 2^31 - 1
#
# 【算法思路】
# 前序遍历二叉树并传递当前深度 curr（根为 0）。
# 当首次抵达某一深度时必有 curr == ans.size()，此时直接向 ans 末尾追加当前节点值作为该层初始最大值；否则用当前节点值与 ans[curr] 取较大值更新即可。
#
# 【图示推演】
# 以 root = [1, 3, 2, 5, 3, null, 9] 为例：
# 1(depth 0): ans.len==0 -> push 1 -> [1]
# 3(depth 1): push 3 -> [1,3]; 5(depth 2): push 5 -> [1,3,5]
# 3(depth 2): max(5,3)=5; 2(depth 1): max(3,2)=3; 9(depth 2): max(5,9)=9 -> [1,3,9]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(h)（递归栈空间，最坏 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def largestValues(self, root: Optional[TreeNode]) -> list[int]:
        def dfs(root, curr):
            if root is None:
                return
            # 首次抵达该深度时直接追加，否则更新对应层最大值
            if curr == len(ans):
                ans.append(root.val)
            else:
                ans[curr] = max(ans[curr], root.val)
            # 向左右子树递归搜索，深度递增 1
            dfs(root.left, curr + 1)
            dfs(root.right, curr + 1)

        ans = []
        # 从深度 0 开始执行前序 DFS
        dfs(root, 0)
        return ans
