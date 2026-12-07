# ============================================================================
# 445. 两数相加 II - 方法二：栈 + 头插法
#
# 【题目描述】
# 给你两个 非空 链表来代表两个非负整数。数字最高位位于链表开始位置。它们的每个节点只存储一位数字。将这两数相加会返回一个新的链表。
#
# 你可以假设除了数字 0 之外，这两个数字都不会以零开头。
#
# 示例1：
#
# [图示见题面]
#
# 输入：l1 = [7,2,4,3], l2 = [5,6,4]
# 输出：[7,8,0,7]
#
# 示例2：
#
# 输入：l1 = [2,4,3], l2 = [5,6,4]
# 输出：[8,0,7]
#
# 示例3：
#
# 输入：l1 = [0], l2 = [0]
# 输出：[0]
#
# 提示：
#
# - 链表的长度范围为 [1, 100]
#
# - 0 <= node.val <= 9
#
# - 输入数据保证链表代表的数字无前导 0
#
# 进阶：如果输入链表不能翻转该如何解决？
#
# 【算法思路】
# 为避免修改原链表结构（题目进阶要求不翻转链表），使用两个栈 s1 与 s2 分别顺序压入链表 l1 与 l2 的所有节点值。
# 弹出栈顶即相当于从数字最低位开始读取，循环将两栈顶值与进位 carry 相加，取 s % 10 构造新节点并头插到虚拟头节点 dummy 之后。
# 由于低位先插、高位后插，头插法自然构造出高位在前的结果链表，循环直到两栈均空且 carry 为 0。
#
# 【图示推演】
# 以 l1 = [7, 2, 4, 3], l2 = [5, 6, 4] 为例：
# 压栈: s1 = [7, 2, 4, 3], s2 = [5, 6, 4]（栈顶为低位）
# 第1步: 3+4+0=7, 头插 7 -> dummy->7
# 第2步: 4+6+0=10, carry=1, 头插 0 -> dummy->0->7
# 第3步: 2+5+1=8, carry=0, 头插 8 -> dummy->8->0->7
# 第4步: 7+0+0=7, carry=0, 头插 7 -> dummy->7->8->0->7
#
# 【复杂度分析】
# 时间复杂度：O(max(m, n))，其中 m 和 n 分别为两链表长度。
# 空间复杂度：O(m + n)，两个栈共存储 m + n 个节点值。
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
        s1, s2 = [], []
        # 遍历两条链表并将节点值依次入栈，栈顶对应最低位
        while l1:
            s1.append(l1.val)
            l1 = l1.next
        while l2:
            s2.append(l2.val)
            l2 = l2.next
        dummy = ListNode()
        carry = 0
        # 当任意栈非空或存在进位时，弹出栈顶求和
        while s1 or s2 or carry:
            s = (0 if not s1 else s1.pop()) + (0 if not s2 else s2.pop()) + carry
            carry, val = divmod(s, 10)
            # node = ListNode(val, dummy.next)
            # dummy.next = node
            # 头插新节点到 dummy.next 前面并更新进位 carry
            dummy.next = ListNode(val, dummy.next)
        return dummy.next
