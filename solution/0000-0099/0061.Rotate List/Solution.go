// ============================================================================
// 61. 旋转链表 - 方法一：快慢指针 + 链表拼接
//
// 【算法思路】
// 链表长度为 n 时，向右旋转 k 个位置等价于旋转 k % n 个位置。
// 当节点数小于 2 或 k % n == 0 时链表结构不变；否则需要把倒数第 k 个节点作为新头节点。
// 先遍历统计总长度 n，再让快指针先走 k 步，随后快慢指针同步前进直到快指针到达尾节点。
// 此时慢指针恰好位于新头节点的前驱，断开 slow->next 并把尾节点连向原头节点即可。
//
// 【图示推演】
// 以 head = [1, 2, 3, 4, 5], k = 2 为例（n = 5, k % n = 2）：
// 1. 快指针先走 2 步：slow -> 1, fast -> 3
// 2. 同步走到尾节点：slow -> 3, fast -> 5
// 3. 记录 ans = 4，断开 3 -> None，连接 5 -> 1
// 4. 结果链表：4 -> 5 -> 1 -> 2 -> 3 -> None
//
// 【复杂度分析】
// 时间复杂度：O(n)，最多遍历链表两次；空间复杂度：O(1)，仅使用常数个指针变量。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func rotateRight(head *ListNode, k int) *ListNode {
	// 边界情况：链表为空或只有一个节点时直接返回
	if head == nil || head.Next == nil {
		return head
	}
	cur := head
	n := 0
	// 统计链表总长度 n，用于对 k 取模
	for cur != nil {
		cur = cur.Next
		n++
	}
	// 计算有效旋转次数，若为 0 则原样返回
	k %= n
	if k == 0 {
		return head
	}
	fast, slow := head, head
	// 快指针先走 k 步，建立固定间距
	for i := 0; i < k; i++ {
		fast = fast.Next
	}
	// 同步移动直到 fast 指向尾节点，slow 即为断点前驱
	for fast.Next != nil {
		fast = fast.Next
		slow = slow.Next
	}
	// 记录新头节点，切断 slow 后继并把原尾节点连向 head
	ans := slow.Next
	slow.Next = nil
	fast.Next = head
	return ans
}