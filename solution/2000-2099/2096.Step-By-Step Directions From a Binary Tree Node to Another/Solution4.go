// ============================================================================
// 2096. 从二叉树一个节点到另一个节点每一步的方向 - 方法四：显式栈对齐根路径
//
// 【题目描述】
// 给你一棵 二叉树 的根节点 root ，这棵二叉树总共有 n 个节点。每个节点的值为 1 到 n 中的一个整数，且互不相同。给你一个整数 startValue ，表示起点节点 s 的值，和另一个不同的整数 destValue ，表示终点节点 t 的值。
//
// 请找到从节点 s 到节点 t 的 最短路径 ，并以字符串的形式返回每一步的方向。每一步用 大写 字母 'L' ，'R' 和 'U' 分别表示一种方向：
//
// - 'L' 表示从一个节点前往它的 左孩子 节点。
//
// - 'R' 表示从一个节点前往它的 右孩子 节点。
//
// - 'U' 表示从一个节点前往它的 父 节点。
//
// 请你返回从 s 到 t 最短路径 每一步的方向。
//
// 示例 1：
//
// [图示见题面]
//
// 输入：root = [5,1,2,3,null,6,4], startValue = 3, destValue = 6
// 输出："UURL"
// 解释：最短路径为：3 → 1 → 5 → 2 → 6 。
//
// 示例 2：
//
// [图示见题面]
//
// 输入：root = [2,1], startValue = 2, destValue = 1
// 输出："L"
// 解释：最短路径为：2 → 1 。
//
// 提示：
//
// - 树中节点数目为 n 。
//
// - 2 <= n <= 10^5
//
// - 1 <= Node.val <= n
//
// - 树中所有节点的值 互不相同 。
//
// - 1 <= startValue, destValue <= n
//
// - startValue != destValue
//
// 【算法思路】
// 1. 结合方法二与方法三的优点：省去单独求 LCA 的步骤，同时用显式栈替代递归 DFS，彻底避免退化链树导致的栈溢出。
// 2. 用三态显式栈（state 0 探左、state 1 改右、state 2 回溯）从 root 分别求出到 startValue 与 destValue 的方向串 pathToStart 和 pathToDest。
// 3. 跳过二者的最长公共前缀 i，返回 len(pathToStart) - i 个 'U' 拼接 pathToDest[i:]。
//
// 【图示推演】
// 显式栈从 root 分别求出:
//   pathToStart = 「...」 (root -> start)
//   pathToDest  = 「...」 (root -> dest)
// 跳过相同前缀 [0..i-1] (即 root -> LCA)
// 拼接: 'U' * (len(pathToStart) - i) + pathToDest[i:]
//
// 【复杂度分析】
// 时间复杂度：O(n)，两次显式栈遍历及一次线性前缀比较。
// 空间复杂度：O(n)，显式栈与路径数组最坏占用 O(n) 空间。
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
	dfs := func(start *TreeNode, x int, path *[]byte) bool {
		stk := [][2]interface{}{{start, 0}}
		for len(stk) > 0 {
			cur := stk[len(stk)-1]
			stk = stk[:len(stk)-1]
			node, _ := cur[0].(*TreeNode)
			state := cur[1].(int)
			if state == 0 {
				if node == nil {
					continue
				}
				if node.Val == x {
					return true
				}
				*path = append(*path, 'L')
				// 显式栈先向左探索并压入状态 1 以便左子树失败后切换右子树
				stk = append(stk, [2]interface{}{node, 1}, [2]interface{}{node.Left, 0})
			} else if state == 1 {
				(*path)[len(*path)-1] = 'R'
				// 左子树失败，将路径末尾改为 'R' 并探索右子树
				stk = append(stk, [2]interface{}{node, 2}, [2]interface{}{node.Right, 0})
			} else {
				*path = (*path)[:len(*path)-1]
			}
		}
		return false
	}

	pathToStart := []byte{}
	pathToDest := []byte{}
	dfs(root, startValue, &pathToStart)
	dfs(root, destValue, &pathToDest)
	i := 0
	// 跳过两条根路径的公共前缀，再拼接 'U' 与终点后缀
	for i < len(pathToStart) && i < len(pathToDest) && pathToStart[i] == pathToDest[i] {
		i++
	}
	return string(bytes.Repeat([]byte{'U'}, len(pathToStart)-i)) + string(pathToDest[i:])
}
