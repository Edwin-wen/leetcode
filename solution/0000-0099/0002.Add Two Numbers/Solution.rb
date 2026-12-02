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
# class ListNode
#     attr_accessor :val, :next
#     def initialize(val = 0, _next = nil)
#         @val = val
#         @next = _next
#     end
# end
# @param {ListNode} l1
# @param {ListNode} l2
# @return {ListNode}
def add_two_numbers(l1, l2)
    # 哑节点 dummy 简化首节点边界处理
    dummy = ListNode.new()
    carry = 0
    cur = dummy
    # 任一链表非空或 carry > 0 时继续竖式累加
    while !l1.nil? || !l2.nil? || carry > 0
        s = (l1.nil? ? 0 : l1.val) + (l2.nil? ? 0 : l2.val) + carry
        # 更新进位并挂载当前位节点 s % 10
        carry = s / 10
        cur.next = ListNode.new(s % 10)
        cur = cur.next
        # 推进 l1 和 l2 指针
        l1 = l1.nil? ? l1 : l1.next
        l2 = l2.nil? ? l2 : l2.next
    end
    dummy.next
end
