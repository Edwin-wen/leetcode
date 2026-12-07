# ============================================================================
# 117. 填充每个节点的下一个右侧节点指针 II - 方法二：利用 next 链表指针（O(1) 空间）
#
# 【题目描述】
# 给定一个二叉树：
#
# struct Node {
# int val;
# Node *left;
# Node *right;
# Node *next;
# }
#
# 填充它的每个 next 指针，让这个指针指向其下一个右侧节点。如果找不到下一个右侧节点，则将 next 指针设置为 NULL 。
#
# 初始状态下，所有 next 指针都被设置为 NULL 。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：root = [1,2,3,4,5,null,7]
# 输出：[1,#,2,3,#,4,5,7,#]
# 解释：给定二叉树如图 A 所示，你的函数应该填充它的每个 next 指针，以指向其下一个右侧节点，如图 B 所示。序列化输出按层序遍历顺序（由 next 指针连接），'#' 表示每层的末尾。
#
# 示例 2：
#
# 输入：root = []
# 输出：[]
#
# 提示：
#
# - 树中的节点数在范围 [0, 6000] 内
#
# - -100 <= Node.val <= 100
#
# 进阶：
#
# - 你只能使用常量级额外空间。
#
# - 使用递归解题也符合要求，本题中递归程序的隐式栈空间不计入额外空间复杂度。
#
# 【算法思路】
# 当正在遍历第 k 层的 node 链表时，第 k 层的 next 指针已经全部串联完成。
# 因此可以直接沿当前层的 next 链顺次向右走，把第 k + 1 层的非空子节点串成新链表，从而彻底省去队列：
# 1. 每层开始时重置下一层链表头 next = null 和下一层尾指针 prev = null；
# 2. 依次对当前节点 node 的左、右非空孩子调用 modify(curr)：若 next 为空则记录为下一层起点，若 prev 非空则连接 prev.next = curr，并更新 prev = curr；
# 3. 当前层通过 node = node.next 走完后，令 node = next 进入下一层继续。
#
# 【图示推演】
# 遍历第 2 层 (node = 2 -> 3)：
#   访问 2.left(4)：next=4, prev=4
#   访问 2.right(5)：4.next=5, prev=5
#   走到 3 (node=2.next)：3.left 为空跳过，访问 3.right(7)：5.next=7, prev=7
#   第 2 层结束，node 跳至 next(=4) 处理第 3 层。
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅被遍历和串联一次；空间复杂度：O(1)，仅使用固定个数的指针变量。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val: int = 0, left: 'Node' = None, right: 'Node' = None, next: 'Node' = None):
        self.val = val
        self.left = left
        self.right = right
        self.next = next
"""


class Solution:
    def connect(self, root: 'Node') -> 'Node':
        def modify(curr):
            nonlocal prev, next
            if curr is None:
                return
            # 若 next 仍为 None，则当前子节点即为下一层的首个节点
            next = next or curr
            if prev:
                # 串联下一层前驱节点的 next 指针
                prev.next = curr
            prev = curr

        node = root
        while node:
            prev = next = None
            while node:
                modify(node.left)
                modify(node.right)
                # 顺着本层 next 链向右遍历，逐个接通下一层节点
                node = node.next
            # 下沉到下一层的首个节点继续处理
            node = next
        return root
