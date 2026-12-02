// ============================================================================
// 993. 二叉树的堂兄弟节点 - 方法一：BFS
// 【算法思路】
// 堂兄弟节点要求深度相同且父节点不同。利用队列进行层序遍历，队列中同时保存 (当前节点, 父节点) 二元组。
// 按层推进深度 depth，遇到值为 x 或 y 的节点时分别记录其深度与父节点，遍历完成后判断 d1 == d2 && p1 != p2 即可。
// 【图示推演】
// 示例：root = [1, 2, 3, null, 4, null, 5], x = 5, y = 4
//   depth=0: 出队 (1, null) -> 入队 (2, 1), (3, 1)
//   depth=1: 出队 (2, 1), (3, 1) -> 入队 (4, 2), (5, 3)
//   depth=2: 遇到 4 记录 (d2=2, p2=2)，遇到 5 记录 (d1=2, p1=3)
//   判断：d1 == d2 (2 == 2) 且 p1 != p2 (3 != 2) -> 返回 true
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次。空间复杂度：O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func isCousins(root *TreeNode, x int, y int) bool {
	type pair struct{ node, parent *TreeNode }
	var d1, d2 int
	var p1, p2 *TreeNode
	// 初始化 BFS 队列，根节点父节点为 nil
	q := []pair{{root, nil}}
	for depth := 0; len(q) > 0; depth++ {
		for n := len(q); n > 0; n-- {
			node, parent := q[0].node, q[0].parent
			q = q[1:]
			// 遇到 x 或 y 时分别记录深度和父节点
			if node.Val == x {
				d1, p1 = depth, parent
			} else if node.Val == y {
				d2, p2 = depth, parent
			}
			if node.Left != nil {
				q = append(q, pair{node.Left, node})
			}
			if node.Right != nil {
				q = append(q, pair{node.Right, node})
			}
		}
	}
	// 判断两节点是否同层且不同父
	return d1 == d2 && p1 != p2
}