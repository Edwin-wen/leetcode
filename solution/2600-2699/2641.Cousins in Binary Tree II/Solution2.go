// ============================================================================
// 2641. 二叉树的堂兄弟节点 II - 方法二：层序遍历（BFS）
// 【算法思路】
// 按层进行 BFS：根节点没有堂兄弟，先将 root.val 置 0 并入队。
// 每轮遍历当前层队列 q 时，先扫描一遍收集下一层所有节点并累加下一层总和 s；再扫描一遍当前层节点，计算每个父节点的左右孩子之和 sub，将其孩子的值更新为 s - sub。
// 【图示推演】
// 以 root = [5, 4, 9, 1, 10, null, 7] 为例：
//   初始: root.val=0, q=[5]
//   第1轮: 下一层 t=[4, 9], s=13 → 节点5的 sub=13 → 4→0, 9→0
//   第2轮: 下一层 t=[1, 10, 7], s=18 → 节点4的 sub=11 → 1→7, 10→7；节点9的 sub=7 → 7→11
// 【复杂度分析】
// 时间复杂度：O(n)，n 为二叉树节点数，每个节点入队出队一次且仅访问常数次。
// 空间复杂度：O(n)，队列最多同时存储二叉树最宽一层的节点。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func replaceValueInTree(root *TreeNode) *TreeNode {
	// 根节点没有堂兄弟，直接置 0
	root.Val = 0
	q := []*TreeNode{root}
	for len(q) > 0 {
		t := []*TreeNode{}
		s := 0
		// 第一遍扫描当前层：收集下一层节点并统计下一层总和 s
		for _, node := range q {
			if node.Left != nil {
				t = append(t, node.Left)
				s += node.Left.Val
			}
			if node.Right != nil {
				t = append(t, node.Right)
				s += node.Right.Val
			}
		}
		// 第二遍扫描当前层：计算每个父节点的亲兄弟和 sub 并写回 s - sub
		for _, node := range q {
			sub := 0
			if node.Left != nil {
				sub += node.Left.Val
			}
			if node.Right != nil {
				sub += node.Right.Val
			}
			if node.Left != nil {
				node.Left.Val = s - sub
			}
			if node.Right != nil {
				node.Right.Val = s - sub
			}
		}
		q = t
	}
	return root
}