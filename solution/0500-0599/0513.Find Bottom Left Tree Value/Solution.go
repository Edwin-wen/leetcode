// ============================================================================
// 513. 找树左下角的值 - 方法一：广度优先搜索（BFS）
//
// 【算法思路】
// 按层从左到右进行 BFS 层序遍历，每进入新的一层时，队首节点恰好就是当前层的最左侧节点。
// 因此在每层循环开始前用队首节点值覆盖 ans，当整棵树层序遍历结束时，ans 记录的就是最底层最左节点的值。
//
// 【图示推演】
// 以 root = [1, 2, 3, 4, null, 5, 6, null, null, 7] 为例：
// 第 1 层：[1] -> ans = 1
// 第 2 层：[2, 3] -> ans = 2
// 第 3 层：[4, 5, 6] -> ans = 4
// 第 4 层：[7] -> ans = 7 -> 队列空，返回 7
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func findBottomLeftValue(root *TreeNode) int {
	q := []*TreeNode{root}
	ans := 0
	for len(q) > 0 {
		// 每层开始时记录该层第一个（最左）节点的值
		ans = q[0].Val
		// 遍历本层全部节点并展开下一层
		for i := len(q); i > 0; i-- {
			node := q[0]
			q = q[1:]
			// 保证左子树节点先于右子树节点进入队列
			if node.Left != nil {
				q = append(q, node.Left)
			}
			if node.Right != nil {
				q = append(q, node.Right)
			}
		}
	}
	return ans
}