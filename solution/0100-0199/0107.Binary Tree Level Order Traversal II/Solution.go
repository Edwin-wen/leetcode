// ============================================================================
// 107. 二叉树的层序遍历 II - 方法一：BFS + 结果反转
//
// 【算法思路】
// 题目要求自底向上逐层返回节点值，但每层内部依然是从左向右。
// 1. 首先执行标准的自顶向下广度优先搜索（BFS），逐层将每层节点值列表存入 ans；
// 2. 每轮锁定当前队列大小，依次出队并按先左后右将其非空子节点入队；
// 3. 整棵树遍历结束后，将 ans 整体逆序（或通过双端链表头插），即得自底向上的层序结果。
//
// 【图示推演】
// 以 root = [3, 9, 20, null, null, 15, 7] 为例：
// BFS 按层正向收集：
//   第 1 层 -> [3]
//   第 2 层 -> [9, 20]
//   第 3 层 -> [15, 7]
// 整体反转 ans：[[3], [9, 20], [15, 7]]  ==>  [[15, 7], [9, 20], [3]]
//
// 【复杂度分析】
// 时间复杂度：O(n)，BFS 访问每个节点一次且末尾反转层数组总耗时不超过 O(n)；空间复杂度：O(n)，队列占用 O(n) 空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func levelOrderBottom(root *TreeNode) (ans [][]int) {
	if root == nil {
		return
	}
	q := []*TreeNode{root}
	for len(q) > 0 {
		t := []int{}
		// 按本层初始队列长度出队，保证层间边界清晰
		for n := len(q); n > 0; n-- {
			node := q[0]
			q = q[1:]
			t = append(t, node.Val)
			// 先左后右把非空子节点加入队列尾部
			if node.Left != nil {
				q = append(q, node.Left)
			}
			if node.Right != nil {
				q = append(q, node.Right)
			}
		}
		ans = append(ans, t)
	}
	// 双指针原地反转二维切片，变为自底向上顺序
	for i, j := 0, len(ans)-1; i < j; i, j = i+1, j-1 {
		ans[i], ans[j] = ans[j], ans[i]
	}
	return
}