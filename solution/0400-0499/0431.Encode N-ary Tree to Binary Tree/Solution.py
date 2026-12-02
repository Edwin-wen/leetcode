# ============================================================================
# 431. 将 N 叉树编码为二叉树 - 方法一：左孩子右兄弟表示法
#
# 【算法思路】
# 经典的「左孩子右兄弟（Left-Child Right-Sibling）」双指针映射可以实现 N 叉树与二叉树之间的无损可逆转换。
# 编码（encode）：N 叉树节点 root 对应二叉树节点 node；node.left 指向第一个孩子 encode(children[0])，而其余孩子 children[1..] 依次串在该左孩子的右指针链（right）上。
# 解码（decode）：二叉树节点 data 还原为 N 叉树节点 node；若 data.left 非空，则从 data.left 出发不断沿 right 指针游走，把沿途每个二叉树节点递归 decode 后加入 node.children。
#
# 【图示推演】
# N 叉树:   1          编码为二叉树:    1
#         ╱ | ╲                         ╱
#        3  2  4                       3
#       ╱ ╲                           ╱ ╲
#      5   6                         5   2
#                                     ╲   ╲
#                                      6   4
#
# 【复杂度分析】
# 时间复杂度：O(n)，编码和解码过程中每个节点恰好处理一次。
# 空间复杂度：O(n)，递归栈深度最坏可达 O(n)（例如树极深或单层兄弟极多导致右链很长）。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val: Optional[int] = None, children: Optional[list['Node']] = None):
        self.val = val
        self.children = children
"""

"""
# Definition for a binary tree node.
class TreeNode:
    def __init__(self, x):
        self.val = x
        self.left = None
        self.right = None
"""


class Codec:
    # Encodes an n-ary tree to a binary tree.
    def encode(self, root: "Optional[Node]") -> Optional[TreeNode]:
        if root is None:
            return None
        node = TreeNode(root.val)
        if not root.children:
            return node
        # 左子树存放 N 叉树的第一个孩子
        left = self.encode(root.children[0])
        node.left = left
        # 将剩余兄弟节点依次挂载到左孩子的右链上
        for child in root.children[1:]:
            left.right = self.encode(child)
            left = left.right
        return node

    # Decodes your binary tree to an n-ary tree.
    def decode(self, data: Optional[TreeNode]) -> "Optional[Node]":
        if data is None:
            return None
        node = Node(data.val, [])
        if data.left is None:
            return node
        left = data.left
        # 沿左孩子的 right 指针还原所有同层孩子列表
        while left:
            node.children.append(self.decode(left))
            left = left.right
        return node


# Your Codec object will be instantiated and called as such:
# codec = Codec()
# codec.decode(codec.encode(root))
