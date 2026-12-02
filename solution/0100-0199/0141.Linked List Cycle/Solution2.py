# ============================================================================
# 141. 环形链表 - 方法二：快慢指针（Floyd 判圈算法）
#
# 【算法思路】
# 初始化慢指针 slow 和快指针 fast 均指向头节点 head。
# 每次迭代 slow 前进 1 步、fast 前进 2 步。若链表无环，fast 会率先到达链表末尾；
# 若链表有环，两者进入环后 fast 相对 slow 每次净追近 1 步，因此必然在环内某处相遇。
#
# 【图示推演】
# 以 head = [3, 2, 0, -4], pos = 1 (即 -4 -> 2) 为例：
# 初始:  slow=3, fast=3
# 第1步: slow=2, fast=0
# 第2步: slow=0, fast=2   (fast 从 -4 跳回环入口 2)
# 第3步: slow=-4, fast=-4 (slow == fast，两指针相遇，返回 true)
#
# 【复杂度分析】
# 时间复杂度：O(n)，无环时最多走 n/2 步；有环时进入环后至多再走环长步必相遇。
# 空间复杂度：O(1)，仅使用两个指针变量。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, x):
#         self.val = x
#         self.next = None


class Solution:
    def hasCycle(self, head: ListNode) -> bool:
        # 慢指针 slow 与快指针 fast 同从 head 出发
        slow = fast = head
        # 确保 fast.next 存在以便安全执行 fast.next.next
        while fast and fast.next:
            slow, fast = slow.next, fast.next.next
            # 快慢指针指向同一节点时即存在环
            if slow == fast:
                return True
        return False
