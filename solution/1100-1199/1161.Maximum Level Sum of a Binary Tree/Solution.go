// ============================================================================
// 1161. 最大层内元素和 - 方法一：BFS
// 【算法思路】
// 使用队列按层进行广度优先搜索（BFS），每轮取出当前层全部节点并累加其节点值得到该层元素和 s，同时将子节点加入队列。
// 维护全局最大层和 mx 与对应层号 ans；仅当 s 严格大于 mx 时才更新，从而在多层并列最大时自动保留最小层号。
// 【图示推演】
// 以 root = [1, 7, 0, 7, -8, null, null] 为例：
//   第 1 层: [1]      -> s = 1,  mx = 1, ans = 1
//   第 2 层: [7, 0]   -> s = 7,  mx = 7, ans = 2
//   第 3 层: [7, -8]  -> s = -1, mx = 7, ans = 2
// 最终返回最大层和对应的最小层号 ans = 2。
// 【复杂度分析】
// 时间复杂度：O(n)，每个节点入队出队各一次；空间复杂度：O(n)，队列最多存储一层节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func maxLevelSum(root *TreeNode) int {
	q := []*TreeNode{root}
	mx := -0x3f3f3f3f
	i := 0
	ans := 0
	for len(q) > 0 {
		i++
		s := 0
		// 遍历当前层所有节点并累加层和 s
		for n := len(q); n > 0; n-- {
			root = q[0]
			q = q[1:]
			s += root.Val
			// 将下一层子节点加入队列
			if root.Left != nil {
				q = append(q, root.Left)
			}
			if root.Right != nil {
				q = append(q, root.Right)
			}
		}
		// 仅在 s 严格大于 mx 时更新，保证同和取最小层号
		if mx < s {
			mx = s
			ans = i
		}
	}
	return ans
}