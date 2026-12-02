# ============================================================================
# 663. 均匀树划分 - 方法一：后序遍历求子树和
#
# 【算法思路】
# 如果删去树中的一条边可以将原树分成节点值之和相等的两部分，设整棵树的节点值总和为 s，那么这两部分的节点和必须各为 s / 2（因此若 s 为奇数，必然无解）。
# 通过一次后序遍历求出以每个节点为根的子树之和，并依次记录在列表 seen 中；由于整棵树的根节点最后才完成递归返回，seen 的最后一个元素恰好就是整棵树的总和 s。
# 关键细节：当 s == 0 时，整棵树总和也等于 s / 2 = 0，但不能在整棵树根上方「砍掉」一条不存在的边，因此必须先弹出 seen 末尾代表整棵树的总和 s，再判断剩余真子树的和中是否存在 s / 2。
#
# 【图示推演】
# 示例：root = [5, 10, 10, null, null, 2, 3]
# 后序收集子树和：10(左) -> 2 -> 3 -> 15(右子树 10+2+3) -> 30(整树 5+10+15)
# seen = [10, 2, 3, 15, 30], 总和 s = 30 (偶数, s/2 = 15)
# 弹出末尾 30 得 seen = [10, 2, 3, 15]，其中包含 15 -> 切断右子树边即可，返回 true
#
# 【复杂度分析】
# - 时间复杂度：O(n)，其中 n 为二叉树节点数，后序遍历与线性查找均耗时 O(n)。
# - 空间复杂度：O(n)，列表 seen 存储 n 个子树和，递归栈深度最坏为 O(n)。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def checkEqualTree(self, root: TreeNode) -> bool:
        def sum(root):
            if root is None:
                return 0
            l, r = sum(root.left), sum(root.right)
            # 后序遍历计算当前子树和并追加到列表 seen 中
            seen.append(l + r + root.val)
            return seen[-1]

        seen = []
        s = sum(root)
        # 总和为奇数时不可能拆成和相等的两棵子树
        if s % 2 == 1:
            return False
        # 弹出整树本身的总和，再检验真子树和中是否包含 s // 2
        seen.pop()
        return s // 2 in seen
