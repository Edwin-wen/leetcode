// ============================================================================
// 1609. 奇偶树 - 方法一：BFS
// 【算法思路】
// 奇偶树要求偶数层（0, 2, ...）节点全为奇数且从左到右严格递增，奇数层（1, 3, ...）节点全为偶数且从左到右严格递减。
// 使用队列进行层序遍历（BFS），维护当前层奇偶标志 even 与前驱节点值 prev（偶数层初始化为 0，奇数层初始化为极大值）；逐个出队校验奇偶性与单调性，不满足立即返回 false，每层结束后翻转 even。
// 【图示推演】
// 以 root = [1, 10, 4, 3, null, 7, 9] 为例：
// 第 0 层（偶层，奇且递增）：prev = 0 -> 1（奇，1 > 0）OK
// 第 1 层（奇层，偶且递减）：prev = INF -> 10（偶，< INF）-> 4（偶，< 10）OK
// 第 2 层（偶层，奇且递增）：prev = 0 -> 3 -> 7 -> 9（均为奇且严格递增）OK -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点恰好入队和出队一次。
// 空间复杂度：O(n)，队列中最多同时存储二叉树最宽一层的节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isEvenOddTree(root *TreeNode) bool {
	even := true
	q := []*TreeNode{root}
	for len(q) > 0 {
		// 根据当前层奇偶性设置前驱节点初始哨兵值
		var prev int = 1e7
		if even {
			prev = 0
		}
		for n := len(q); n > 0; n-- {
			root = q[0]
			q = q[1:]
			// 偶数层校验：必须为奇数且严格大于前驱
			if even && (root.Val%2 == 0 || prev >= root.Val) {
				return false
			}
			// 奇数层校验：必须为偶数且严格小于前驱
			if !even && (root.Val%2 == 1 || prev <= root.Val) {
				return false
			}
			prev = root.Val
			if root.Left != nil {
				q = append(q, root.Left)
			}
			if root.Right != nil {
				q = append(q, root.Right)
			}
		}
		// 切换到下一层，翻转奇偶标志
		even = !even
	}
	return true
}