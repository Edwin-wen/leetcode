# ============================================================================
# 206. 反转链表 - 方法二：递归反转
#
# 【题目描述】
# 给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：head = [1,2,3,4,5]
# 输出：[5,4,3,2,1]
#
# 示例 2：
#
# [图示见题面]
#
# 输入：head = [1,2]
# 输出：[2,1]
#
# 示例 3：
#
# 输入：head = []
# 输出：[]
#
# 提示：
#
# - 链表中节点的数目范围是 [0, 5000]
#
# - -5000
#
# 进阶：链表可以选用迭代或递归方式完成反转。你能否用两种方法解决这道题？
#
# 【算法思路】
# 递归终止条件为链表为空或仅有一个节点（head == null || head.next == null），此时直接返回 head 作为新头节点。
# 先递归反转 head.next 开始的子链表，得到新的链表头 ans；此时原 head.next 已成为反转后子链表的尾节点。
# 令 head.next.next = head 将 head 接到新尾之后，并断开 head.next = null 防止产生环。
#
# 【图示推演】
# 例：1 -> 2 -> 3 -> null
#   递归至最深层：3 无后继，返回 ans = 3
#   回溯到 2：2.next(3).next = 2, 2.next = null  => 3 -> 2 -> null
#   回溯到 1：1.next(2).next = 1, 1.next = null  => 3 -> 2 -> 1 -> null
#   返回 ans = 3
#
# 【复杂度分析】
# 时间复杂度：O(n)，递归深度为链表长度 n。
# 空间复杂度：O(n)，递归调用栈占用 O(n) 空间。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def reverseList(self, head: ListNode) -> ListNode:
        # 递归基：空节点或尾节点本身即为反转后头节点
        if head is None or head.next is None:
            return head
        # 后序回溯：先翻转后继，再令 head.next.next 指回 head 并断开旧边
        ans = self.reverseList(head.next)
        head.next.next = head
        head.next = None
        return ans
