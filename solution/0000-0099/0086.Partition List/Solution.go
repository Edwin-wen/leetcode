// ============================================================================
// 86. 分隔链表：模拟
//
// 【算法思路】
// 维护两条带虚拟头节点的临时链表：l 专门收集节点值严格小于 x 的节点，r 专门收集节点值大于或等于 x 的节点，并分别用尾指针 tl 和 tr 追踪两条链的末尾。
// 顺序遍历原链表，将每个节点依次挂到对应链表尾部，从而天然保持两分区内节点的初始相对顺序。遍历结束后务必将 tr.next 置空以防止成环，再将 tl.next 接到 r.next 完成拼接。
//
// 【图示推演】
// 示例：head = [1, 4, 3, 2, 5, 2], x = 3
// 依次分流节点到 l 链与 r 链：
//   l 链 (val < 3):  dummy_l -> 1 -> 2 -> 2
//   r 链 (val >= 3): dummy_r -> 4 -> 3 -> 5
// 置空大链尾部：5.next = null（断开源先可能指向 2 的指针，防止成环）
// 拼接两链：    2.next = dummy_r.next (4)
// 最终结果：    1 -> 2 -> 2 -> 4 -> 3 -> 5
//
// 【复杂度分析】
// 时间复杂度：O(n)，仅需顺序遍历链表一次；空间复杂度：O(1)，仅复用原有节点。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func partition(head *ListNode, x int) *ListNode {
	// 初始化两个哨兵节点 l、r，并用尾指针 tl、tr 追踪各自末尾
	l, r := &ListNode{}, &ListNode{}
	tl, tr := l, r
	for ; head != nil; head = head.Next {
		if head.Val < x {
			tl.Next = head
			// 按阈值 x 将原节点依次分流到两条链表，保证稳定划分
			tl = tl.Next
		} else {
			tr.Next = head
			tr = tr.Next
		}
	}
	// 大值链尾节点置 nil，防止保留原后继造成环
	tr.Next = nil
	// 连接小值链尾与大值链首
	tl.Next = r.Next
	return l.Next
}
