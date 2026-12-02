// ============================================================================
// 21. 合并两个有序链表 - 方法二：迭代
//
// 【算法思路】
// 使用虚拟头节点 dummy 钉住结果链表起点，并用尾指针 curr 维护当前已合并部分的末尾。
// 当两条链表均非空时，比较两链表当前头节点的值，将较小节点接到 curr 之后并前移对应链表指针与 curr。
// 循环结束后至多还有一条链表非空，直接将其整段接到 curr->next，返回 dummy->next 即可。
//
// 【图示推演】
// dummy -> null (curr = dummy) | l1: [1,2,4], l2: [1,3,4]
//   step1: 1 <= 1, 接 l1(1), dummy -> 1,          l1=[2,4], l2=[1,3,4]
//   step2: 2 >  1, 接 l2(1), dummy -> 1 -> 1,     l1=[2,4], l2=[3,4]
//   step3: 2 <= 3, 接 l1(2), dummy -> 1 -> 1 -> 2, l1=[4],  l2=[3,4]
//   ... 某条耗尽后拼接剩余尾部 -> 1 -> 1 -> 2 -> 3 -> 4 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，其中 m、n 分别为两链表长度，每个节点恰好访问一次。
// 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func mergeTwoLists(list1 *ListNode, list2 *ListNode) *ListNode {
	// 使用哑节点 dummy 作为结果链表的前驱，方便统一尾插
	dummy := &ListNode{}
	curr := dummy
	// 两链表均未走完时，逐个比较头节点并接入较小者
	for list1 != nil && list2 != nil {
		// 判断哪一侧头节点更小并前移对应指针
		if list1.Val <= list2.Val {
			curr.Next = list1
			list1 = list1.Next
		} else {
			curr.Next = list2
			list2 = list2.Next
		}
		curr = curr.Next
	}
	// 将剩余非空链表整段直接拼接到结果尾部
	if list1 != nil {
		curr.Next = list1
	} else {
		curr.Next = list2
	}
	return dummy.Next
}