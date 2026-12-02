// ============================================================================
// 623. 在二叉树中增加一行 - 方法二：BFS
//
// 【算法思路】
// 同样先特判 depth == 1 创建新根节点。
// 当 depth > 1 时，使用队列按层进行广度优先遍历，记录当前层数 i；当推进至第 depth - 1 层时，对该层每个节点将其原左、右子树分别挂到新建的 val 节点之下，再更新该节点的左右指针。
//
// 【图示推演】
// root = [4, 2, null, 3, 1], val = 1, depth = 3
//   第 1 层入队: [4]
//   第 2 层出队 4, 入队: [2]
//   第 2 层 == depth - 1: 为节点 2 创建新左(1)->left=3 与新右(1)->right=null
//   (注: 节点 2 原右空也会生成值为 1 的右子节点)
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（队列最多容纳一层的节点数），其中 n 为二叉树节点数。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func addOneRow(root *TreeNode, val int, depth int) *TreeNode {
	// depth 为 1 时直接返回新构造的根节点
	if depth == 1 {
		return &TreeNode{val, root, nil}
	}
	q := []*TreeNode{root}
	i := 0
	for len(q) > 0 {
		i++
		// 固定本层队列长度 k，逐个出队处理当前层节点
		for k := len(q); k > 0; k-- {
			node := q[0]
			q = q[1:]
			if node.Left != nil {
				q = append(q, node.Left)
			}
			if node.Right != nil {
				q = append(q, node.Right)
			}
			// 到达第 depth - 1 层时将原左右子树分别下移挂入新节点
			if i == depth-1 {
				node.Left = &TreeNode{val, node.Left, nil}
				node.Right = &TreeNode{val, nil, node.Right}
			}
		}
	}
	return root
}