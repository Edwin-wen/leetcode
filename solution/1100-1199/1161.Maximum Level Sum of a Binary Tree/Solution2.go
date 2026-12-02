// ============================================================================
// 1161. 最大层内元素和 - 方法二：DFS
// 【算法思路】
// 使用数组 s 记录各层的节点值总和，其中 s[i] 对应第 i + 1 层（0-indexed 深度）。
// 深度优先遍历二叉树，若首次到达深度 i 则向 s 追加当前节点值，否则累加到 s[i]；遍历结束后扫描数组 s，找出最大值首次出现的下标并加 1 返回。
// 【图示推演】
// 以 root = [1, 7, 0, 7, -8, null, null] 为例：
//   DFS 累加各深度节点值 -> s = [1, 7+0, 7+(-8)] = [1, 7, -1]
//   扫描 s：最大值 7 首次出现在下标 1
//   返回 1 + 1 = 2。
// 【复杂度分析】
// 时间复杂度：O(n)，遍历所有节点一次；空间复杂度：O(n)，递归栈及层和数组大小均为 O(h) ≤ O(n)。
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
	s := []int{}
	var dfs func(*TreeNode, int)
	dfs = func(root *TreeNode, i int) {
		if root == nil {
			return
		}
		// 首次访问深度 i 时扩展切片，否则累加节点值
		if len(s) == i {
			s = append(s, root.Val)
		} else {
			s[i] += root.Val
		}
		// 递归进入左右子树，层深加 1
		dfs(root.Left, i+1)
		dfs(root.Right, i+1)
	}
	dfs(root, 0)
	ans, mx := 0, -0x3f3f3f3f
	for i, v := range s {
		// 扫描层和切片，找出最大层和对应的最小层号
		if mx < v {
			mx = v
			ans = i + 1
		}
	}
	return ans
}