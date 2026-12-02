# ============================================================================
# 2074. 反转偶数长度组的节点 - 方法一：模拟 + 链表局部反转
# 【算法思路】
# 先遍历一遍链表统计总结点数 n，随后使用哑结点 dummy 和前驱指针 prev 按自然数序列 l = 1, 2, 3, ... 依次处理完整组。
# 当 (1 + l) * l / 2 <= n 时当前组长度为 l，若 l 为偶数则调用 reverse(prev.next, l) 原地反转该组并接回后续节点；
# 然后 prev 向后移动 l 步指向下一组的前驱。最后计算剩余不足一组的节点数 left = n - l*(l-1)/2，若 left 为正偶数则再反转最后一组。
# 【图示推演】
# 示例: head = [5, 2, 6, 3, 9, 1, 7, 3, 8, 4], n = 10
# l=1 (奇): [5] 保持不变 -> prev 移至 5
# l=2 (偶): [2, 6] 反转为 [6, 2] -> 链表 [5, 6, 2, ...], prev 移至 2
# l=3 (奇): [3, 9, 1] 保持不变 -> prev 移至 1
# l=4 (偶): [7, 3, 8, 4] 反转为 [4, 8, 3, 7] -> 最终 [5, 6, 2, 3, 9, 1, 4, 8, 3, 7]
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为链表节点数，每个节点至多被访问常数次。
# 空间复杂度：O(1)，仅使用常数额外指针变量。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def reverseEvenLengthGroups(self, head: Optional[ListNode]) -> Optional[ListNode]:
        def reverse(head, l):
            prev, cur, tail = None, head, head
            i = 0
            # 原地反转前 l 个节点，并将原头节点 tail.next 指向第 l+1 个节点
            while cur and i < l:
                t = cur.next
                cur.next = prev
                prev = cur
                cur = t
                i += 1
            tail.next = cur
            return prev

        n = 0
        t = head
        # 遍历链表统计总结点数 n
        while t:
            t = t.next
            n += 1
        dummy = ListNode(0, head)
        prev = dummy
        l = 1
        # 按组长度 1, 2, 3... 处理完整组，偶数长度组执行局部反转
        while (1 + l) * l // 2 <= n and prev:
            if l % 2 == 0:
                prev.next = reverse(prev.next, l)
            i = 0
            while i < l and prev:
                prev = prev.next
                i += 1
            l += 1
        # 处理末尾不足一组的剩余节点，若其长度为偶数则反转
        left = n - l * (l - 1) // 2
        if left > 0 and left % 2 == 0:
            prev.next = reverse(prev.next, left)
        return dummy.next
