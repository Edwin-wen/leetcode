# ============================================================================
# 1171. 从链表中删去总和值为零的连续节点 - 方法一：前缀和 + 哈希表
#
# 【算法思路】
# 引入哑节点 dummy 指向 head（这样可以从头部开始消去零和段），如果两处前缀和相同，则中间夹着的连续节点和必为 0。
# 第一遍遍历链表，用哈希表 last 记录每个前缀和 s 最后一次出现的节点指针（后出现覆盖先出现）。
# 第二遍从 dummy 出发再次累加前缀和 s，直接将 cur.next 指向 last[s].next，一次性跳过中间和为 0 的所有连续节点。
#
# 【图示推演】
# head = [1, 2, -3, 3, 1]，加上 dummy(0) 后序列为 [0, 1, 2, -3, 3, 1]
# 第一遍扫描前缀和: 0@dummy, 1@node1, 3@node2, 0@node(-3), 3@node3, 4@node1
#   last = {0: node(-3), 1: node1, 3: node3, 4: node1}
# 第二遍扫描:
#   cur=dummy, s=0 -> dummy.next = last[0].next = node3 (跳过 1,2,-3)
#   cur=node3, s=3 -> node3.next = last[3].next = node1
#   cur=node1, s=4 -> node1.next = null -> 结果 [3, 1]
#
# 【复杂度分析】
# 时间复杂度 O(n)，链表仅需两次线性遍历；空间复杂度 O(n)，哈希表存储最多 n+1 个前缀和。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def removeZeroSumSublists(self, head: Optional[ListNode]) -> Optional[ListNode]:
        # 使用哑节点将前缀和 0 绑定到链表头部之前
        dummy = ListNode(next=head)
        last = {}
        s, cur = 0, dummy
        # 首次遍历维护每个前缀和对应的最右侧节点
        while cur:
            s += cur.val
            last[s] = cur
            cur = cur.next
        s, cur = 0, dummy
        # 二次遍历利用相同前缀和的最后节点直接跳过零和区间
        while cur:
            s += cur.val
            cur.next = last[s].next
            cur = cur.next
        return dummy.next
