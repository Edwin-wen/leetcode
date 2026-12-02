// ============================================================================
// 2130. 链表最大孪生和 - 方法二：快慢指针 + 反转链表 + 双指针
// 【算法思路】
// 为了将空间复杂度优化至 O(1)，使用快慢指针定位链表中点，将链表分为前后两半。
// 原地反转后半段链表，再用双指针同步遍历前半段与反转后的后半段，每步计算对应节点值之和并维护最大值。
// 【图示推演】
// 以 head = [5, 4, 2, 1] 为例：
//   快慢指针分半: 前半段 5 -> 4，后半段 2 -> 1
//   反转后半段: 1 -> 2
//   同步遍历相加: (5 + 1 = 6), (4 + 2 = 6) -> 返回 6
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(1)，其中 n 为链表的节点数。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func pairSum(head *ListNode) int {
	reverse := func(head *ListNode) *ListNode {
		dummy := &ListNode{}
		curr := head
		for curr != nil {
			next := curr.Next
			curr.Next = dummy.Next
			dummy.Next = curr
			curr = next
		}
		return dummy.Next
	}
	slow, fast := head, head.Next
	// 快慢指针定位前半段尾节点 slow
	for fast != nil && fast.Next != nil {
		slow, fast = slow.Next, fast.Next.Next
	}
	pa := head
	q := slow.Next
	slow.Next = nil
	// 断开前后两半并原地反转后半段链表
	pb := reverse(q)
	ans := 0
	for pa != nil {
		// 双指针同步遍历前后两段，更新最大孪生和
		ans = max(ans, pa.Val+pb.Val)
		pa = pa.Next
		pb = pb.Next
	}
	return ans
}