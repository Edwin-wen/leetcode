// ============================================================================
// 203. 移除链表元素 - 方法一：虚拟头节点（哑结点）迭代
//
// 【算法思路】
// 链表头节点本身的值也可能等于 val，如果直接删除头节点需要单独处理头指针变更。
// 在原链表 head 前添加一个虚拟头节点 dummy（令 dummy.next = head），使所有原链表节点都有统一的前驱节点。
// 用指针 pre 从 dummy 出发向后探测：若 pre.next.val == val 则执行 pre.next = pre.next.next 跳过该节点；否则 pre 前进一步。
//
// 【图示推演】
// 例：head = [1, 2, 6, 3], val = 6
//   dummy -> 1 -> 2 -> 6 -> 3 -> null
//   pre=dummy: next=1 != 6 -> pre 前移到 1
//   pre=1:     next=2 != 6 -> pre 前移到 2
//   pre=2:     next=6 == 6 -> 跳过 6 (2.next 指向 3)，pre 保持在 2
//   pre=2:     next=3 != 6 -> pre 前移到 3 -> 结束，返回 dummy.next = [1, 2, 3]
//
// 【复杂度分析】
// 时间复杂度：O(n)，单次遍历链表所有节点。
// 空间复杂度：O(1)，仅使用哑结点和常数个游标指针。
// ============================================================================

func removeElements(head *ListNode, val int) *ListNode {
	// 创建哑结点 dummy 并指向原链表头
	dummy := new(ListNode)
	dummy.Next = head
	p := dummy
	for p.Next != nil {
		// 若下一个节点待删除则直接修改指针跳过它，p 原地等待检验下一个
		if p.Next.Val == val {
			p.Next = p.Next.Next
		} else {
			p = p.Next
		}
	}
	// 返回哑结点之后的真实头节点
	return dummy.Next
}