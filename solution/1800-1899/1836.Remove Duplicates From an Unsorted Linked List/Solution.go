// ============================================================================
// 1836. 从未排序的链表中移除重复元素 - 方法一：哈希表计数 + 哑节点删除
//
// 【算法思路】
// 1. 链表无序，需先遍历一遍链表并用哈希表 cnt 统计每个节点值出现的频次。
// 2. 引入哑节点 dummy 指向 head（统一处理头节点被删除的情况），维护前驱指针 pre 与当前指针 cur 再次遍历。
// 3. 若 cnt[cur.val] > 1，则将 pre.next 指向 cur.next 跳过当前节点；否则保留当前节点并将 pre 移至 cur。
//
// 【图示推演】
// 以 head = [1, 2, 3, 2] 为例：
//   第一遍统计：cnt = {1:1, 2:2, 3:1}
//   第二遍删除：dummy -> 1 -> 2 -> 3 -> 2
//     cur=1 (cnt=1): 保留，pre=1
//     cur=2 (cnt=2): 删除，1.next -> 3（pre 仍为 1）
//     cur=3 (cnt=1): 保留，pre=3
//     cur=2 (cnt=2): 删除，3.next -> null -> 返回 [1, 3]
//
// 【复杂度分析】
// - 时间复杂度：O(n)，遍历链表两次，其中 n 为链表节点数。
// - 空间复杂度：O(n)，哈希表最多存储 n 个不同节点值的频次。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func deleteDuplicatesUnsorted(head *ListNode) *ListNode {
	cnt := map[int]int{}
	for cur := head; cur != nil; cur = cur.Next {
		// 统计各节点值的出现频次
		cnt[cur.Val]++
	}
	// 引入哑节点统一处理头节点删除
	dummy := &ListNode{0, head}
	for pre, cur := dummy, head; cur != nil; cur = cur.Next {
		if cnt[cur.Val] > 1 {
			// 频次大于 1，跳过当前节点 cur
			pre.Next = cur.Next
		} else {
			// 频次为 1，保留节点并更新 pre
			pre = cur
		}
	}
	return dummy.Next
}