// ============================================================================
// 817. 链表组件 - 方法一：哈希表 + 链表一次遍历
// 【算法思路】
// 组件等价于链表中节点值全部属于 nums 的极大连续子段，因此只需将 nums 存入哈希集合，再从头到尾扫描一次链表统计极长连续段的个数。
// 实现上可通过双层循环跳过不在集合中的节点、对新遇到的连续段计数加一并滑过整段；也可使用布尔状态标记 inSet，在首次从集合外进入集合内时将组件数加一。
// 【图示推演】
// 示例：head = 0 -> 1 -> 2 -> 3 -> 4, nums = [0, 3, 1, 4]
//   集合 s = {0, 1, 3, 4}
//   扫描: [0 -> 1] (均在 s 中, 组件+1) -> 2 (不在 s, 跳过) -> [3 -> 4] (均在 s 中, 组件+1)
//   总组件数 = 2
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为链表节点数，建哈希集合与遍历链表均为线性时间。
// 空间复杂度：O(m)，其中 m 为数组 nums 的长度，用于存储哈希集合。
// ============================================================================

/**
 * Definition for singly-linked list.
 * type ListNode struct {
 *     Val int
 *     Next *ListNode
 * }
 */
func numComponents(head *ListNode, nums []int) int {
	// 用 map 存储 nums 中的全部元素
	s := map[int]bool{}
	for _, v := range nums {
		s[v] = true
	}
	ans := 0
	for head != nil {
		// 跳过不属于 nums 的链表节点
		for head != nil && !s[head.Val] {
			head = head.Next
		}
		// 若未到链表末尾说明发现新组件，计数加一并跳过整段连续节点
		if head != nil {
			ans++
		}
		for head != nil && s[head.Val] {
			head = head.Next
		}
	}
	return ans
}