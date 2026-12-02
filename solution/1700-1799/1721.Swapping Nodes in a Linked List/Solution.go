// ============================================================================
// 1721. 交换链表中的节点 - 方法一：快慢指针（一次遍历）
//
// 【算法思路】
// 使用快慢指针在一次遍历内同时定位正数第 k 个节点和倒数第 k 个节点：
// 1. 快指针 fast 从头节点出发先走 k - 1 步，到达正数第 k 个节点，记为 p。
// 2. 慢指针 slow 从头节点出发，与 fast 同步每次向后走一步；当 fast 到达链表尾节点时，slow 恰好指向倒数第 k 个节点，记为 q。
// 3. 直接交换节点 p 与节点 q 的 val 值，返回原头节点 head。
//
// 【图示推演】
// 例：head = [1, 2, 3, 4, 5], k = 2
//   阶段1（fast 先走 k-1=1 步）：
//     1 -> 2(fast, p) -> 3 -> 4 -> 5
//   阶段2（slow 从 head 与 fast 同步前进至 fast.next == null）：
//     1 -> 2(p) -> 3 -> 4(slow, q) -> 5(fast)
//   阶段3：交换 p.val(2) 与 q.val(4) -> [1, 4, 3, 2, 5]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，其中 n 为链表长度，仅需遍历链表一次。
// - 空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func swapNodes(head *ListNode, k int) *ListNode {
	fast := head
	// 快指针先走 k-1 步，定位正数第 k 个节点
	for ; k > 1; k-- {
		fast = fast.Next
	}
	// 记录正数第 k 个节点 p
	p := fast
	slow := head
	// 快慢指针同步前进直至 fast 到达尾节点
	for fast.Next != nil {
		fast, slow = fast.Next, slow.Next
	}
	q := slow
	// 交换节点 p 与 q 的值
	p.Val, q.Val = q.Val, p.Val
	return head
}