# ============================================================================
# 538. 把二叉搜索树转换为累加树 - 方法二：Morris 反中序遍历
#
# 【算法思路】
# 为了省去递归或显式栈的 O(n) 空间开销，利用 Morris 遍历思想：借用右子树最左节点的空左指针作为回溯线索。
# 每次位于节点 root 时：若右子树为空，直接累加 s += root->val 写回并向左子树移动；
# 若右子树非空，找到右子树的最左节点 next（即反中序前驱）：若 next->left 为空，则建立线索 next->left = root 并先向右深入；若 next->left == root，说明右子树已遍历归来，累加写回当前节点并拆除线索，随后转向左子树。
#
# 【图示推演】
# 示例：root = [1, 0, 2]
# root=1 右子树非空，next=2: next.left==null -> 穿线 2.left=1，root 移至 2
# root=2 右子树为空: s=2, 2.val=2 -> 沿线索移回 root=1
# root=1 再次找到 next=2 发现 2.left==1 -> s=3, 1.val=3, 拆线 2.left=null, 移至 0 -> s=3, 0.val=3
#
# 【复杂度分析】
# - 时间复杂度：O(n)，整棵树的每条边至多被遍历两次（寻找线索与拆除线索）。
# - 空间复杂度：O(1)，仅使用常数个指针与累加器变量，无栈开销。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def convertBST(self, root: TreeNode) -> TreeNode:
        s = 0
        node = root
        while root:
            # 若当前节点无右子树，直接累加写回并走向左孩子
            if root.right is None:
                s += root.val
                root.val = s
                root = root.left
            else:
                next = root.right
                # 寻找右子树中的最左节点 next
                while next.left and next.left != root:
                    next = next.left
                # 若尚未穿线则连向 root 并右移；若已穿线则累加更新、拆线并左移
                if next.left is None:
                    next.left = root
                    root = root.right
                else:
                    s += root.val
                    root.val = s
                    next.left = None
                    root = root.left
        return node
