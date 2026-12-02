# ============================================================================
# 2. 两数相加 - 方法一：模拟
#
# 【算法思路】
# 链表按逆序存放各位数字（表头为最低位），正好与小学竖式加法从低位到高位的计算顺序一致。
# 使用哑节点 dummy 简化结果链表的头插处理，并维护进位变量 carry。只要 l1、l2 尚未走完或仍有进位 carry，就取出两链当前位（为空则按 0 处理）与 carry 相加。
# 和的个位 s % 10 写入新节点并挂到结果链表尾部，新进位 s / 10 传给下一位，直至两条链表与进位均处理完毕。
#
# 【图示推演】
# 示例：l1 = [2 -> 4 -> 3], l2 = [5 -> 6 -> 4] (表示 342 + 465)
# step 1: 2 + 5 + 0 = 7  -> 节点 7, carry = 0
# step 2: 4 + 6 + 0 = 10 -> 节点 0, carry = 1
# step 3: 3 + 4 + 1 = 8  -> 节点 8, carry = 0
# 结果：dummy -> 7 -> 0 -> 8 (即 807)
#
# 【复杂度分析】
# - 时间复杂度：O(max(m, n))，m 和 n 分别为两链表的长度，需遍历至多 max(m, n) + 1 步。
# - 空间复杂度：O(1)，除返回值链表外仅使用常数级额外变量。
# ============================================================================

# Definition for singly-linked list.
# class ListNode:
#     def __init__(self, val=0, next=None):
#         self.val = val
#         self.next = next
class Solution:
    def addTwoNumbers(
        self, l1: Optional[ListNode], l2: Optional[ListNode]
    ) -> Optional[ListNode]:
        # 哑节点 dummy 统一结果链表构造
        dummy = ListNode()
        carry, curr = 0, dummy
        # 循环判断涵盖 l1、l2 和 carry，避免遗漏末尾进位
        while l1 or l2 or carry:
            s = (l1.val if l1 else 0) + (l2.val if l2 else 0) + carry
            # divmod 同时算出新进位 carry 与当前位 val
            carry, val = divmod(s, 10)
            # 新建节点接在结果链表末尾并推进指针
            curr.next = ListNode(val)
            curr = curr.next
            l1 = l1.next if l1 else None
            l2 = l2.next if l2 else None
        return dummy.next
