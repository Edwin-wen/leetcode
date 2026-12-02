// ============================================================================
// 637. 二叉树的层平均值 - 方法一：BFS
//
// 【算法思路】
// 利用队列按层进行广度优先遍历（BFS）。
// 每轮循环开始前先记录当前层的节点总数 n = len(q)，随后依次弹出这 n 个节点，将节点值累加到 s（注意防 32 位整型溢出），并把非空左右孩子入队；本层遍历完毕后将 s / n 加入结果数组。
//
// 【图示推演】
// root = [3, 9, 20, null, null, 15, 7]
//   第0层 q=[3],     n=1, s=3       -> 均值 3.0
//   第1层 q=[9, 20], n=2, s=9+20=29 -> 均值 14.5
//   第2层 q=[15, 7], n=2, s=15+7=22 -> 均值 11.0
// 输出 [3.0, 14.5, 11.0]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)，其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func averageOfLevels(root *TreeNode) []float64 {
	q := []*TreeNode{root}
	ans := []float64{}
	for len(q) > 0 {
		// 记录本层节点数量 n，逐一弹出处理
		n := len(q)
		s := 0
		for i := 0; i < n; i++ {
			root = q[0]
			q = q[1:]
			// 累加当前层所有节点的数值
			s += root.Val
			if root.Left != nil {
				q = append(q, root.Left)
			}
			if root.Right != nil {
				q = append(q, root.Right)
			}
		}
		// 求出本层平均值并写入结果切片
		ans = append(ans, float64(s)/float64(n))
	}
	return ans
}