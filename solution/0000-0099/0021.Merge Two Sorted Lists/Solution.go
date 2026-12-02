// ============================================================================
// 21. 合并两个有序链表 - 方法一：递归
//
// 【算法思路】
// 两条链表均已按非递减排列，合并结果的下一个节点必然是当前两条链表头节点中的较小者。
// 选定较小头节点后，剩余部分依然是两条有序链表，与原问题完全同构，因此可用递归求解：
// 每次把较小头节点的 next 指向「剩余两表递归合并后的新头」，当任一链表为空时直接返回另一条链表。
//
// 【图示推演】
// l1: 1 -> 2 -> 4,  l2: 1 -> 3 -> 4
//   merge(1,1): l1.val <= l2.val 选 l1(1) -> merge(2, 1)
//   merge(2,1): l2.val <  l1.val 选 l2(1) -> merge(2, 3)
//   merge(2,3): l1.val <= l2.val 选 l1(2) -> merge(4, 3)
//   ... 触底返回 null 后逐层回溯串联: 1 -> 1 -> 2 -> 3 -> 4 -> 4
//
// 【复杂度分析】
// 时间复杂度：O(m + n)，每次递归至少消耗一个节点，共调用 m + n 次。
// 空间复杂度：O(m + n)，递归调用栈的深度最多为两条链表长度之和。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func mergeTwoLists(list1 *ListNode, list2 *ListNode) *ListNode {
	// 递归出口：任意一条链表为空时直接返回另一条
	if list1 == nil {
		return list2
	}
	if list2 == nil {
		return list1
	}
	// 选择头节点值更小的一侧作为当前节点
	if list1.Val <= list2.Val {
		// 递归合并 list1.Next 与 list2，并挂接到 list1.Next
		list1.Next = mergeTwoLists(list1.Next, list2)
		return list1
	} else {
		// 递归合并 list1 与 list2.Next，并挂接到 list2.Next
		list2.Next = mergeTwoLists(list1, list2.Next)
		return list2
	}
}