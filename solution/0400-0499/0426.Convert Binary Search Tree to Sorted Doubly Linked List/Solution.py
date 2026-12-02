# ============================================================================
# 426. 将二叉搜索树转化为排序的双向链表 - 方法一：中序遍历原地转换
#
# 【算法思路】
# 二叉搜索树的中序遍历结果严格按节点值升序排列，因此按「左子树 -> 当前节点 -> 右子树」的顺序访问即可得到排序序列。
# 遍历过程中维护链表头指针 head 和上一个访问的节点 prev：当 prev 非空时将 prev->right 与 root->left 双向互指；若 prev 为空说明当前是最小值节点，将其记为 head，随后更新 prev = root。
# 整棵树遍历完成后，prev 指向最大值节点，将 prev->right 指向 head、head->left 指向 prev 即完成双向循环链表闭合。
#
# 【图示推演】
# 以 BST root = [4, 2, 5, 1, 3] 为例，中序访问顺序 1 -> 2 -> 3 -> 4 -> 5：
#   访问 1: prev=null -> head = 1, prev = 1
#   访问 2: 1 <-> 2, prev = 2
#   访问 3: 1 <-> 2 <-> 3, prev = 3
#   ... 结束时 prev = 5 -> 连成环: 5.right = 1, 1.left = 5
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点在中序遍历中恰好访问一次。
# 空间复杂度：O(n)，最坏情况树退化为链，递归调用栈深度为 O(n)。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val, left=None, right=None):
        self.val = val
        self.left = left
        self.right = right
"""


class Solution:
    def treeToDoublyList(self, root: 'Optional[Node]') -> 'Optional[Node]':
        def dfs(root):
            if root is None:
                return
            nonlocal prev, head
            # 中序递归访问左子树
            dfs(root.left)
            # 若有前驱 prev 则建立双向链接，否则当前最小节点即 head
            if prev:
                prev.right = root
                root.left = prev
            else:
                head = root
            prev = root
            dfs(root.right)

        if root is None:
            return None
        head = prev = None
        dfs(root)
        # 首尾相连闭合成排序双向循环链表
        prev.right = head
        head.left = prev
        return head
