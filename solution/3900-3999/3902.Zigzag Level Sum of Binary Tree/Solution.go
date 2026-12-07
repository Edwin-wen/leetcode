// ============================================================================
// 3902. 二叉树的 Z 字形层级和 - 方法一：BFS
// 【算法思路】
// 按层进行广度优先搜索（BFS），用队列 q 维护当前层节点，用布尔变量 left 标记当前层方向（奇数层从左到右，偶数层从右到左）。
// 每层先将所有节点的左右子节点依次收集到下一层队列 nq，再按 left 指示的方向扫描本层节点：检查对应方向的子节点是否存在，一旦缺失则立即停止累加，将本层和加入答案并翻转方向。
// 【图示推演】
// 以 root = [5,2,8,1,null,9,6] 为例：
// 第 1 层 (left=true) ：q=[5]       -> 检查 5.left=2 存在 -> s=5，ans=[5]
// 第 2 层 (left=false)：q=[2,8]     -> 从右到左：8.right=6(s=8)，2.right=null 中断 -> ans=[5,8]
// 第 3 层 (left=true) ：q=[1,9,6]   -> 从左到右：1.left=null 中断 -> s=0，ans=[5,8,0]
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为二叉树节点数，每个节点入队并被扫描常数次。
// 空间复杂度：O(n)，队列 q 和 nq 最多存储一层的节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func zigzagLevelSum(root *TreeNode) []int64 {
	ans := []int64{}
	q := []*TreeNode{root}
	// left 标记当前层是否从左到右遍历（奇数层为 true）
	left := true
	for len(q) > 0 {
		nq := []*TreeNode{}
		// 先按从左到右顺序收集下一层所有非空子节点
		for _, node := range q {
			if node.Left != nil {
				nq = append(nq, node.Left)
			}
			if node.Right != nil {
				nq = append(nq, node.Right)
			}
		}
		m := len(q)
		var s int64 = 0
		for i := 0; i < m; i++ {
			var node *TreeNode
			// 根据方向决定从左端还是右端取当前节点
			if left {
				node = q[i]
			} else {
				node = q[m-i-1]
			}
			var child *TreeNode
			if left {
				child = node.Left
			} else {
				child = node.Right
			}
			// 遇到缺少对应子节点的节点时立即中断本层累加
			if child == nil {
				break
			}
			s += int64(node.Val)
		}
		ans = append(ans, s)
		// 翻转下一层方向并推进到下一层队列
		left = !left
		q = nq
	}
	return ans
}
