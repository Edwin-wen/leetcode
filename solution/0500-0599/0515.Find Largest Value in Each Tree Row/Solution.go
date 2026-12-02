// ============================================================================
// 515. 在每个树行中找最大值 - 方法一：广度优先搜索（BFS）
//
// 【算法思路】
// 利用队列执行层序遍历，若根节点为空则直接返回空列表。
// 每轮记录当前层节点个数，逐一弹出并维护本层最大值 x，同时将非空左右子节点压入队列供下一层处理；每层结束将 x 追加到结果数组中。
//
// 【图示推演】
// 以 root = [1, 3, 2, 5, 3, null, 9] 为例：
// 第 0 层：[1] -> max = 1, ans = [1]
// 第 1 层：[3, 2] -> max = 3, ans = [1, 3]
// 第 2 层：[5, 3, 9] -> max = 9, ans = [1, 3, 9] -> 返回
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
func largestValues(root *TreeNode) (ans []int) {
	if root == nil {
		return
	}
	q := []*TreeNode{root}
	for len(q) > 0 {
		// 以本层首个节点值作为初始最大值
		x := q[0].Val
		for i := len(q); i > 0; i-- {
			node := q[0]
			q = q[1:]
			// 遍历当前层所有节点并更新最大值
			x = max(x, node.Val)
			if node.Left != nil {
				q = append(q, node.Left)
			}
			if node.Right != nil {
				q = append(q, node.Right)
			}
		}
		// 将本层最大值追加到结果切片
		ans = append(ans, x)
	}
	return
}
