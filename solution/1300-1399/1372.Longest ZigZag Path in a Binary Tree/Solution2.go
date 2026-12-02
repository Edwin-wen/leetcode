// ============================================================================
// 1372. 二叉树中的最长交错路径 - 方法二：显式栈
// 【算法思路】
// 节点数可达 5*10^4，链状树可能导致递归爆栈；由于 (l, r) 仅自顶向下传递，可用显式栈模拟前序遍历。
// 栈中保存三元组 (node, l, r)：弹出后用 max(l, r) 更新答案，再分别将 (node.right, 0, l + 1) 与 (node.left, r + 1, 0) 压栈。
// 【图示推演】
// 初始栈: [(root, 0, 0)]
// 弹出 (root,0,0) -> ans=0 -> 压入 (right,0,1), (left,1,0)
// 持续弹出并按交替方向更新 (l, r)，直至栈空
// 【复杂度分析】
// 时间复杂度：O(n)，空间复杂度：O(n)，其中 n 为节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func longestZigZag(root *TreeNode) int {
	ans := 0
	type frame struct {
		node *TreeNode
		l, r int
	}
	// 用显式栈保存 (节点, 向左长度, 向右长度)
	stk := []frame{{root, 0, 0}}
	for len(stk) > 0 {
		cur := stk[len(stk)-1]
		stk = stk[:len(stk)-1]
		if cur.node == nil {
			continue
		}
		// 更新全局最长交错路径
		ans = max(ans, max(cur.l, cur.r))
		// 将左右子节点及对应交错长度压栈
		stk = append(stk, frame{cur.node.Right, 0, cur.l + 1}, frame{cur.node.Left, cur.r + 1, 0})
	}
	return ans
}
