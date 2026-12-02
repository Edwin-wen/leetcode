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
#
# 【语言实现说明】
# 使用自定义单链表类型 SinglyLinkedList，通过 head 推进与 append 构建结果。
# ============================================================================

#[
    # Driver code in the solution file
    # Definition for singly-linked list.
    type
    Node[int] = ref object
        value: int
        next: Node[int]

    SinglyLinkedList[T] = object
        head, tail: Node[T]
]#

# More efficient code churning ...
proc addTwoNumbers(l1: var SinglyLinkedList[int], l2: var SinglyLinkedList[int]): SinglyLinkedList[int] =
  var
    aggregate: SinglyLinkedList[int]
    carry = 0
  # 当任一链表未走完或进位非零时继续按位相加
  while not l1.head.isNil or not l2.head.isNil or carry != 0:
    var s = carry
    # 读取 l1 与 l2 当前节点值并推进各自头指针
    if not l1.head.isNil:
      s += l1.head.value
      l1.head = l1.head.next
    if not l2.head.isNil:
      s += l2.head.value
      l2.head = l2.head.next
    # 更新进位并将个位追加到结果链表尾部
    carry = s div 10
    aggregate.append(s mod 10)
  result = aggregate
