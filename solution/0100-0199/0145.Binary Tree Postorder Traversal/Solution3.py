# ============================================================================
# 145. 二叉树的后序遍历 - 方法三：Morris 实现后序遍历
#
# 【算法思路】
# 与方法二同理，利用对称性先以 Morris 方式执行「根 -> 右 -> 左」遍历，再将结果逆序即可得「左 -> 右 -> 根」。
# 1. 若 root 无右子树，记录 root->val 后向左子树 root->left 移动；
# 2. 若 root 有右子树，找右子树的最左节点 next（中序后继）：
#    - 若 next->left 为空：记录 root->val，建线索 next->left = root 后进入 root->right；
#    - 若 next->left == root：断线索 next->left = nullptr 后进入 root->left。
#
# 【图示推演】
# 以 root = [1, null, 2, 3] 为例：
# 1) root=1 有右子 2，最左节点 next=3，3.left=null -> 记 1，连 3.left=1，root=2
# 2) root=2 无右子 -> 记 2，root=2.left=3
# 3) root=3 无右子 -> 记 3，沿线索回到 root=3.left=1
# 4) root=1 发现 3.left==1 -> 断线，root=1.left=null，逆序 [1,2,3] 得 [3,2,1]
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点与边被访问常数次。
# 空间复杂度：O(1)，不计返回结果列表，仅使用常数级指针。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def postorderTraversal(self, root: Optional[TreeNode]) -> list[int]:
        ans = []
        while root:
            if root.right is None:
                # 无右子树时记录节点值并移向左孩子或线索
                ans.append(root.val)
                root = root.left
            else:
                # 在右子树中寻找最左节点 next
                next = root.right
                while next.left and next.left != root:
                    next = next.left
                if next.left != root:
                    # 首次访问时记录当前值，建立回溯线索并进入右子树
                    ans.append(root.val)
                    next.left = root
                    root = root.right
                else:
                    next.left = None
                    root = root.left
        # 将「根-右-左」序列逆序返回
        return ans[::-1]
