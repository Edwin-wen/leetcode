# ============================================================================
# 430. 扁平化多级双向链表 - 方法一：先序递归扁平化
#
# 【算法思路】
# 多级链表的展开顺序要求遇到含 child 的节点时先插入其整条子链、再继续原来的 next 节点，这等价于将 child 视作左子树、next 视作右子树的二叉树先序遍历。
# 通过递归函数返回展开后链表的尾节点（preorder(pre, cur) 或 flattenGetTail(head)）：先保存原 next 指针避免递归覆盖，再递归展开 child 子链并接在当前节点与原 next 之间，同时务必将 cur.child 置空。
# 使用哑节点时，展开结束后需将真正头节点的 prev 指针重设为 null。
#
# 【图示推演】
# 局部拼接示意（cur 有 child 子链 childHead..childTail，原后继为 next）：
#   扁平化前:  ... <-> cur <-> next <-> ...
#                       |
#                     childHead <-> ... <-> childTail
#   扁平化后:  ... <-> cur <-> childHead <-> ... <-> childTail <-> next <-> ...
#                     (cur.child = null)
#
# 【复杂度分析】
# 时间复杂度：O(n)，每个节点仅被访问和调整指针常数次。
# 空间复杂度：O(n)，递归栈深度最坏可达链表节点数 n（或嵌套层数）。
# ============================================================================

"""
# Definition for a Node.
class Node:
    def __init__(self, val, prev, next, child):
        self.val = val
        self.prev = prev
        self.next = next
        self.child = child
"""


class Solution:
    def flatten(self, head: 'Node') -> 'Node':
        def preorder(pre, cur):
            if cur is None:
                return pre
            # 将当前节点 cur 接到前驱节点 pre 之后
            cur.prev = pre
            pre.next = cur

            # 先缓存 cur.next，优先扁平化 child 分支并置空 child
            t = cur.next
            tail = preorder(cur, cur.child)
            cur.child = None
            # 以子链尾节点 tail 作为新的前驱，继续展平原本的 next 分支
            return preorder(tail, t)

        if head is None:
            return None
        dummy = Node(0, None, head, None)
        preorder(dummy, head)
        dummy.next.prev = None
        return dummy.next
