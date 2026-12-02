// ============================================================================
// 863. 二叉树中所有距离为 K 的结点 - 方法一：两次 DFS + 父指针映射
// 【算法思路】
// 二叉树只有指向左右孩子的指针，无法直接向上回溯祖先。先用第一次 DFS 遍历整棵树，用哈希表 g 记录每个节点的父节点。
// 随后从 target 节点出发做第二次 DFS，向「左孩子、右孩子、父节点」三个方向各进一步，同时传入来源节点 fa 防止走回头路。
// 当剩余距离 k 递减为 0 时，将当前节点值加入答案数组并停止继续深入。
//
// 【图示推演】
// root = [3,5,1,6,2,0,8,null,null,7,4], target = 5, k = 2
// 1) 建父表 g: g[5]=3, g[1]=3, g[6]=5, g[2]=5, g[7]=2, g[4]=2
// 2) 从 5(k=2) 三向扩展 (避开来路):
//    ├─ 向下 ─> 6(k=1) ─> 空
//    ├─ 向下 ─> 2(k=1) ─> 7(k=0) 收录 7, 4(k=0) 收录 4
//    └─ 向上 ─> 3(k=1) ─> 1(k=0) 收录 1  │ 结果: [7, 4, 1]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 遍历均只访问每个节点一次。
// 空间复杂度：O(n)，哈希表存储 n 个节点的父指针及递归调用栈。
// ============================================================================

func distanceK(root *TreeNode, target *TreeNode, k int) []int {
	g := make(map[*TreeNode]*TreeNode)
	ans := []int{}

	var dfs func(node, fa *TreeNode)
	dfs = func(node, fa *TreeNode) {
		if node == nil {
			return
		}
		// 建立节点到父节点的哈希映射，实现向上的边
		g[node] = fa
		dfs(node.Left, node)
		dfs(node.Right, node)
	}

	var dfs2 func(node, fa *TreeNode, k int)
	dfs2 = func(node, fa *TreeNode, k int) {
		if node == nil {
			return
		}
		// 剩余距离归零，记录目标距离节点的值
		if k == 0 {
			ans = append(ans, node.Val)
			return
		}
		// 沿左子、右子与父节点三个邻接方向递归，避开来源 fa
		for _, nxt := range []*TreeNode{node.Left, node.Right, g[node]} {
			if nxt != fa {
				dfs2(nxt, node, k-1)
			}
		}
	}

	dfs(root, nil)
	dfs2(target, nil, k)

	return ans
}
