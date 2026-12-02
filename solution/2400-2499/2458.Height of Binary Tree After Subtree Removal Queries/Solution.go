// ============================================================================
// 2458. 移除子树后的二叉树高度 - 方法一：两次 DFS
//
// 【算法思路】
// 第一次 DFS（后序遍历）计算并缓存每个节点作为根的子树高度 d[node]（节点数，空节点为 0）。
// 第二次 DFS（前序遍历）携带两个参数向下传递：当前节点深度 depth（根深度为 0）与「移除当前节点子树后整棵树的剩余高度」rest，并记录 res[node->val] = rest。
// 向左右子树递归时：移除左子树后，剩余树高为 max(rest, depth + d[node->right])；移除右子树后，剩余树高为 max(rest, depth + d[node->left])。查询时直接 O(1) 查表 res[q]。
//
// 【图示推演】
// 示例：树 1 -> (左3 -> 左2, 右4 -> 右5), 查询移除 4
// 第1次 DFS 求子树高 d: d[2]=1, d[3]=2, d[5]=1, d[4]=2, d[1]=3
// 第2次 DFS: 根1(depth=0, rest=0)
//   -> 进右子4: rest = max(0, 0 + d[3]) = 2 -> res[4] = 2
// 查询 4 直接返回 res[4] = 2
//
// 【复杂度分析】
// - 时间复杂度：O(n + m)，两次 DFS 遍历所有节点耗时 O(n)，回答 m 次查询耗时 O(m)。
// - 空间复杂度：O(n)，哈希表 d、结果数组 res 及递归栈均占用 O(n) 空间。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func treeQueries(root *TreeNode, queries []int) (ans []int) {
	d := map[*TreeNode]int{}
	var f func(*TreeNode) int
	f = func(root *TreeNode) int {
		if root == nil {
			return 0
		}
		l, r := f(root.Left), f(root.Right)
		// 第一次 DFS 计算并缓存每个子树的高度
		d[root] = 1 + max(l, r)
		return d[root]
	}
	f(root)
	res := make([]int, len(d)+1)
	var dfs func(*TreeNode, int, int)
	dfs = func(root *TreeNode, depth, rest int) {
		if root == nil {
			return
		}
		depth++
		// 保存移除当前节点后的剩余树高
		res[root.Val] = rest
		// 递归左子树时，移除左子树后的高度可由右子树贡献 depth + d[root.Right]
		dfs(root.Left, depth, max(rest, depth+d[root.Right]))
		dfs(root.Right, depth, max(rest, depth+d[root.Left]))
	}
	dfs(root, -1, 0)
	for _, v := range queries {
		ans = append(ans, res[v])
	}
	return
}