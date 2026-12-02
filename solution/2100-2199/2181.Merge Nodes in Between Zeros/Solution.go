// ============================================================================
// 2181. 合并零之间的节点 - 方法一：模拟
// 【算法思路】
// 链表首尾节点均为 0，且不存在连续两个 0。只需一次遍历链表，用变量 s 累加相邻两个 0 之间的所有非零节点值。
// 使用虚拟头节点 dummy 和尾指针 tail 维护结果链表：每当遇到 0 时，创建值为 s 的新节点接到 tail 后方，移动 tail 并将 s 清零，最后返回 dummy.next。
// 【图示推演】
// 以 head = [0, 3, 1, 0, 4, 5, 2, 0] 为例：
// cur=3(≠0) -> s=3
// cur=1(≠0) -> s=4
// cur=0     -> 新建节点(4)接在 tail 后，s 归 0，结果链表: 4
// cur=4,5,2 -> s=4+5+2=11
// cur=0     -> 新建节点(11)接在 tail 后，s 归 0，结果链表: 4 -> 11
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表长度，每个节点仅遍历一次。
// 空间复杂度：O(1)（不计返回的新链表空间，若计入则为 O(n)）。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func mergeNodes(head *ListNode) *ListNode {
	// 创建虚拟头节点 dummy 和尾指针 tail
	dummy := &ListNode{}
	tail := dummy
	s := 0
	// 跳过首部的 0 节点，顺序遍历链表
	for cur := head.Next; cur != nil; cur = cur.Next {
		if cur.Val != 0 {
			// 非零节点累加到当前区间和 s
			s += cur.Val
		} else {
			// 遇到 0 节点时创建新节点接入 tail 后并清零 s
			tail.Next = &ListNode{Val: s}
			tail = tail.Next
			s = 0
		}
	}
	return dummy.Next
}