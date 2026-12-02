// ============================================================================
// 24. 两两交换链表中的节点 - 方法二：迭代
//
// 【算法思路】
// 引入虚拟头节点 dummy 指向 head，维护前驱指针 pre 与当前节点 cur（或直接从 pre 出发），每次交换紧邻的两个节点。
// 当待交换的两个节点均存在时，调整三处指针连接使第二个节点提到第一位、原首节点移到第二位并接回后续链表。
// 随后将 pre 推进到刚交换完这一对的末尾（即原来的第一个节点），继续处理下一对，直到剩余不足两个节点。
//
// 【图示推演】
// dummy -> 1 -> 2 -> 3 -> 4   (pre=dummy, cur=1, t=2)
//   1) cur.next = t.next (1 -> 3)
//   2) t.next   = cur    (2 -> 1)
//   3) pre.next = t      (dummy -> 2 -> 1 -> 3 -> 4)
//   4) 前进一轮: pre = 1, cur = 3，继续交换 (3, 4)
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被访问与重接常数次。
// 空间复杂度：O(1)，仅使用固定数量的辅助指针。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func swapPairs(head *ListNode) *ListNode {
	// 使用哨兵节点 dummy 简化头节点变化时的指针维护
	dummy := &ListNode{Next: head}
	pre, cur := dummy, head
	// 确保存在一对相邻节点 cur 和 cur.Next
	for cur != nil && cur.Next != nil {
		t := cur.Next
		// 重接指针，将 t 换到 cur 之前并与前后链表接稳
		cur.Next = t.Next
		t.Next = cur
		pre.Next = t
		// 同步推进 pre 与 cur 到下一对节点
		pre, cur = cur, cur.Next
	}
	return dummy.Next
}