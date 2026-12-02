# ============================================================================
# 501. 二叉搜索树中的众数 - 方法一：递归中序遍历
#
# 【算法思路】
# 利用 BST 中序遍历结果为非降序序列的性质，所有相等的节点值在中序访问时必定连续出现。
# 递归中序过程中维护前驱值 prev、当前值连续出现次数 cnt 与历史最大频次 mx：若 cnt > mx 则清空并重建答案列表；若 cnt == mx 则将当前值追加进答案。
#
# 【图示推演】
# 以 BST [1, null, 2, 2] 为例，中序访问序列：1 -> 2 -> 2
# 访问 1：cnt=1 > mx(0) -> mx=1, ans=[1], prev=1
# 访问 2：2!=1 -> cnt=1 == mx(1) -> ans=[1,2], prev=2
# 访问 2：2==2 -> cnt=2 > mx(1) -> mx=2, ans=[2] -> 最终返回 [2]
#
# 【复杂度分析】
# 时间复杂度 O(n)，空间复杂度 O(n)（递归调用栈深度，最坏退化为链时 O(n)）。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def findMode(self, root: TreeNode) -> list[int]:
        def dfs(root):
            if root is None:
                return
            nonlocal mx, prev, ans, cnt
            dfs(root.left)
            # 判断当前节点值是否延续前驱相同值并更新连续次数
            cnt = cnt + 1 if prev == root.val else 1
            # 超过最大次数时重置答案列表并更新 mx
            if cnt > mx:
                ans = [root.val]
                mx = cnt
            # 达到最大次数时追加当前值到结果中
            elif cnt == mx:
                ans.append(root.val)
            prev = root.val
            dfs(root.right)

        prev = None
        mx = cnt = 0
        ans = []
        dfs(root)
        return ans
