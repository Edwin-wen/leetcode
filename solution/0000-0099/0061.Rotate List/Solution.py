# ============================================================================
# 61. 旋转链表 - 方法一：快慢指针 + 链表拼接
#
# 【题目描述】
# 给你一个链表的头节点 head ，旋转链表，将链表每个节点向右移动 k 个位置。
#
# 示例 1：
#
# [图示见题面]
#
# 输入：head = [1,2,3,4,5], k = 2
# 输出：[4,5,1,2,3]
#
# 示例 2：
#
# [图示见题面]
#
# 输入：head = [0,1,2], k = 4
# 输出：[2,0,1]
#
# 提示：
#
# - 链表中节点的数目在范围 [0, 500] 内
#
# - -100 <= Node.val <= 100
#
# - 0 <= k <= 2 * 10^9
#
# 【算法思路】
# 链表长度为 n 时，向右旋转 k 个位置等价于旋转 k % n 个位置。
# 当节点数小于 2 或 k % n == 0 时链表结构不变；否则需要把倒数第 k 个节点作为新头节点。
# 先遍历统计总长度 n，再让快指针先走 k 步，随后快慢指针同步前进直到快指针到达尾节点。
# 此时慢指针恰好位于新头节点的前驱，断开 slow->next 并把尾节点连向原头节点即可。
#
# 【图示推演】
# 以 head = [1, 2, 3, 4, 5], k = 2 为例（n = 5, k % n = 2）：
# 1. 快指针先走 2 步：slow -> 1, fast -> 3
# 2. 同步走到尾节点：slow -> 3, fast -> 5
# 3. 记录 ans = 4，断开 3 -> None，连接 5 -> 1
# 4. 结果链表：4 -> 5 -> 1 -> 2 -> 3 -> None
#
# 【复杂度分析】
# 时间复杂度：O(n)，最多遍历链表两次；空间复杂度：O(1)，仅使用常数个指针变量。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def rotateRight(self, head: Optional[ListNode], k: int) -> Optional[ListNode]:
        # 链表长度小于 2 时旋转不改变结构，直接返回
        if head is None or head.next is None:
            return head
        cur, n = head, 0
        # 第一遍扫描统计节点总数 n
        while cur:
            n += 1
            cur = cur.next
        # 对 n 取模得到有效右移步数，为 0 则直接返回
        k %= n
        if k == 0:
            return head
        fast = slow = head
        # 快指针先走 k 步，确立倒数第 k 个节点的距离差
        for _ in range(k):
            fast = fast.next
        # 同步前移至 fast 到达尾部，此时 slow 指向新尾节点
        while fast.next:
            fast, slow = fast.next, slow.next

        # 切分出新头 ans，置空新尾并把原尾节点接回 head
        ans = slow.next
        slow.next = None
        fast.next = head
        return ans
