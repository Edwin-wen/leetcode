// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法二：根路径去除最长公共前缀
//
// 【算法思路】
// 1. 无需单独求 LCA：直接从根节点 root 出发，通过两次 DFS 分别得到 root 到 startValue 的方向串 pathToStart 和到 destValue 的方向串 pathToDest。
// 2. 两条路径从根出发共享一段最长公共前缀，公共前缀的终点恰好就是二者的最近公共祖先（LCA）。
// 3. 找到首个分叉位置 i 后，起点回到 LCA 需要 len(pathToStart) - i 个 'U'，再拼接 pathToDest 从下标 i 开始的后缀即可。
//
// 【图示推演】
// root = [5, 1, 2, 3, null, 6, 4], start = 3, dest = 6
//   root -> 3: pathToStart = 「LL」
//   root -> 6: pathToDest  = 「RL」
//   最长公共前缀长度 i = 0 (首字符 'L' != 'R')
//   结果 = 'U' * (2 - 0) + 「RL」[0:] = 「UURL」
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次 DFS 遍历二叉树，线性扫描公共前缀。
// 空间复杂度：O(n)，递归栈与路径存储最坏 O(n)。
// ============================================================================

/**
 * Definition for a binary tree node.
 * type TreeNode struct {
 *     Val int
 *     Left *TreeNode
 *     Right *TreeNode
 * }
 */
func getDirections(root *TreeNode, startValue int, destValue int) string {
	var dfs func(node *TreeNode, x int, path *[]byte) bool
	dfs = func(node *TreeNode, x int, path *[]byte) bool {
		if node == nil {
			return false
		}
		if node.Val == x {
			return true
		}
		*path = append(*path, 'L')
		if dfs(node.Left, x, path) {
			return true
		}
		// 左子树未命中目标，将当前方向改为 'R' 探索右子树
		(*path)[len(*path)-1] = 'R'
		if dfs(node.Right, x, path) {
			return true
		}
		*path = (*path)[:len(*path)-1]
		return false
	}

	pathToStart := []byte{}
	pathToDest := []byte{}
	dfs(root, startValue, &pathToStart)
	dfs(root, destValue, &pathToDest)
	i := 0
	// 对齐两条根路径，跳过最长公共前缀
	for i < len(pathToStart) && i < len(pathToDest) && pathToStart[i] == pathToDest[i] {
		i++
	}
	// 拼接向上回到 LCA 所需的 'U' 与 LCA 到终点的后缀
	return string(bytes.Repeat([]byte{'U'}, len(pathToStart)-i)) + string(pathToDest[i:])
}
