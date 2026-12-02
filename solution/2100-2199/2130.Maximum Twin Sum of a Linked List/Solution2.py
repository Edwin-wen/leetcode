# ============================================================================
# 2130. 链表最大孪生和 - 方法二：快慢指针 + 反转链表 + 双指针
# 【算法思路】
# 为了将空间复杂度优化至 O(1)，使用快慢指针定位链表中点，将链表分为前后两半。
# 原地反转后半段链表，再用双指针同步遍历前半段与反转后的后半段，每步计算对应节点值之和并维护最大值。
# 【图示推演】
# 以 head = [5, 4, 2, 1] 为例：
#   快慢指针分半: 前半段 5 -> 4，后半段 2 -> 1
#   反转后半段: 1 -> 2
#   同步遍历相加: (5 + 1 = 6), (4 + 2 = 6) -> 返回 6
# 【复杂度分析】
# 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为链表的节点数。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def pairSum(self, head: Optional[ListNode]) -> int:
        def reverse(head):
            dummy = ListNode()
            curr = head
            while curr:
                next = curr.next
                curr.next = dummy.next
                dummy.next = curr
                curr = next
            return dummy.next

        slow, fast = head, head.next
        # 快慢指针定位前半段尾节点 slow
        while fast and fast.next:
            slow, fast = slow.next, fast.next.next
        pa = head
        q = slow.next
        slow.next = None
        # 断开前后两半并原地反转后半段链表
        pb = reverse(q)
        ans = 0
        while pa and pb:
            # 双指针同步遍历前后两段，更新最大孪生和
            ans = max(ans, pa.val + pb.val)
            pa = pa.next
            pb = pb.next
        return ans
