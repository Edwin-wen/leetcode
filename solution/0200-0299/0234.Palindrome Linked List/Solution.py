# ============================================================================
# 234. 回文链表 - 方法一：快慢指针
#
# 【算法思路】
# 为在 O(1) 额外空间内判断单链表是否为回文，不能将节点值拷贝到数组中，而是直接在链表上比较前半段与反转后的后半段。
# 使用快慢指针定位中点：初始化 slow = head、fast = head.next，循环令 slow 走一步、fast 走两步，结束时 slow 停在前半段的最后一个节点（奇数长度时为正中节点，偶数长度时为左中点）。随后原地反转 slow.next 开始的后半段链表，最后双指针从 head 与反转后的尾节点 pre 出发同步对比即可。
#
# 【图示推演】
# 以 [1 -> 2 -> 3 -> 2 -> 1] 为例：
#   找中点: 初始 slow=1, fast=2 -> 一步后 slow=2, fast=2 -> 再一步 slow=3, fast=null
#   后半段起点 cur = slow.next = [2 -> 1]，原地反转为 pre = [1 -> 2 -> null]
#   双指针对比: pre=1 == head=1 -> pre=2 == head=2 -> pre 为空停止 => true。
#
# 【复杂度分析】
# 时间复杂度：O(n)，找中点、反转后半段以及逐节点比较均为线性扫描。
# 空间复杂度：O(1)，仅使用常数个链表指针。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def isPalindrome(self, head: Optional[ListNode]) -> bool:
        # fast 初值为 head.next，使 slow 恰好落在前半段的末尾节点
        slow, fast = head, head.next
        while fast and fast.next:
            slow, fast = slow.next, fast.next.next
        pre, cur = None, slow.next
        # 原地反转 slow.next 往后的右半部分链表
        while cur:
            t = cur.next
            cur.next = pre
            pre, cur = cur, t
        # 同时遍历 head 与反转后的尾部 pre，只要值不等就返回 False
        while pre:
            if pre.val != head.val:
                return False
            pre, head = pre.next, head.next
        return True
