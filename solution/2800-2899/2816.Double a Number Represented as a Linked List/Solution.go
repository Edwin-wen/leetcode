// ============================================================================
// 2816. 翻倍以链表形式表示的数字 - 方法一：翻转链表 + 模拟
//
// 【算法思路】
// 链表高位在前、低位在后，不便于从低位向高位处理进位。先调用 reverse 将原链表翻转，使个位位于表头。
// 顺序遍历翻转后的链表，按位计算 x = head.val * 2 + carry，当前位结果为 x % 10，新进位 carry = x / 10。
// 遍历结束后若仍有进位则追加新节点，最后将结果链表再次翻转恢复高位在前。
//
// 【图示推演】
// head = 1 -> 8 -> 9 (表示 189)
// 翻转后: 9 -> 8 -> 1
// 逐位乘 2: 9*2=18(写8进1) -> 8*2+1=17(写7进1) -> 1*2+1=3(写3进0)
// 得到 8 -> 7 -> 3，再次翻转得 3 -> 7 -> 8 (表示 378)
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(1)（不计新建结果链表节点），其中 n 为链表长度。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func doubleIt(head *ListNode) *ListNode {
	// 先翻转链表，使低位在前便于处理进位
	head = reverse(head)
	dummy := &ListNode{}
	cur := dummy
	mul, carry := 2, 0
	for head != nil {
		// 当前位乘以 2 并加上低位进位
		x := head.Val*mul + carry
		carry = x / 10
		cur.Next = &ListNode{Val: x % 10}
		cur = cur.Next
		head = head.Next
	}
	if carry > 0 {
		cur.Next = &ListNode{Val: carry}
	}
	// 将计算结果链表再次翻转恢复高位在前
	return reverse(dummy.Next)
}

func reverse(head *ListNode) *ListNode {
	dummy := &ListNode{}
	cur := head
	for cur != nil {
		next := cur.Next
		cur.Next = dummy.Next
		dummy.Next = cur
		cur = next
	}
	return dummy.Next
}