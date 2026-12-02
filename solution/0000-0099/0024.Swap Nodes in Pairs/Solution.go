// ============================================================================
// 24. 两两交换链表中的节点 - 方法一：递归
//
// 【算法思路】
// 链表两两交换具有天然的递归子结构：交换前两个节点后，从第三个节点开始的子链表与原问题完全同构。
// 若当前不足两个节点（head 为空或 head->next 为空），则无法成对交换，直接返回 head 作为递归出口。
// 否则先递归交换 head->next->next 得到新子链表头 t，再令第二个节点 p 指向 head、head 指向 t，返回新头 p。
//
// 【图示推演】
// head: 1 -> 2 -> 3 -> 4 -> null
//   1) 递归处理 3->4: 返回 t = 4 -> 3 -> null
//   2) 记录 p = head.next (节点 2)
//   3) 重接指针: p(2) -> head(1) -> t(4 -> 3 -> null)
//   4) 返回 p: 2 -> 1 -> 4 -> 3 -> null
//
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点仅被处理一次。
// 空间复杂度：O(n)，递归调用栈深度为 n ╱ 2。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func swapPairs(head *ListNode) *ListNode {
	// 递归边界：剩余节点少于两个时原样返回
	if head == nil || head.Next == nil {
		return head
	}
	// 递归获取第三节点起的交换结果 t
	t := swapPairs(head.Next.Next)
	p := head.Next
	// 把第二个节点 p 接到第一个节点 head 前面
	p.Next = head
	// 把 head 连接到后续已交换完成的链表 t
	head.Next = t
	return p
}