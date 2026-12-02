// ============================================================================
// 445. 两数相加 II - 方法二：栈 + 头插法
//
// 【算法思路】
// 为避免修改原链表结构（题目进阶要求不翻转链表），使用两个栈 s1 与 s2 分别顺序压入链表 l1 与 l2 的所有节点值。
// 弹出栈顶即相当于从数字最低位开始读取，循环将两栈顶值与进位 carry 相加，取 s % 10 构造新节点并头插到虚拟头节点 dummy 之后。
// 由于低位先插、高位后插，头插法自然构造出高位在前的结果链表，循环直到两栈均空且 carry 为 0。
//
// 【图示推演】
// 以 l1 = [7, 2, 4, 3], l2 = [5, 6, 4] 为例：
// 压栈: s1 = [7, 2, 4, 3], s2 = [5, 6, 4]（栈顶为低位）
// 第1步: 3+4+0=7, 头插 7 -> dummy->7
// 第2步: 4+6+0=10, carry=1, 头插 0 -> dummy->0->7
// 第3步: 2+5+1=8, carry=0, 头插 8 -> dummy->8->0->7
// 第4步: 7+0+0=7, carry=0, 头插 7 -> dummy->7->8->0->7
//
// 【复杂度分析】
// 时间复杂度：O(max(m, n))，其中 m 和 n 分别为两链表长度。
// 空间复杂度：O(m + n)，两个栈共存储 m + n 个节点值。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func addTwoNumbers(l1 *ListNode, l2 *ListNode) *ListNode {
	s1, s2 := arraystack.New(), arraystack.New()
	// 将两个链表节点依次压入栈 s1 与 s2，实现从低位到高位的逆序访问
	for l1 != nil {
		s1.Push(l1.Val)
		l1 = l1.Next
	}
	for l2 != nil {
		s2.Push(l2.Val)
		l2 = l2.Next
	}
	carry, dummy := 0, new(ListNode)
	// 循环弹出栈顶元素并与进位 carry 相加
	for !s1.Empty() || !s2.Empty() || carry > 0 {
		s := carry
		v, ok := s1.Pop()
		if ok {
			s += v.(int)
		}
		v, ok = s2.Pop()
		if ok {
			s += v.(int)
		}
		// node := &ListNode{s % 10, dummy.Next}
		// dummy.Next = node
		// 将当前位结果节点头插到 dummy.Next 之前，更新下一轮进位
		dummy.Next = &ListNode{s % 10, dummy.Next}
		carry = s / 10
	}
	return dummy.Next
}